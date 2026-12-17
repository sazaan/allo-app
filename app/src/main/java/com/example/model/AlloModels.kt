package com.example.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

enum class CefrLevel(val code: String, val label: String, val subtitle: String) {
    A1("A1", "A1 • Découverte", "First conversations, café orders & present tense"),
    A2("A2", "A2 • Survie", "Daily life, past stories & shopping"),
    B1("B1", "B1 • Seuil", "Work, travel, opinions & NCLC 5–6 readiness"),
    B2("B2", "B2 • Avancé", "Debates, subjunctive & NCLC 7–9 TEF/TCF target"),
    C1("C1", "C1 • Autonome", "Nuance, idiomatic rhetoric & fluent mastery")
}

@Keep
@IgnoreExtraProperties
data class LearnerProfile(
    val userId: String = "",
    val displayName: String = "Learner",
    val targetExam: String = "TEF",
    val targetCefr: String = "B2",
    val dailyXpGoal: Long = 50L,
    val totalXp: Long = 0L,
    val weeklyXp: Long = 0L,
    val goldPlumes: Long = 50L,
    val currentStreak: Long = 0L,
    val longestStreak: Long = 0L,
    val lastActiveDate: String = "",
    val completedLessonIds: List<String> = emptyList(),
    val passedUnitRevisionIds: List<String> = emptyList(),
    val unlockedCefrLevels: List<String> = listOf("A1"),
    val ownedAccessoryIds: List<String> = listOf("none", "scarf_sage"),
    val equippedHatId: String = "none",
    val equippedScarfStyle: String = "scarf_sage",
    val earnedBadgeIds: List<String> = emptyList(),
    val readingScore: Long = 0L,
    val listeningScore: Long = 0L,
    val writingScore: Long = 0L,
    val speakingScore: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class DailyLog(
    val dateKey: String = "",
    val xpEarned: Long = 0L,
    val studyMinutes: Long = 0L,
    val lessonsPassed: Long = 0L,
    val unitRevisionsPassed: Long = 0L,
    val quizzesCompleted: Long = 0L,
    val translationsCount: Long = 0L,
    val pronunciationsCount: Long = 0L,
    val claimedQuestIds: List<String> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class SavedPhrase(
    @DocumentId val id: String = "",
    val sourceText: String = "",
    val frenchText: String = "",
    val ipaText: String = "",
    val grammarNote: String = "",
    val category: String = "Conversation",
    val mastered: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class ExamAttempt(
    @DocumentId val id: String = "",
    val attemptType: String = "QUIZ",
    val sectionCode: String = "MIXED",
    val title: String = "",
    val scorePercent: Long = 0L,
    val passed: Boolean = false,
    val cefrLevel: String = "A1",
    val nclcBand: String = "",
    val feedbackSummary: String = "",
    val userResponseSnippet: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class PronunciationProgress(
    @DocumentId val id: String = "",
    val guideId: String = "",
    val practiceCount: Long = 0L,
    val bestScore: Long = 0L,
    val mastered: Boolean = false,
    val lastFeedback: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

// Curriculum, Quiz, Boutique & Exam Domain Models
data class StudyCard(
    val french: String,
    val english: String,
    val ipa: String,
    val tip: String
)

enum class QuestionKind {
    MULTIPLE_CHOICE,
    LISTENING_CHOICE,
    FILL_BLANK
}

data class AssessmentQuestion(
    val id: String,
    val kind: QuestionKind = QuestionKind.MULTIPLE_CHOICE,
    val prompt: String,
    val frenchAudioPrompt: String? = null,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class CurriculumLesson(
    val id: String,
    val unitId: String,
    val cefr: CefrLevel,
    val orderInUnit: Int,
    val title: String,
    val subtitle: String,
    val xpReward: Int,
    val plumeReward: Int,
    val studyCards: List<StudyCard>,
    val testQuestions: List<AssessmentQuestion>
)

data class CurriculumUnit(
    val id: String,
    val cefr: CefrLevel,
    val orderInLevel: Int,
    val title: String,
    val description: String,
    val trophyTitle: String,
    val lessons: List<CurriculumLesson>,
    val revisionTestQuestions: List<AssessmentQuestion>,
    val revisionXpBonus: Int = 80,
    val revisionPlumeBonus: Int = 35
)

data class BoutiqueItem(
    val id: String,
    val name: String,
    val description: String,
    val category: String, // "hat" or "scarf"
    val costPlumes: Int
)

data class DailyQuest(
    val id: String,
    val title: String,
    val subtitle: String,
    val currentProgress: Int,
    val targetProgress: Int,
    val plumeReward: Int,
    val claimed: Boolean
)

data class LiveTranslationTurn(
    val id: String,
    val isFromFrench: Boolean,
    val originalText: String,
    val translatedText: String,
    val ipaGuide: String,
    val grammarNote: String,
    val formality: String,
    val saved: Boolean = false
)

data class PronunciationGuide(
    val id: String,
    val title: String,
    val phonemeLabel: String,
    val cefr: String,
    val mouthTip: String,
    val contrastHint: String,
    val examples: List<StudyCard>
)

data class WritingPromptTask(
    val id: String,
    val exam: String, // TEF or TCF
    val sectionLabel: String,
    val cefrTarget: String,
    val title: String,
    val instructions: String,
    val minWords: Int,
    val suggestedMinutes: Int
)

data class SpeakingPromptTask(
    val id: String,
    val exam: String,
    val sectionLabel: String,
    val cefrTarget: String,
    val title: String,
    val scenario: String,
    val bulletHints: List<String>,
    val suggestedMinutes: Int
)

data class AiRubricEvaluation(
    val scorePercent: Int,
    val estimatedCefr: String,
    val estimatedNclc: String,
    val grammarScore: Int,
    val vocabularyScore: Int,
    val coherenceScore: Int,
    val taskScore: Int,
    val strengths: String,
    val improvements: String,
    val correctedSample: String
)

data class PronunciationEvaluation(
    val scorePercent: Int,
    val clarityLabel: String,
    val feedback: String,
    val tip: String
)

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}
