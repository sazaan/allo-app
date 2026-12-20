package com.example.audio

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
import java.util.UUID

private const val TAG = "SpeechAudioCtrl"

class SpeechAudioController(context: Context) {

    private val appContext = context.applicationContext
    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private var speechRecognizer: SpeechRecognizer? = null

    private val prefs = appContext.getSharedPreferences("allo_prefs", Context.MODE_PRIVATE)

    private val _frenchLocaleTag = MutableStateFlow(
        prefs.getString("french_locale_tag", "fr-FR")?.takeIf { it == "fr-CA" || it == "fr-FR" } ?: "fr-FR"
    )
    val frenchLocaleTag: StateFlow<String> = _frenchLocaleTag.asStateFlow()

    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking.asStateFlow()

    private val _isListening = MutableStateFlow(false)
    val isListening: StateFlow<Boolean> = _isListening.asStateFlow()

    private val _partialTranscript = MutableStateFlow("")
    val partialTranscript: StateFlow<String> = _partialTranscript.asStateFlow()

    private val _audioError = MutableStateFlow<String?>(null)
    val audioError: StateFlow<String?> = _audioError.asStateFlow()

    fun setFrenchLocale(tag: String) {
        val normalized = if (tag == "fr-CA") "fr-CA" else "fr-FR"
        _frenchLocaleTag.value = normalized
        prefs.edit().putString("french_locale_tag", normalized).apply()
    }

    fun warmUp() {
        if (tts != null) return
        tts = TextToSpeech(appContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                ttsReady = true
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        _isSpeaking.value = true
                    }

                    override fun onDone(utteranceId: String?) {
                        _isSpeaking.value = false
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        _isSpeaking.value = false
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        _isSpeaking.value = false
                    }
                })
            } else {
                Log.w(TAG, "TextToSpeech initialization failed with status=$status")
            }
        }
    }

    fun speakFrench(text: String, slow: Boolean = false) {
        val targetLocale = if (_frenchLocaleTag.value == "fr-CA") Locale.CANADA_FRENCH else Locale.FRENCH
        speak(text = text, locale = targetLocale, speechRate = if (slow) 0.65f else 0.96f)
    }

    fun speakEnglish(text: String, slow: Boolean = false) {
        speak(text = text, locale = Locale.US, speechRate = if (slow) 0.72f else 1.0f)
    }

    private fun speak(text: String, locale: Locale, speechRate: Float) {
        if (tts == null) warmUp()
        val engine = tts ?: return
        if (!ttsReady || text.isBlank()) return
        var langResult = engine.setLanguage(locale)
        if ((langResult == TextToSpeech.LANG_MISSING_DATA || langResult == TextToSpeech.LANG_NOT_SUPPORTED) &&
            locale == Locale.CANADA_FRENCH
        ) {
            langResult = engine.setLanguage(Locale.FRENCH)
        }
        if (langResult == TextToSpeech.LANG_MISSING_DATA || langResult == TextToSpeech.LANG_NOT_SUPPORTED) {
            _audioError.value = "Voice pack for ${locale.displayLanguage} is unavailable on this device."
            return
        }
        _audioError.value = null
        engine.setSpeechRate(speechRate)
        val utteranceId = UUID.randomUUID().toString()
        _isSpeaking.value = true
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
    }

    fun stopSpeaking() {
        tts?.stop()
        _isSpeaking.value = false
    }

    fun isSpeechRecognitionAvailable(): Boolean {
        return SpeechRecognizer.isRecognitionAvailable(appContext)
    }

    fun startListening(
        languageTag: String, // "fr-FR" or "en-US"
        onResult: (String) -> Unit
    ) {
        if (!SpeechRecognizer.isRecognitionAvailable(appContext)) {
            _audioError.value = "Speech recognition is unavailable on this device—use the text input below."
            return
        }
        stopSpeaking()
        stopListening()

        _audioError.value = null
        _partialTranscript.value = ""

        val recognizer = SpeechRecognizer.createSpeechRecognizer(appContext)
        speechRecognizer = recognizer

        recognizer.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {
                _isListening.value = true
            }

            override fun onBeginningOfSpeech() {}

            override fun onRmsChanged(rmsdB: Float) {}

            override fun onBufferReceived(buffer: ByteArray?) {}

            override fun onEndOfSpeech() {
                _isListening.value = false
            }

            override fun onError(error: Int) {
                _isListening.value = false
                val msg = when (error) {
                    SpeechRecognizer.ERROR_NO_MATCH -> "Didn't catch that clearly — try speaking closer or typing."
                    SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> "No speech detected — tap the mic when ready."
                    SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "Microphone permission is needed to listen."
                    SpeechRecognizer.ERROR_AUDIO -> "Audio recording issue — try again."
                    else -> "Voice capture paused (code $error). You can type anytime."
                }
                _audioError.value = msg
            }

            override fun onResults(results: Bundle?) {
                _isListening.value = false
                val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                val best = matches?.firstOrNull()?.trim().orEmpty()
                _partialTranscript.value = ""
                if (best.isNotEmpty()) {
                    onResult(best)
                } else {
                    _audioError.value = "Didn't catch any words — please try again."
                }
            }

            override fun onPartialResults(partialResults: Bundle?) {
                val matches = partialResults?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                val partial = matches?.firstOrNull().orEmpty()
                if (partial.isNotBlank()) {
                    _partialTranscript.value = partial
                }
            }

            override fun onEvent(eventType: Int, params: Bundle?) {}
        })

        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, languageTag)
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
        }
        _isListening.value = true
        recognizer.startListening(intent)
    }

    fun stopListening() {
        try {
            speechRecognizer?.stopListening()
            speechRecognizer?.destroy()
        } catch (_: Exception) {
        } finally {
            speechRecognizer = null
            _isListening.value = false
        }
    }

    fun clearError() {
        _audioError.value = null
    }

    fun release() {
        stopListening()
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
