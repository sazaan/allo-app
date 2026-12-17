package com.example.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.FrenchAiService
import com.example.audio.SpeechAudioController
import com.example.data.AlloFirestoreRepository
import com.example.data.PracticeAndExamCatalog
import com.example.model.AiRubricEvaluation
import com.example.model.AssessmentQuestion
import com.example.model.PronunciationEvaluation
import com.example.model.PronunciationGuide
import com.example.model.PronunciationProgress
import com.example.model.SpeakingPromptTask
import com.example.model.WritingPromptTask
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private const val TAG = "PracticeExamVM"
private const val STOP_TIMEOUT_MS = 5000L

data class QuizRunState(
    val topic: String = "Everyday Vocabulary",
    val cefr: String = "A2",
    val questions: List<AssessmentQuestion> = emptyList(),
    val index: Int = 0,
    val selectedOption: Int? = null,
    val checked: Boolean = false,
    val correctCount: Int = 0,
    val finished: Boolean = false,
    val isAiGenerated: Boolean = false
)

class PracticeAndExamViewModel(
    private val aiService: FrenchAiService,
    private val repository: AlloFirestoreRepository,
    private val audioController: SpeechAudioController,
    private val currentUserId: String
) : ViewModel() {

    val pronunciationProgress: StateFlow<List<PronunciationProgress>> =
        repository.observePronunciationProgress(currentUserId)
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                Log.w(TAG, "Failed to load pronunciation progress", firestoreError ?: error)
                emit(emptyList())
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
                initialValue = emptyList()
            )

    // Practice Tab: Quizzes & Pronunciation
    private val _quizState = MutableStateFlow<QuizRunState?>(null)
    val quizState: StateFlow<QuizRunState?> = _quizState.asStateFlow()

    private val _isLoadingQuiz = MutableStateFlow(false)
    val isLoadingQuiz: StateFlow<Boolean> = _isLoadingQuiz.asStateFlow()

    private val _selectedGuide = MutableStateFlow<PronunciationGuide?>(null)
    val selectedGuide: StateFlow<PronunciationGuide?> = _selectedGuide.asStateFlow()

    private val _selectedPronunciationIndex = MutableStateFlow(0)
    val selectedPronunciationIndex: StateFlow<Int> = _selectedPronunciationIndex.asStateFlow()

    private val _pronunciationEval = MutableStateFlow<PronunciationEvaluation?>(null)
    val pronunciationEval: StateFlow<PronunciationEvaluation?> = _pronunciationEval.asStateFlow()

    private val _isEvaluatingPronunciation = MutableStateFlow(false)
    val isEvaluatingPronunciation: StateFlow<Boolean> = _isEvaluatingPronunciation.asStateFlow()

    // TEF & TCF Exam Prep Tab
    private val _selectedExam = MutableStateFlow("TEF")
    val selectedExam: StateFlow<String> = _selectedExam.asStateFlow()

    private val _selectedExamCefr = MutableStateFlow("B2")
    val selectedExamCefr: StateFlow<String> = _selectedExamCefr.asStateFlow()

    private val _activeExamObjectiveQuestions = MutableStateFlow<List<AssessmentQuestion>>(emptyList())
    val activeExamObjectiveQuestions: StateFlow<List<AssessmentQuestion>> = _activeExamObjectiveQuestions.asStateFlow()

    private val _activeExamSection = MutableStateFlow<String?>(null) // "CE" or "CO"
    val activeExamSection: StateFlow<String?> = _activeExamSection.asStateFlow()

    private val _examQuestionIndex = MutableStateFlow(0)
    val examQuestionIndex: StateFlow<Int> = _examQuestionIndex.asStateFlow()

    private val _examSelectedOption = MutableStateFlow<Int?>(null)
    val examSelectedOption: StateFlow<Int?> = _examSelectedOption.asStateFlow()

    private val _examChecked = MutableStateFlow(false)
    val examChecked: StateFlow<Boolean> = _examChecked.asStateFlow()

    private val _examCorrectCount = MutableStateFlow(0)
    val examCorrectCount: StateFlow<Int> = _examCorrectCount.asStateFlow()

    private val _examObjectiveFinished = MutableStateFlow(false)
    val examObjectiveFinished: StateFlow<Boolean> = _examObjectiveFinished.asStateFlow()

    private val _writingEvaluation = MutableStateFlow<AiRubricEvaluation?>(null)
    val writingEvaluation: StateFlow<AiRubricEvaluation?> = _writingEvaluation.asStateFlow()

    private val _isGradingWriting = MutableStateFlow(false)
    val isGradingWriting: StateFlow<Boolean> = _isGradingWriting.asStateFlow()

    private val _speakingTranscript = MutableStateFlow("")
    val speakingTranscript: StateFlow<String> = _speakingTranscript.asStateFlow()

    private val _speakingEvaluation = MutableStateFlow<AiRubricEvaluation?>(null)
    val speakingEvaluation: StateFlow<AiRubricEvaluation?> = _speakingEvaluation.asStateFlow()

    private val _isGradingSpeaking = MutableStateFlow(false)
    val isGradingSpeaking: StateFlow<Boolean> = _isGradingSpeaking.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    // --- Interactive Quizzes ---
    fun startCuratedQuiz(topic: String, cefr: String) {
        _errorMessage.value = null
        val qs = PracticeAndExamCatalog.starterQuizFor(topic, cefr)
        _quizState.value = QuizRunState(topic = topic, cefr = cefr, questions = qs, isAiGenerated = false)
    }

    fun startAiQuiz(topic: String, cefr: String) {
        _errorMessage.value = null
        viewModelScope.launch {
            _isLoadingQuiz.value = true
            try {
                val qs = aiService.generateQuizQuestions(topic = topic, cefrLevel = cefr, count = 5)
                _quizState.value = QuizRunState(topic = topic, cefr = cefr, questions = qs, isAiGenerated = true)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.w(TAG, "AI quiz generation failed", e)
                _errorMessage.value = e.localizedMessage ?: "Couldn't generate AI quiz."
            } finally {
                _isLoadingQuiz.value = false
            }
        }
    }

    fun selectQuizOption(idx: Int) {
        val q = _quizState.value ?: return
        if (q.checked || q.finished) return
        _quizState.value = q.copy(selectedOption = idx)
    }

    fun checkQuizAnswer() {
        val q = _quizState.value ?: return
        val sel = q.selectedOption ?: return
        if (q.checked) return
        val item = q.questions.getOrNull(q.index) ?: return
        val ok = sel == item.correctIndex
        _quizState.value = q.copy(
            checked = true,
            correctCount = if (ok) q.correctCount + 1 else q.correctCount
        )
    }

    fun nextQuizQuestion() {
        val q = _quizState.value ?: return
        if (q.index + 1 < q.questions.size) {
            _quizState.value = q.copy(index = q.index + 1, selectedOption = null, checked = false)
        } else {
            _quizState.value = q.copy(finished = true)
            val total = q.questions.size.coerceAtLeast(1)
            val score = ((q.correctCount.toFloat() / total.toFloat()) * 100f).toInt()
            val xp = 20 + (q.correctCount * 5)
            val plumes = if (score >= 80) 15 else 6
            viewModelScope.launch {
                repository.recordLearningProgress(
                    userId = currentUserId,
                    xpDelta = xp,
                    plumesDelta = plumes,
                    studyMinutesDelta = 3,
                    quizIncrement = 1
                )
                repository.saveExamAttempt(
                    userId = currentUserId,
                    attemptType = "QUIZ",
                    sectionCode = q.topic,
                    title = "${q.topic} (${q.cefr})",
                    scorePercent = score,
                    passed = score >= 75,
                    cefrLevel = q.cefr,
                    nclcBand = "",
                    feedbackSummary = "${q.correctCount}/${q.questions.size} correct",
                    userResponseSnippet = ""
                )
            }
        }
    }

    fun closeQuiz() {
        _quizState.value = null
    }

    // --- Pronunciation Guides ---
    fun openPronunciationGuide(guide: PronunciationGuide) {
        _selectedGuide.value = guide
        _selectedPronunciationIndex.value = 0
        _pronunciationEval.value = null
        _errorMessage.value = null
    }

    fun closePronunciationGuide() {
        _selectedGuide.value = null
        _pronunciationEval.value = null
    }

    fun selectPronunciationExample(index: Int) {
        _selectedPronunciationIndex.value = index
        _pronunciationEval.value = null
    }

    fun checkPronunciationByVoice(guide: PronunciationGuide, targetFrench: String) {
        _errorMessage.value = null
        _pronunciationEval.value = null
        audioController.startListening("fr-FR") { heard ->
            evaluatePronunciationTranscript(guide, targetFrench, heard)
        }
    }

    fun evaluatePronunciationTranscript(guide: PronunciationGuide, targetFrench: String, heard: String) {
        viewModelScope.launch {
            _isEvaluatingPronunciation.value = true
            try {
                val eval = aiService.evaluatePronunciation(
                    targetFrench = targetFrench,
                    phonemeFocus = "${guide.title} (${guide.phonemeLabel})",
                    heardTranscript = heard
                )
                _pronunciationEval.value = eval
                repository.recordPronunciationPractice(
                    userId = currentUserId,
                    guideId = guide.id,
                    scorePercent = eval.scorePercent,
                    feedback = eval.feedback
                )
                repository.recordLearningProgress(
                    userId = currentUserId,
                    xpDelta = 15,
                    plumesDelta = if (eval.scorePercent >= 80) 10 else 5,
                    studyMinutesDelta = 2,
                    pronunciationIncrement = 1
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Pronunciation eval failed", e)
                _errorMessage.value = e.localizedMessage ?: "Pronunciation check failed."
            } finally {
                _isEvaluatingPronunciation.value = false
            }
        }
    }

    // --- TEF & TCF Exam Hub ---
    fun selectExamMode(exam: String) {
        _selectedExam.value = exam
    }

    fun selectExamCefr(cefr: String) {
        _selectedExamCefr.value = cefr
    }

    fun startObjectiveExamSection(sectionCode: String, useAiFresh: Boolean = false) {
        val exam = _selectedExam.value
        val cefr = _selectedExamCefr.value
        _errorMessage.value = null

        if (!useAiFresh) {
            val questions = if (sectionCode == "CO") {
                PracticeAndExamCatalog.listeningQuestions(exam, cefr)
            } else {
                PracticeAndExamCatalog.readingQuestions(exam, cefr)
            }
            launchObjectiveSet(sectionCode, questions)
            return
        }

        viewModelScope.launch {
            _isLoadingQuiz.value = true
            try {
                val sectionLabel = if (sectionCode == "CO") {
                    "$exam Listening Comprehension (CO) audio dialogues"
                } else {
                    "$exam Reading Comprehension & Lexique (CE)"
                }
                val questions = aiService.generateQuizQuestions(
                    topic = sectionLabel,
                    cefrLevel = cefr,
                    count = 5
                )
                launchObjectiveSet(sectionCode, questions)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.w(TAG, "AI exam drill generation failed", e)
                _errorMessage.value = e.localizedMessage ?: "Could not generate fresh exam items."
            } finally {
                _isLoadingQuiz.value = false
            }
        }
    }

    private fun launchObjectiveSet(sectionCode: String, questions: List<AssessmentQuestion>) {
        _activeExamSection.value = sectionCode
        _activeExamObjectiveQuestions.value = questions
        _examQuestionIndex.value = 0
        _examSelectedOption.value = null
        _examChecked.value = false
        _examCorrectCount.value = 0
        _examObjectiveFinished.value = false
    }

    fun selectExamOption(idx: Int) {
        if (_examChecked.value || _examObjectiveFinished.value) return
        _examSelectedOption.value = idx
    }

    fun checkExamOption() {
        val sel = _examSelectedOption.value ?: return
        if (_examChecked.value) return
        val q = _activeExamObjectiveQuestions.value.getOrNull(_examQuestionIndex.value) ?: return
        _examChecked.value = true
        if (sel == q.correctIndex) {
            _examCorrectCount.value += 1
        }
    }

    fun nextExamQuestion() {
        val qs = _activeExamObjectiveQuestions.value
        if (_examQuestionIndex.value + 1 < qs.size) {
            _examQuestionIndex.value += 1
            _examSelectedOption.value = null
            _examChecked.value = false
        } else {
            _examObjectiveFinished.value = true
            val section = _activeExamSection.value ?: "CE"
            val total = qs.size.coerceAtLeast(1)
            val score = ((_examCorrectCount.value.toFloat() / total.toFloat()) * 100f).toInt()
            val nclc = estimateNclc(score, _selectedExamCefr.value)
            val exam = _selectedExam.value

            viewModelScope.launch {
                repository.recordLearningProgress(
                    userId = currentUserId,
                    xpDelta = 40,
                    plumesDelta = if (score >= 75) 20 else 10,
                    studyMinutesDelta = 5,
                    readingScoreUpdate = if (section == "CE") score else null,
                    listeningScoreUpdate = if (section == "CO") score else null
                )
                repository.saveExamAttempt(
                    userId = currentUserId,
                    attemptType = exam,
                    sectionCode = section,
                    title = "$exam $section (${_selectedExamCefr.value})",
                    scorePercent = score,
                    passed = score >= 70,
                    cefrLevel = _selectedExamCefr.value,
                    nclcBand = nclc,
                    feedbackSummary = "${_examCorrectCount.value}/${qs.size} correct • $nclc",
                    userResponseSnippet = ""
                )
            }
        }
    }

    fun closeObjectiveExam() {
        _activeExamSection.value = null
        _activeExamObjectiveQuestions.value = emptyList()
        _examObjectiveFinished.value = false
    }

    fun gradeWritingTask(task: WritingPromptTask, draftText: String) {
        val clean = draftText.trim()
        if (clean.length < 20) {
            _errorMessage.value = "Please write at least a couple of French sentences before submitting."
            return
        }
        _errorMessage.value = null
        viewModelScope.launch {
            _isGradingWriting.value = true
            try {
                val eval = aiService.evaluateTeTcfWriting(
                    exam = task.exam,
                    cefrTarget = task.cefrTarget,
                    promptTitle = task.title,
                    instructions = task.instructions,
                    userText = clean
                )
                _writingEvaluation.value = eval
                repository.recordLearningProgress(
                    userId = currentUserId,
                    xpDelta = 55,
                    plumesDelta = 25,
                    studyMinutesDelta = 8,
                    writingScoreUpdate = eval.scorePercent
                )
                repository.saveExamAttempt(
                    userId = currentUserId,
                    attemptType = task.exam,
                    sectionCode = "EE",
                    title = "${task.exam} EE • ${task.title}",
                    scorePercent = eval.scorePercent,
                    passed = eval.scorePercent >= 65,
                    cefrLevel = eval.estimatedCefr,
                    nclcBand = eval.estimatedNclc,
                    feedbackSummary = "${eval.strengths} | Next: ${eval.improvements}",
                    userResponseSnippet = clean.take(400)
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "EE grading failed", e)
                _errorMessage.value = e.localizedMessage ?: "Writing evaluation failed."
            } finally {
                _isGradingWriting.value = false
            }
        }
    }

    fun clearWritingEvaluation() {
        _writingEvaluation.value = null
    }

    fun updateSpeakingTranscript(text: String) {
        _speakingTranscript.value = text
    }

    fun captureSpeakingVoice() {
        _errorMessage.value = null
        audioController.startListening("fr-FR") { heard ->
            val current = _speakingTranscript.value.trim()
            _speakingTranscript.value = if (current.isEmpty()) heard else "$current $heard"
        }
    }

    fun gradeSpeakingTask(task: SpeakingPromptTask) {
        val clean = _speakingTranscript.value.trim()
        if (clean.length < 12) {
            _errorMessage.value = "Record or type at least a short French response first."
            return
        }
        _errorMessage.value = null
        viewModelScope.launch {
            _isGradingSpeaking.value = true
            try {
                val eval = aiService.evaluateTeTcfSpeaking(
                    exam = task.exam,
                    cefrTarget = task.cefrTarget,
                    promptTitle = task.title,
                    scenario = task.scenario,
                    spokenTranscript = clean
                )
                _speakingEvaluation.value = eval
                repository.recordLearningProgress(
                    userId = currentUserId,
                    xpDelta = 55,
                    plumesDelta = 25,
                    studyMinutesDelta = 6,
                    speakingScoreUpdate = eval.scorePercent
                )
                repository.saveExamAttempt(
                    userId = currentUserId,
                    attemptType = task.exam,
                    sectionCode = "EO",
                    title = "${task.exam} EO • ${task.title}",
                    scorePercent = eval.scorePercent,
                    passed = eval.scorePercent >= 65,
                    cefrLevel = eval.estimatedCefr,
                    nclcBand = eval.estimatedNclc,
                    feedbackSummary = "${eval.strengths} | Next: ${eval.improvements}",
                    userResponseSnippet = clean.take(400)
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "EO grading failed", e)
                _errorMessage.value = e.localizedMessage ?: "Speaking evaluation failed."
            } finally {
                _isGradingSpeaking.value = false
            }
        }
    }

    fun clearSpeakingState() {
        _speakingEvaluation.value = null
        _speakingTranscript.value = ""
    }

    fun clearError() {
        _errorMessage.value = null
        audioController.clearError()
    }

    private fun estimateNclc(scorePercent: Int, cefr: String): String {
        val base = when (cefr) {
            "C1" -> 9
            "B2" -> 7
            "B1" -> 5
            else -> 4
        }
        val adjusted = when {
            scorePercent >= 90 -> (base + 1).coerceAtMost(10)
            scorePercent >= 70 -> base
            else -> (base - 1).coerceAtLeast(3)
        }
        return "NCLC $adjusted ($cefr)"
    }
}
