package com.example.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.FrenchAiService
import com.example.audio.SpeechAudioController
import com.example.data.AlloFirestoreRepository
import com.example.model.LiveTranslationTurn
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

private const val TAG = "LiveTranslatorVM"

class LiveTranslatorViewModel(
    private val aiService: FrenchAiService,
    private val repository: AlloFirestoreRepository,
    private val audioController: SpeechAudioController,
    private val currentUserId: String
) : ViewModel() {

    private val _turns = MutableStateFlow<List<LiveTranslationTurn>>(emptyList())
    val turns: StateFlow<List<LiveTranslationTurn>> = _turns.asStateFlow()

    private val _isTranslating = MutableStateFlow(false)
    val isTranslating: StateFlow<Boolean> = _isTranslating.asStateFlow()

    private val _activeSourceIsFrench = MutableStateFlow(false)
    val activeSourceIsFrench: StateFlow<Boolean> = _activeSourceIsFrench.asStateFlow()

    private val _autoSpeakOutput = MutableStateFlow(true)
    val autoSpeakOutput: StateFlow<Boolean> = _autoSpeakOutput.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    fun setAutoSpeak(enabled: Boolean) {
        _autoSpeakOutput.value = enabled
    }

    fun setActiveDirection(sourceIsFrench: Boolean) {
        _activeSourceIsFrench.value = sourceIsFrench
    }

    fun startVoiceTurn(sourceIsFrench: Boolean) {
        _activeSourceIsFrench.value = sourceIsFrench
        _errorMessage.value = null
        val langTag = if (sourceIsFrench) "fr-FR" else "en-US"
        audioController.startListening(languageTag = langTag) { recognizedText ->
            translateText(recognizedText, sourceIsFrench)
        }
    }

    fun stopVoiceTurn() {
        audioController.stopListening()
    }

    fun translateText(input: String, sourceIsFrench: Boolean) {
        val clean = input.trim()
        if (clean.isEmpty()) return
        _activeSourceIsFrench.value = sourceIsFrench
        _errorMessage.value = null

        viewModelScope.launch {
            _isTranslating.value = true
            try {
                val turn = aiService.translateLiveTurn(
                    utterance = clean,
                    sourceIsFrench = sourceIsFrench,
                    recentHistory = _turns.value
                )
                _turns.value = _turns.value + turn

                if (_autoSpeakOutput.value) {
                    if (sourceIsFrench) {
                        audioController.speakEnglish(turn.translatedText, slow = false)
                    } else {
                        audioController.speakFrench(turn.translatedText, slow = false)
                    }
                }

                repository.recordLearningProgress(
                    userId = currentUserId,
                    xpDelta = 10,
                    plumesDelta = 4,
                    studyMinutesDelta = 1,
                    translationIncrement = 1
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Live translation failed", e)
                _errorMessage.value = e.localizedMessage ?: "Translation failed. Please retry."
            } finally {
                _isTranslating.value = false
            }
        }
    }

    fun replayFrenchForTurn(turn: LiveTranslationTurn, slow: Boolean) {
        val frenchText = if (turn.isFromFrench) turn.originalText else turn.translatedText
        audioController.speakFrench(frenchText, slow = slow)
    }

    fun toggleBookmarkTurn(turn: LiveTranslationTurn) {
        if (turn.saved) return
        val sourceEn = if (turn.isFromFrench) turn.translatedText else turn.originalText
        val targetFr = if (turn.isFromFrench) turn.originalText else turn.translatedText
        viewModelScope.launch {
            val res = repository.savePhrase(
                userId = currentUserId,
                sourceText = sourceEn,
                frenchText = targetFr,
                ipaText = turn.ipaGuide,
                grammarNote = turn.grammarNote,
                category = "Live Conversation"
            )
            res.onSuccess {
                _turns.value = _turns.value.map {
                    if (it.id == turn.id) it.copy(saved = true) else it
                }
            }.onFailure { err ->
                _errorMessage.value = err.localizedMessage ?: "Failed to save phrase."
            }
        }
    }

    fun clearConversation() {
        _turns.value = emptyList()
        _errorMessage.value = null
    }

    fun clearError() {
        _errorMessage.value = null
        audioController.clearError()
    }
}
