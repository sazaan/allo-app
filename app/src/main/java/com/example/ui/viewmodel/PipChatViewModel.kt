package com.example.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.FrenchAiService
import com.example.audio.SpeechAudioController
import com.example.data.AlloFirestoreRepository
import com.example.model.PipChatMessage
import com.example.model.PipConversationScenario
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID

private const val TAG = "PipChatVM"

class PipChatViewModel(
    private val aiService: FrenchAiService,
    private val repository: AlloFirestoreRepository,
    private val audioController: SpeechAudioController,
    private val currentUserId: String
) : ViewModel() {

    private val _scenario = MutableStateFlow(PipConversationScenario.CAFE_FREE)
    val scenario: StateFlow<PipConversationScenario> = _scenario.asStateFlow()

    private val _cefrBand = MutableStateFlow("B1")
    val cefrBand: StateFlow<String> = _cefrBand.asStateFlow()

    private val _autoSpeak = MutableStateFlow(true)
    val autoSpeak: StateFlow<Boolean> = _autoSpeak.asStateFlow()

    private val _messages = MutableStateFlow<List<PipChatMessage>>(
        listOf(initialGreetingFor(PipConversationScenario.CAFE_FREE))
    )
    val messages: StateFlow<List<PipChatMessage>> = _messages.asStateFlow()

    private val _isSending = MutableStateFlow(false)
    val isSending: StateFlow<Boolean> = _isSending.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    fun selectScenario(newScenario: PipConversationScenario) {
        if (_scenario.value == newScenario) return
        _scenario.value = newScenario
        _messages.value = listOf(initialGreetingFor(newScenario))
        _errorMessage.value = null
        if (_autoSpeak.value) {
            audioController.speakFrench(newScenario.starterFrench, slow = false)
        }
    }

    fun selectCefrBand(band: String) {
        _cefrBand.value = band
    }

    fun setAutoSpeak(enabled: Boolean) {
        _autoSpeak.value = enabled
    }

    fun startVoiceTurn() {
        _errorMessage.value = null
        audioController.startListening(audioController.frenchLocaleTag.value) { heard ->
            sendUserMessage(heard)
        }
    }

    fun stopVoiceTurn() {
        audioController.stopListening()
    }

    fun sendUserMessage(rawText: String) {
        val clean = rawText.trim()
        if (clean.isEmpty() || _isSending.value) return
        _errorMessage.value = null

        val userMsg = PipChatMessage(
            id = UUID.randomUUID().toString(),
            isFromPip = false,
            text = clean
        )
        val priorHistory = _messages.value
        _messages.value = priorHistory + userMsg

        viewModelScope.launch {
            _isSending.value = true
            try {
                val reply = aiService.chatWithPip(
                    userMessage = clean,
                    scenario = _scenario.value,
                    cefrLevel = _cefrBand.value,
                    historyMessages = priorHistory
                )
                _messages.value = _messages.value + reply

                if (_autoSpeak.value) {
                    audioController.speakFrench(reply.text, slow = false)
                }

                repository.recordLearningProgress(
                    userId = currentUserId,
                    xpDelta = 12,
                    plumesDelta = 4,
                    studyMinutesDelta = 2,
                    pronunciationIncrement = 1
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Free-form Pip conversation failed", e)
                _errorMessage.value = e.localizedMessage ?: "Pip couldn't reply right now. Please try again."
            } finally {
                _isSending.value = false
            }
        }
    }

    fun bookmarkPipMessage(message: PipChatMessage) {
        if (message.bookmarked || !message.isFromPip) return
        viewModelScope.launch {
            val res = repository.savePhrase(
                userId = currentUserId,
                sourceText = message.englishTranslation.ifBlank { "Conversation phrase with Pip" },
                frenchText = message.text,
                ipaText = message.ipaFocus,
                grammarNote = message.gentleCorrection.ifBlank { "Pip Chat (${_scenario.value.title})" },
                category = "Pip Chat"
            )
            res.onSuccess {
                _messages.value = _messages.value.map {
                    if (it.id == message.id) it.copy(bookmarked = true) else it
                }
            }.onFailure { err ->
                _errorMessage.value = err.localizedMessage ?: "Could not save phrase."
            }
        }
    }

    fun resetConversation() {
        _messages.value = listOf(initialGreetingFor(_scenario.value))
        _errorMessage.value = null
    }

    fun clearError() {
        _errorMessage.value = null
        audioController.clearError()
    }

    companion object {
        private fun initialGreetingFor(s: PipConversationScenario): PipChatMessage {
            val starterSuggestions = when (s) {
                PipConversationScenario.CAFE_FREE -> listOf(
                    "Je voudrais parler de mes projets aujourd'hui.",
                    "Il fait beau ! Qu'est-ce que tu aimes faire à Paris ?"
                )
                PipConversationScenario.BAKERY_ORDER -> listOf(
                    "Bonjour ! Je voudrais deux croissants au beurre, s'il vous plaît.",
                    "Combien coûte la baguette tradition ?"
                )
                PipConversationScenario.WORK_INTERVIEW -> listOf(
                    "J'ai cinq ans d'expérience en gestion de projet.",
                    "Je souhaite travailler au Canada très bientôt."
                )
                PipConversationScenario.HOUSING_DISPUTE -> listOf(
                    "Oui, il y a un problème avec le chauffage depuis hier.",
                    "Quand pourriez-vous envoyer un technicien ?"
                )
                PipConversationScenario.OPINION_DEBATE -> listOf(
                    "À mon avis, le télétravail permet de gagner du temps.",
                    "D'un côté c'est pratique, mais on perd le lien social."
                )
            }
            return PipChatMessage(
                id = "starter_${s.id}",
                isFromPip = true,
                text = s.starterFrench,
                englishTranslation = s.starterEnglish,
                suggestedReplies = starterSuggestions
            )
        }
    }
}
