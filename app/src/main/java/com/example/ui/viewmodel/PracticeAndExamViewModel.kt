package com.example.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.FrenchAiService
import com.example.audio.SpeechAudioController
import com.example.data.AlloFirestoreRepository
import com.example.data.MistakeBookEngine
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
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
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
    val comboStreak: Int = 0,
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

    // Strict Timed Exam Simulation state
    private val _isStrictTimedExam = MutableStateFlow(false)
    val isStrictTimedExam: StateFlow<Boolean> = _isStrictTimedExam.asStateFlow()

    private val _examRemainingSeconds = MutableStateFlow(0)
    val examRemainingSeconds: StateFlow<Int> = _examRemainingSeconds.asStateFlow()

    private val _examTotalSeconds = MutableStateFlow(0)
    val examTotalSeconds: StateFlow<Int> = _examTotalSeconds.asStateFlow()

    private val _timedSelections = MutableStateFlow<Map<Int, Int>>(emptyMap())
    val timedSelections: StateFlow<Map<Int, Int>> = _timedSelections.asStateFlow()

    private val _timedAudioPlays = MutableStateFlow<Map<Int, Int>>(emptyMap())
    val timedAudioPlays: StateFlow<Map<Int, Int>> = _timedAudioPlays.asStateFlow()

    private val _timedOutOnSubmit = MutableStateFlow(false)
    val timedOutOnSubmit: StateFlow<Boolean> = _timedOutOnSubmit.asStateFlow()

    private var examTickerJob: Job? = null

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
            correctCount = if (ok) q.correctCount + 1 else q.correctCount,
            comboStreak = if (ok) q.comboStreak + 1 else 0
        )
        if (!ok) {
            logStudyMistake(
                cefr = q.cefr,
                sourceTitle = "${q.topic} (${q.cefr})",
                prompt = item.prompt,
                correctAnswer = item.options.getOrNull(item.correctIndex).orEmpty(),
                explanation = item.explanation
            )
        }
    }

    fun submitQuizInteractiveOutcome(isCorrect: Boolean) {
        val q = _quizState.value ?: return
        if (q.checked || q.finished) return
        val item = q.questions.getOrNull(q.index)
        _quizState.value = q.copy(
            selectedOption = if (isCorrect) 0 else -1,
            checked = true,
            correctCount = if (isCorrect) q.correctCount + 1 else q.correctCount,
            comboStreak = if (isCorrect) q.comboStreak + 1 else 0
        )
        if (!isCorrect && item != null) {
            val answer = item.speakTargetFrench
                ?: item.wordBankTokens.takeIf { it.isNotEmpty() }?.joinToString(" ")
                ?: item.options.getOrNull(item.correctIndex).orEmpty()
            logStudyMistake(
                cefr = q.cefr,
                sourceTitle = "${q.topic} (${q.cefr})",
                prompt = item.prompt,
                correctAnswer = answer,
                explanation = item.explanation
            )
        }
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
        audioController.startListening(audioController.frenchLocaleTag.value) { heard ->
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

    fun startObjectiveExamSection(
        sectionCode: String,
        useAiFresh: Boolean = false,
        strictTimed: Boolean = false
    ) {
        val exam = _selectedExam.value
        val cefr = _selectedExamCefr.value
        _errorMessage.value = null

        if (!useAiFresh) {
            val questions = when (sectionCode) {
                "CO" -> PracticeAndExamCatalog.listeningQuestions(exam, cefr)
                "FULL_MOCK" -> PracticeAndExamCatalog.fullMockExamQuestions(exam, cefr)
                else -> PracticeAndExamCatalog.readingQuestions(exam, cefr)
            }
            launchObjectiveSet(sectionCode, questions, strictTimed)
            return
        }

        viewModelScope.launch {
            _isLoadingQuiz.value = true
            try {
                val sectionLabel = when (sectionCode) {
                    "CO" -> "$exam Listening Comprehension (CO) audio dialogues"
                    "FULL_MOCK" -> "$exam Full Certification Mock combining Reading (CE) & Listening (CO)"
                    else -> "$exam Reading Comprehension & Lexique (CE)"
                }
                val qCount = if (sectionCode == "FULL_MOCK") 8 else 5
                val questions = aiService.generateQuizQuestions(
                    topic = sectionLabel,
                    cefrLevel = cefr,
                    count = qCount
                )
                launchObjectiveSet(sectionCode, questions, strictTimed)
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

    private fun launchObjectiveSet(
        sectionCode: String,
        questions: List<AssessmentQuestion>,
        strictTimed: Boolean
    ) {
        examTickerJob?.cancel()
        _activeExamSection.value = sectionCode
        _activeExamObjectiveQuestions.value = questions
        _examQuestionIndex.value = 0
        _examSelectedOption.value = null
        _examChecked.value = false
        _examCorrectCount.value = 0
        _examObjectiveFinished.value = false
        _isStrictTimedExam.value = strictTimed
        _timedSelections.value = emptyMap()
        _timedAudioPlays.value = emptyMap()
        _timedOutOnSubmit.value = false

        if (strictTimed && questions.isNotEmpty()) {
            val secPerQ = if (sectionCode == "CE") 45 else 50
            val totalSecs = (questions.size * secPerQ).coerceAtLeast(120)
            _examTotalSeconds.value = totalSecs
            _examRemainingSeconds.value = totalSecs
            examTickerJob = viewModelScope.launch {
                while (_examRemainingSeconds.value > 0 && !_examObjectiveFinished.value) {
                    delay(1000L)
                    if (_examObjectiveFinished.value) break
                    val next = (_examRemainingSeconds.value - 1).coerceAtLeast(0)
                    _examRemainingSeconds.value = next
                    if (next == 0) {
                        finishTimedObjectiveExam(timedOut = true)
                        break
                    }
                }
            }
        } else {
            _examTotalSeconds.value = 0
            _examRemainingSeconds.value = 0
        }
    }

    fun selectTimedOption(questionIndex: Int, optionIndex: Int) {
        if (!_isStrictTimedExam.value || _examObjectiveFinished.value) return
        _timedSelections.value = _timedSelections.value + (questionIndex to optionIndex)
    }

    fun jumpToTimedQuestion(index: Int) {
        val qs = _activeExamObjectiveQuestions.value
        if (index in qs.indices) {
            _examQuestionIndex.value = index
        }
    }

    fun playTimedAudioWithLimit(questionIndex: Int, frenchText: String): Boolean {
        val used = _timedAudioPlays.value[questionIndex] ?: 0
        if (_isStrictTimedExam.value && used >= 2) {
            return false
        }
        _timedAudioPlays.value = _timedAudioPlays.value + (questionIndex to (used + 1))
        audioController.speakFrench(frenchText, slow = false)
        return true
    }

    fun finishTimedObjectiveExam(timedOut: Boolean = false) {
        if (_examObjectiveFinished.value) return
        examTickerJob?.cancel()
        val qs = _activeExamObjectiveQuestions.value
        val picks = _timedSelections.value
        val correct = qs.indices.count { idx -> picks[idx] == qs[idx].correctIndex }
        _examCorrectCount.value = correct
        _timedOutOnSubmit.value = timedOut
        _examObjectiveFinished.value = true

        val section = _activeExamSection.value ?: "CE"
        val total = qs.size.coerceAtLeast(1)
        val score = ((correct.toFloat() / total.toFloat()) * 100f).toInt()
        val nclc = estimateNclc(score, _selectedExamCefr.value)
        val exam = _selectedExam.value
        val isFullMock = section == "FULL_MOCK"
        val xpAward = if (isFullMock) 90 else 50
        val plumeAward = if (isFullMock) {
            if (score >= 70) 40 else 18
        } else {
            if (score >= 75) 25 else 12
        }

        val elapsedMinutes = ((_examTotalSeconds.value - _examRemainingSeconds.value) / 60).coerceAtLeast(2)

        viewModelScope.launch {
            repository.recordLearningProgress(
                userId = currentUserId,
                xpDelta = xpAward,
                plumesDelta = plumeAward,
                studyMinutesDelta = elapsedMinutes,
                readingScoreUpdate = if (section == "CE" || isFullMock) score else null,
                listeningScoreUpdate = if (section == "CO" || isFullMock) score else null
            )
            repository.saveExamAttempt(
                userId = currentUserId,
                attemptType = exam,
                sectionCode = "TIMED_$section",
                title = "Timed $exam ${if (isFullMock) "Full Mock" else section} (${_selectedExamCefr.value})",
                scorePercent = score,
                passed = score >= 70,
                cefrLevel = _selectedExamCefr.value,
                nclcBand = nclc,
                feedbackSummary = "$correct/${qs.size} correct${if (timedOut) " (Time expired)" else ""} • $nclc",
                userResponseSnippet = ""
            )
        }

        // Capture up to 3 missed items from timed simulation into Mistakes Notebook
        qs.indices
            .filter { idx -> picks[idx] != qs[idx].correctIndex }
            .take(3)
            .forEach { idx ->
                val q = qs[idx]
                logStudyMistake(
                    cefr = _selectedExamCefr.value,
                    sourceTitle = "Timed $exam $section",
                    prompt = q.prompt,
                    correctAnswer = q.options.getOrNull(q.correctIndex).orEmpty(),
                    explanation = q.explanation
                )
            }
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
        } else {
            logStudyMistake(
                cefr = _selectedExamCefr.value,
                sourceTitle = "${_selectedExam.value} ${_activeExamSection.value ?: "CE"}",
                prompt = q.prompt,
                correctAnswer = q.options.getOrNull(q.correctIndex).orEmpty(),
                explanation = q.explanation
            )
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
            val isFullMock = section == "FULL_MOCK"
            val xpAward = if (isFullMock) 75 else 40
            val plumeAward = if (isFullMock) {
                if (score >= 70) 35 else 15
            } else {
                if (score >= 75) 20 else 10
            }

            viewModelScope.launch {
                repository.recordLearningProgress(
                    userId = currentUserId,
                    xpDelta = xpAward,
                    plumesDelta = plumeAward,
                    studyMinutesDelta = if (isFullMock) 12 else 5,
                    readingScoreUpdate = if (section == "CE" || isFullMock) score else null,
                    listeningScoreUpdate = if (section == "CO" || isFullMock) score else null
                )
                repository.saveExamAttempt(
                    userId = currentUserId,
                    attemptType = exam,
                    sectionCode = section,
                    title = if (isFullMock) "$exam Full Mock (${_selectedExamCefr.value})" else "$exam $section (${_selectedExamCefr.value})",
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
        examTickerJob?.cancel()
        _isStrictTimedExam.value = false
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
        audioController.startListening(audioController.frenchLocaleTag.value) { heard ->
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

    fun logStudyMistake(
        cefr: String,
        sourceTitle: String,
        prompt: String,
        correctAnswer: String,
        explanation: String
    ) {
        if (prompt.isBlank() || correctAnswer.isBlank()) return
        val key = MistakeBookEngine.buildKey(prompt, correctAnswer)
        viewModelScope.launch {
            repository.saveExamAttempt(
                userId = currentUserId,
                attemptType = "QUIZ",
                sectionCode = MistakeBookEngine.MISTAKE_SECTION_CODE,
                title = sourceTitle.take(140),
                scorePercent = 0,
                passed = false,
                cefrLevel = cefr.take(10).ifBlank { "A1" },
                nclcBand = "Mistake",
                feedbackSummary = explanation.take(1500),
                userResponseSnippet = MistakeBookEngine.encodeSnippet(key, prompt, correctAnswer)
            )
        }
    }

    fun recordPracticeLabRound(
        title: String,
        sectionCode: String,
        cefr: String,
        scorePercent: Int,
        xp: Int,
        plumes: Int
    ) {
        viewModelScope.launch {
            repository.recordLearningProgress(
                userId = currentUserId,
                xpDelta = xp,
                plumesDelta = plumes,
                studyMinutesDelta = 4,
                quizIncrement = 1
            )
            repository.saveExamAttempt(
                userId = currentUserId,
                attemptType = "QUIZ",
                sectionCode = sectionCode,
                title = title,
                scorePercent = scorePercent,
                passed = scorePercent >= 75,
                cefrLevel = cefr,
                nclcBand = "",
                feedbackSummary = "$scorePercent% accuracy",
                userResponseSnippet = ""
            )
        }
    }

    private fun estimateNclc(scorePercent: Int, cefr: String): String {
        val base = when (cefr) {
            "C2" -> 11
            "C1" -> 9
            "B2" -> 7
            "B1" -> 5
            else -> 4
        }
        val adjusted = when {
            scorePercent >= 90 -> (base + 1).coerceAtMost(12)
            scorePercent >= 70 -> base
            else -> (base - 1).coerceAtLeast(3)
        }
        return "NCLC $adjusted ($cefr)"
    }
}
