package com.example.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.FrenchAiService
import com.example.data.AlloFirestoreRepository
import com.example.data.FrenchCurriculumCatalog
import com.example.data.InteractiveChallengeBuilder
import com.example.data.MistakeBookEngine
import com.example.data.MistakeEntry
import com.example.data.SpacedRepetitionEngine
import com.example.model.AssessmentQuestion
import com.example.model.CefrLevel
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.DailyLog
import com.example.model.ExamAttempt
import com.example.model.LearnerProfile
import com.example.model.SavedPhrase
import com.example.model.SrsCardState
import com.example.model.SrsDeckCard
import com.example.model.SrsRating
import com.example.model.UiState
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private const val TAG = "AlloMainVM"
private const val STOP_TIMEOUT_MS = 5000L

sealed interface ActiveLearningSession {
    data object None : ActiveLearningSession
    data class LessonStudy(val unit: CurriculumUnit, val lesson: CurriculumLesson, val cardIndex: Int = 0) : ActiveLearningSession
    data class Assessment(
        val mode: AssessmentMode,
        val title: String,
        val cefr: CefrLevel,
        val questions: List<AssessmentQuestion>,
        val currentIndex: Int = 0,
        val selectedOptionIndex: Int? = null,
        val answerChecked: Boolean = false,
        val correctCount: Int = 0,
        val comboStreak: Int = 0,
        val bestCombo: Int = 0,
        val unit: CurriculumUnit? = null,
        val lesson: CurriculumLesson? = null,
        val completed: Boolean = false,
        val earnedXp: Int = 0,
        val earnedPlumes: Int = 0
    ) : ActiveLearningSession

    data class SpacedRepetitionReview(
        val cards: List<SrsDeckCard>,
        val currentIndex: Int = 0,
        val revealed: Boolean = false,
        val reviewedCount: Int = 0,
        val reQueuedKeys: Set<String> = emptySet(),
        val updatedStates: Map<String, SrsCardState> = emptyMap(),
        val completed: Boolean = false,
        val earnedXp: Int = 0,
        val earnedPlumes: Int = 0
    ) : ActiveLearningSession

    data class MistakesReview(
        val entries: List<MistakeEntry>
    ) : ActiveLearningSession
}

enum class AssessmentMode {
    LESSON_TEST,
    UNIT_REVISION,
    PLACEMENT_JUMP
}

class AlloMainViewModel(
    private val repository: AlloFirestoreRepository,
    private val aiService: FrenchAiService,
    private val currentUserId: String,
    initialDisplayName: String?
) : ViewModel() {

    private fun toFlowUiError(error: Throwable, fallbackMsg: String): UiState.Error {
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) throw error
        val root = firestoreError ?: error
        Log.w(TAG, fallbackMsg, root)
        return UiState.Error(root.localizedMessage ?: fallbackMsg)
    }

    val profileState: StateFlow<UiState<LearnerProfile>> = repository.observeProfile(currentUserId)
        .map<LearnerProfile?, UiState<LearnerProfile>> { profile ->
            UiState.Success(profile ?: LearnerProfile(userId = currentUserId))
        }
        .catch { error ->
            emit(toFlowUiError(error, "Failed to sync learner profile"))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = UiState.Loading
        )

    val dailyLogsState: StateFlow<List<DailyLog>> = repository.observeDailyLogs(currentUserId)
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            Log.w(TAG, "Failed to load daily logs", firestoreError ?: error)
            emit(emptyList())
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = emptyList()
        )

    val savedPhrasesState: StateFlow<List<SavedPhrase>> = repository.observeSavedPhrases(currentUserId)
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            Log.w(TAG, "Failed to load saved phrases", firestoreError ?: error)
            emit(emptyList())
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = emptyList()
        )

    val examAttemptsState: StateFlow<List<ExamAttempt>> = repository.observeExamAttempts(currentUserId)
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            Log.w(TAG, "Failed to load exam attempts", firestoreError ?: error)
            emit(emptyList())
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = emptyList()
        )

    private val _selectedCefr = MutableStateFlow<CefrLevel?>(null)
    val selectedCefr: StateFlow<CefrLevel?> = _selectedCefr.asStateFlow()

    private val _learningSession = MutableStateFlow<ActiveLearningSession>(ActiveLearningSession.None)
    val learningSession: StateFlow<ActiveLearningSession> = _learningSession.asStateFlow()

    private val _isGeneratingAiQuestions = MutableStateFlow(false)
    val isGeneratingAiQuestions: StateFlow<Boolean> = _isGeneratingAiQuestions.asStateFlow()

    private val _srsLocalOverrides = MutableStateFlow<Map<String, SrsCardState>>(emptyMap())
    val srsLocalOverrides: StateFlow<Map<String, SrsCardState>> = _srsLocalOverrides.asStateFlow()

    private val _bannerMessage = MutableStateFlow<String?>(null)
    val bannerMessage: StateFlow<String?> = _bannerMessage.asStateFlow()

    init {
        viewModelScope.launch {
            val result = repository.ensureProfileInitialized(currentUserId, initialDisplayName)
            result.onFailure { err ->
                _bannerMessage.value = err.localizedMessage ?: "Unable to initialize cloud profile."
            }
        }
    }

    fun selectCefrLevel(level: CefrLevel?) {
        _selectedCefr.value = level
    }

    fun startLesson(unit: CurriculumUnit, lesson: CurriculumLesson) {
        _learningSession.value = ActiveLearningSession.LessonStudy(unit = unit, lesson = lesson, cardIndex = 0)
    }

    fun nextStudyCard() {
        val session = _learningSession.value as? ActiveLearningSession.LessonStudy ?: return
        val totalClassroomSteps = session.lesson.studyCards.size + 2
        if (session.cardIndex + 1 < totalClassroomSteps) {
            _learningSession.value = session.copy(cardIndex = session.cardIndex + 1)
        } else {
            startLessonTest(session.unit, session.lesson)
        }
    }

    fun prevStudyCard() {
        val session = _learningSession.value as? ActiveLearningSession.LessonStudy ?: return
        if (session.cardIndex > 0) {
            _learningSession.value = session.copy(cardIndex = session.cardIndex - 1)
        }
    }

    fun startLessonTest(unit: CurriculumUnit, lesson: CurriculumLesson) {
        _learningSession.value = ActiveLearningSession.Assessment(
            mode = AssessmentMode.LESSON_TEST,
            title = "Lesson Test • ${lesson.title}",
            cefr = lesson.cefr,
            questions = InteractiveChallengeBuilder.enrichLessonQuestions(lesson, unit.lessons),
            unit = unit,
            lesson = lesson
        )
    }

    fun startUnitRevisionTest(unit: CurriculumUnit, useAiRefresh: Boolean = false) {
        if (!useAiRefresh) {
            _learningSession.value = ActiveLearningSession.Assessment(
                mode = AssessmentMode.UNIT_REVISION,
                title = "Revision Test • ${unit.title}",
                cefr = unit.cefr,
                questions = InteractiveChallengeBuilder.enrichUnitRevisionQuestions(unit),
                unit = unit
            )
            return
        }
        viewModelScope.launch {
            _isGeneratingAiQuestions.value = true
            try {
                val aiQuestions = aiService.generateQuizQuestions(
                    topic = "${unit.title} (${unit.lessons.joinToString { it.title }})",
                    cefrLevel = unit.cefr.code,
                    count = 5
                )
                _learningSession.value = ActiveLearningSession.Assessment(
                    mode = AssessmentMode.UNIT_REVISION,
                    title = "AI Revision Test • ${unit.title}",
                    cefr = unit.cefr,
                    questions = aiQuestions,
                    unit = unit
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.w(TAG, "AI revision refresh failed; falling back to unit bank", e)
                _bannerMessage.value = "Using curated revision bank (${e.localizedMessage ?: "AI busy"})."
                _learningSession.value = ActiveLearningSession.Assessment(
                    mode = AssessmentMode.UNIT_REVISION,
                    title = "Revision Test • ${unit.title}",
                    cefr = unit.cefr,
                    questions = unit.revisionTestQuestions,
                    unit = unit
                )
            } finally {
                _isGeneratingAiQuestions.value = false
            }
        }
    }

    fun startPlacementJumpTest(targetLevel: CefrLevel) {
        val questions = FrenchCurriculumCatalog.placementQuestionsFor(targetLevel)
        if (questions.isEmpty()) return
        _learningSession.value = ActiveLearningSession.Assessment(
            mode = AssessmentMode.PLACEMENT_JUMP,
            title = "Jump Ahead to ${targetLevel.code}",
            cefr = targetLevel,
            questions = questions
        )
    }

    fun selectAssessmentOption(index: Int) {
        val s = _learningSession.value as? ActiveLearningSession.Assessment ?: return
        if (s.answerChecked || s.completed) return
        _learningSession.value = s.copy(selectedOptionIndex = index)
    }

    fun checkAssessmentAnswer() {
        val s = _learningSession.value as? ActiveLearningSession.Assessment ?: return
        val selected = s.selectedOptionIndex ?: return
        if (s.answerChecked) return
        val q = s.questions.getOrNull(s.currentIndex) ?: return
        val isCorrect = selected == q.correctIndex
        val newCorrect = if (isCorrect) s.correctCount + 1 else s.correctCount
        val newCombo = if (isCorrect) s.comboStreak + 1 else 0
        _learningSession.value = s.copy(
            answerChecked = true,
            correctCount = newCorrect,
            comboStreak = newCombo,
            bestCombo = maxOf(s.bestCombo, newCombo)
        )
        if (!isCorrect) {
            val answer = q.options.getOrNull(q.correctIndex).orEmpty()
            recordMistakeInCloud(
                cefr = s.cefr.code,
                sourceTitle = s.title,
                prompt = q.prompt,
                correctAnswer = answer,
                explanation = q.explanation
            )
        }
    }

    fun submitInteractiveAnswer(isCorrect: Boolean) {
        val s = _learningSession.value as? ActiveLearningSession.Assessment ?: return
        if (s.answerChecked || s.completed) return
        val q = s.questions.getOrNull(s.currentIndex)
        val newCorrect = if (isCorrect) s.correctCount + 1 else s.correctCount
        val newCombo = if (isCorrect) s.comboStreak + 1 else 0
        _learningSession.value = s.copy(
            selectedOptionIndex = if (isCorrect) 0 else -1,
            answerChecked = true,
            correctCount = newCorrect,
            comboStreak = newCombo,
            bestCombo = maxOf(s.bestCombo, newCombo)
        )
        if (!isCorrect && q != null) {
            val answer = q.speakTargetFrench
                ?: q.wordBankTokens.takeIf { it.isNotEmpty() }?.joinToString(" ")
                ?: q.options.getOrNull(q.correctIndex).orEmpty()
            if (answer.isNotBlank()) {
                recordMistakeInCloud(
                    cefr = s.cefr.code,
                    sourceTitle = s.title,
                    prompt = q.prompt,
                    correctAnswer = answer,
                    explanation = q.explanation
                )
            }
        }
    }

    fun advanceAssessment() {
        val s = _learningSession.value as? ActiveLearningSession.Assessment ?: return
        if (s.currentIndex + 1 < s.questions.size) {
            _learningSession.value = s.copy(
                currentIndex = s.currentIndex + 1,
                selectedOptionIndex = null,
                answerChecked = false
            )
            return
        }

        val total = s.questions.size.coerceAtLeast(1)
        val scorePercent = ((s.correctCount.toFloat() / total.toFloat()) * 100f).toInt()
        val passed = scorePercent >= 80

        val baseXp = when (s.mode) {
            AssessmentMode.LESSON_TEST -> s.lesson?.xpReward ?: 30
            AssessmentMode.UNIT_REVISION -> s.unit?.revisionXpBonus ?: 80
            AssessmentMode.PLACEMENT_JUMP -> 60
        }
        val perfectBonus = if (scorePercent == 100) 15 else 0
        val earnedXp = if (passed) baseXp + perfectBonus else 10
        val earnedPlumes = if (passed) {
            when (s.mode) {
                AssessmentMode.LESSON_TEST -> (s.lesson?.plumeReward ?: 10) + if (scorePercent == 100) 5 else 0
                AssessmentMode.UNIT_REVISION -> (s.unit?.revisionPlumeBonus ?: 35) + if (scorePercent == 100) 10 else 0
                AssessmentMode.PLACEMENT_JUMP -> 30
            }
        } else 3

        _learningSession.value = s.copy(
            completed = true,
            earnedXp = earnedXp,
            earnedPlumes = earnedPlumes
        )

        persistAssessmentOutcome(s, scorePercent, passed, earnedXp, earnedPlumes)
    }

    private fun persistAssessmentOutcome(
        s: ActiveLearningSession.Assessment,
        scorePercent: Int,
        passed: Boolean,
        earnedXp: Int,
        earnedPlumes: Int
    ) {
        viewModelScope.launch {
            var unlockCefr: String? = null
            var earnedBadge: String? = null

            if (passed && s.mode == AssessmentMode.UNIT_REVISION && s.unit != null) {
                earnedBadge = s.unit.id
                val levelUnits = FrenchCurriculumCatalog.unitsForLevel(s.unit.cefr)
                val maxOrder = levelUnits.maxOfOrNull { it.orderInLevel } ?: s.unit.orderInLevel
                if (s.unit.orderInLevel == maxOrder) {
                    val nextLevel = CefrLevel.entries.getOrNull(s.unit.cefr.ordinal + 1)
                    if (nextLevel != null) {
                        unlockCefr = nextLevel.code
                    }
                }
            } else if (passed && s.mode == AssessmentMode.PLACEMENT_JUMP) {
                unlockCefr = s.cefr.code
            }

            val attemptType = when (s.mode) {
                AssessmentMode.LESSON_TEST -> "LESSON_TEST"
                AssessmentMode.UNIT_REVISION -> "UNIT_REVISION"
                AssessmentMode.PLACEMENT_JUMP -> "PLACEMENT"
            }

            repository.recordLearningProgress(
                userId = currentUserId,
                xpDelta = earnedXp,
                plumesDelta = earnedPlumes,
                studyMinutesDelta = 4,
                completedLessonId = if (passed && s.mode == AssessmentMode.LESSON_TEST) s.lesson?.id else null,
                passedUnitRevisionId = if (passed && s.mode == AssessmentMode.UNIT_REVISION) s.unit?.id else null,
                unlockedCefrLevel = unlockCefr,
                earnedBadgeId = earnedBadge
            )

            repository.saveExamAttempt(
                userId = currentUserId,
                attemptType = attemptType,
                sectionCode = s.lesson?.id ?: s.unit?.id ?: s.cefr.code,
                title = s.title,
                scorePercent = scorePercent,
                passed = passed,
                cefrLevel = s.cefr.code,
                nclcBand = s.cefr.nclcRange,
                feedbackSummary = "${s.correctCount}/${s.questions.size} correct • Best combo ${s.bestCombo}x",
                userResponseSnippet = ""
            )

            if (passed && s.mode == AssessmentMode.PLACEMENT_JUMP) {
                _selectedCefr.value = s.cefr
            }
        }
    }

    fun retryActiveAssessment() {
        val s = _learningSession.value as? ActiveLearningSession.Assessment ?: return
        _learningSession.value = s.copy(
            currentIndex = 0,
            selectedOptionIndex = null,
            answerChecked = false,
            correctCount = 0,
            comboStreak = 0,
            bestCombo = 0,
            completed = false,
            earnedXp = 0,
            earnedPlumes = 0
        )
    }

    fun startSpacedRepetitionReview(profile: LearnerProfile) {
        val mergedState = mergedSrsStateMap()
        val queue = SpacedRepetitionEngine.buildDueQueue(
            profile = profile,
            savedPhrases = savedPhrasesState.value,
            stateMap = mergedState,
            maxCards = 12,
            includeUpcomingIfEmpty = true
        )
        _learningSession.value = ActiveLearningSession.SpacedRepetitionReview(
            cards = queue,
            completed = queue.isEmpty()
        )
    }

    fun revealSrsCard() {
        val s = _learningSession.value as? ActiveLearningSession.SpacedRepetitionReview ?: return
        if (s.completed || s.revealed) return
        _learningSession.value = s.copy(revealed = true)
    }

    fun rateSrsCard(rating: SrsRating) {
        val s = _learningSession.value as? ActiveLearningSession.SpacedRepetitionReview ?: return
        if (s.completed) return
        val card = s.cards.getOrNull(s.currentIndex) ?: return
        val nextState = SpacedRepetitionEngine.applyRating(card.state, rating)

        _srsLocalOverrides.value = _srsLocalOverrides.value + (card.cardKey to nextState)
        val updatedSessionStates = s.updatedStates + (card.cardKey to nextState)

        // Update SavedPhrase mastery flag in cloud if this card comes from Phrasebook
        if (card.phraseId != null && (rating == SrsRating.EASY || rating == SrsRating.AGAIN)) {
            viewModelScope.launch {
                repository.togglePhraseMastered(
                    userId = currentUserId,
                    phraseId = card.phraseId,
                    mastered = (rating == SrsRating.EASY)
                )
            }
        }

        val shouldRequeue = rating == SrsRating.AGAIN && card.cardKey !in s.reQueuedKeys
        val nextCards = if (shouldRequeue) {
            s.cards + card.copy(state = nextState)
        } else {
            s.cards
        }
        val nextReQueued = if (shouldRequeue) s.reQueuedKeys + card.cardKey else s.reQueuedKeys
        val nextReviewedCount = s.reviewedCount + 1

        if (s.currentIndex + 1 < nextCards.size) {
            _learningSession.value = s.copy(
                cards = nextCards,
                currentIndex = s.currentIndex + 1,
                revealed = false,
                reviewedCount = nextReviewedCount,
                reQueuedKeys = nextReQueued,
                updatedStates = updatedSessionStates
            )
            return
        }

        val xp = (nextReviewedCount * 5).coerceIn(15, 65)
        val plumes = if (nextReviewedCount >= 5) 15 else 8
        _learningSession.value = s.copy(
            cards = nextCards,
            reviewedCount = nextReviewedCount,
            reQueuedKeys = nextReQueued,
            updatedStates = updatedSessionStates,
            completed = true,
            earnedXp = xp,
            earnedPlumes = plumes
        )

        val fullMerged = mergedSrsStateMap() + updatedSessionStates
        val snapshot = SpacedRepetitionEngine.serializeStateSnapshot(fullMerged)
        viewModelScope.launch {
            repository.recordLearningProgress(
                userId = currentUserId,
                xpDelta = xp,
                plumesDelta = plumes,
                studyMinutesDelta = (nextReviewedCount / 2).coerceAtLeast(2),
                quizIncrement = 1
            )
            repository.saveExamAttempt(
                userId = currentUserId,
                attemptType = "QUIZ",
                sectionCode = "SRS_REVIEW",
                title = "Spaced Repetition ($nextReviewedCount cards)",
                scorePercent = 100,
                passed = true,
                cefrLevel = card.cefrCode.takeIf { it in listOf("A1", "A2", "B1", "B2", "C1") } ?: "A1",
                nclcBand = "SM-2 Sync",
                feedbackSummary = "Reviewed $nextReviewedCount cards for long-term retention",
                userResponseSnippet = snapshot
            )
        }
    }

    fun mergedSrsStateMap(): Map<String, SrsCardState> {
        return SpacedRepetitionEngine.extractStateMap(examAttemptsState.value) + _srsLocalOverrides.value
    }

    fun closeLearningSession() {
        _learningSession.value = ActiveLearningSession.None
    }

    fun claimQuest(questId: String, plumeReward: Int) {
        viewModelScope.launch {
            repository.claimDailyQuest(currentUserId, questId, plumeReward)
                .onFailure { _bannerMessage.value = it.localizedMessage ?: "Couldn't claim quest." }
                .onSuccess { _bannerMessage.value = "+$plumeReward Gold Plumes claimed!" }
        }
    }

    fun buyOrEquipAccessory(accessoryId: String, category: String, costPlumes: Int) {
        viewModelScope.launch {
            repository.purchaseOrEquipAccessory(currentUserId, accessoryId, category, costPlumes)
                .onFailure { _bannerMessage.value = it.localizedMessage ?: "Purchase could not be completed." }
                .onSuccess { _bannerMessage.value = "Pip's look updated!" }
        }
    }

    fun updatePreferences(targetExam: String, targetCefr: String, dailyXpGoal: Long) {
        viewModelScope.launch {
            repository.updateLearnerPreferences(currentUserId, targetExam, targetCefr, dailyXpGoal)
                .onFailure { _bannerMessage.value = it.localizedMessage ?: "Failed to save preferences." }
                .onSuccess { _bannerMessage.value = "Study goals synced across devices." }
        }
    }

    fun togglePhraseMastered(phraseId: String, mastered: Boolean) {
        viewModelScope.launch {
            repository.togglePhraseMastered(currentUserId, phraseId, mastered)
                .onFailure { _bannerMessage.value = it.localizedMessage ?: "Failed to update phrase." }
        }
    }

    fun deletePhrase(phraseId: String) {
        viewModelScope.launch {
            repository.deletePhrase(currentUserId, phraseId)
                .onFailure { _bannerMessage.value = it.localizedMessage ?: "Failed to delete phrase." }
        }
    }

    fun saveWordOfDay(sourceText: String, frenchText: String, ipaText: String, note: String) {
        viewModelScope.launch {
            repository.savePhrase(
                userId = currentUserId,
                sourceText = sourceText,
                frenchText = frenchText,
                ipaText = ipaText,
                grammarNote = note,
                category = "Word of the Day"
            ).onSuccess {
                _bannerMessage.value = "Saved to your cloud Phrasebook!"
            }.onFailure {
                _bannerMessage.value = it.localizedMessage ?: "Failed to save phrase."
            }
        }
    }

    fun completeOnboarding(
        targetExam: String,
        targetCefr: String,
        dailyXpGoal: Long,
        placedLevel: CefrLevel,
        diagnosticScorePercent: Int?
    ) {
        viewModelScope.launch {
            val unlocked = FrenchCurriculumCatalog.levelsUnlockedUpTo(placedLevel)
            repository.completeOnboardingPlacement(
                userId = currentUserId,
                targetExam = targetExam,
                targetCefr = targetCefr,
                dailyXpGoal = dailyXpGoal,
                unlockedLevels = unlocked
            ).onSuccess {
                if (placedLevel != CefrLevel.A1) {
                    _selectedCefr.value = placedLevel
                }
                if (diagnosticScorePercent != null) {
                    repository.recordLearningProgress(
                        userId = currentUserId,
                        xpDelta = 25,
                        plumesDelta = 15,
                        studyMinutesDelta = 3,
                        unlockedCefrLevel = placedLevel.code
                    )
                    repository.saveExamAttempt(
                        userId = currentUserId,
                        attemptType = "PLACEMENT",
                        sectionCode = "ONBOARDING",
                        title = "Diagnostic Placement • ${placedLevel.code}",
                        scorePercent = diagnosticScorePercent,
                        passed = placedLevel != CefrLevel.A1,
                        cefrLevel = placedLevel.code,
                        nclcBand = placedLevel.nclcRange,
                        feedbackSummary = "Initial CEFR diagnostic placed learner at ${placedLevel.code}",
                        userResponseSnippet = ""
                    )
                }
                _bannerMessage.value = "Bienvenue ! Your French plan is ready at ${placedLevel.code}."
            }.onFailure {
                _bannerMessage.value = it.localizedMessage ?: "Couldn't save onboarding preferences."
            }
        }
    }

    fun startMistakesReview() {
        val entries = MistakeBookEngine.extractMistakes(examAttemptsState.value)
        _learningSession.value = ActiveLearningSession.MistakesReview(entries = entries)
    }

    fun markMistakeMastered(entry: MistakeEntry) {
        val current = _learningSession.value as? ActiveLearningSession.MistakesReview
        if (current != null) {
            _learningSession.value = current.copy(entries = current.entries.filterNot { it.key == entry.key })
        }
        viewModelScope.launch {
            if (entry.attemptDocId.isNotBlank()) {
                repository.deleteExamAttempt(currentUserId, entry.attemptDocId)
            }
            repository.recordLearningProgress(
                userId = currentUserId,
                xpDelta = 8,
                plumesDelta = 3,
                studyMinutesDelta = 1
            )
            _bannerMessage.value = "Mistake mastered! +8 XP"
        }
    }

    private fun recordMistakeInCloud(
        cefr: String,
        sourceTitle: String,
        prompt: String,
        correctAnswer: String,
        explanation: String
    ) {
        if (prompt.isBlank() || correctAnswer.isBlank()) return
        val key = MistakeBookEngine.buildKey(prompt, correctAnswer)
        val existingKeys = MistakeBookEngine.extractMistakes(examAttemptsState.value).map { it.key }.toSet()
        if (key in existingKeys) return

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

    fun clearBanner() {
        _bannerMessage.value = null
    }
}
