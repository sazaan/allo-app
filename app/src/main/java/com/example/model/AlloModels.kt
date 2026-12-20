package com.example.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

enum class CefrLevel(
    val code: String,
    val nclcRange: String,
    val label: String,
    val subtitle: String,
    val certificationFocus: String
) {
    A1(
        code = "A1",
        nclcRange = "NCLC 1–2",
        label = "A1 • Découverte (NCLC 1–2)",
        subtitle = "Phonetics, greetings, café orders, numbers & present tense",
        certificationFocus = "Beginner foundation for daily survival & A1 benchmarks"
    ),
    A2(
        code = "A2",
        nclcRange = "NCLC 3–4",
        label = "A2 • Survie (NCLC 3–4)",
        subtitle = "Past tenses (PC & imparfait), daily routines, shopping & housing",
        certificationFocus = "Everyday independence & TEF/TCF A2 residency bridge"
    ),
    B1(
        code = "B1",
        nclcRange = "NCLC 5–6",
        label = "B1 • Seuil (NCLC 5–6)",
        subtitle = "Pronouns, simple future, subjunctive & workplace fluency",
        certificationFocus = "Meets French Naturalization B1 & NCLC 5–6 thresholds"
    ),
    B2(
        code = "B2",
        nclcRange = "NCLC 7–8",
        label = "B2 • Avancé (NCLC 7–8)",
        subtitle = "Conditionals, persuasive argumentation & formal correspondence",
        certificationFocus = "Meets Canada Express Entry (IRCC NCLC 7+) & University B2"
    ),
    C1(
        code = "C1",
        nclcRange = "NCLC 9–10",
        label = "C1 • Autonome (NCLC 9–10)",
        subtitle = "Rhetorical synthesis, nuanced concession & idiomatic mastery",
        certificationFocus = "Max TEF/TCF bilingual bonus points & Grande École C1"
    ),
    C2(
        code = "C2",
        nclcRange = "NCLC 11–12",
        label = "C2 • Maîtrise (NCLC 11–12)",
        subtitle = "Near-native precision, literary registers, Francophone varieties & rhetoric",
        certificationFocus = "DALF C2 perfection & top-percentile 600–699 TEF/TCF mastery"
    )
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
    FILL_BLANK,
    WORD_BANK,
    MATCH_PAIRS,
    SPEAK_REPEAT
}

data class AssessmentQuestion(
    val id: String,
    val kind: QuestionKind = QuestionKind.MULTIPLE_CHOICE,
    val prompt: String,
    val frenchAudioPrompt: String? = null,
    val options: List<String> = emptyList(),
    val correctIndex: Int = 0,
    val explanation: String,
    val wordBankTokens: List<String> = emptyList(),
    val distractorTokens: List<String> = emptyList(),
    val matchPairs: List<Pair<String, String>> = emptyList(),
    val speakTargetFrench: String? = null,
    val speakTargetIpa: String? = null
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

data class CertificationSectionReport(
    val sectionCode: String,
    val label: String,
    val scorePercent: Int,
    val cefr: String,
    val nclc: Int,
    val tefScoreOutOf699: Int,
    val tcfScoreText: String
)

data class CertificationBenchmark(
    val id: String,
    val title: String,
    val subtitle: String,
    val requiredNclc: Int,
    val requiredCefr: String
)

enum class PipConversationScenario(
    val id: String,
    val title: String,
    val description: String,
    val starterFrench: String,
    val starterEnglish: String
) {
    CAFE_FREE(
        id = "cafe_free",
        title = "Libre • Café Chat",
        description = "Relaxed everyday French conversation with Pip",
        starterFrench = "Allô ! Je prends un café crème. De quoi veux-tu parler aujourd'hui ?",
        starterEnglish = "Hi! I'm having a café crème. What do you want to talk about today?"
    ),
    BAKERY_ORDER(
        id = "bakery",
        title = "Boulangerie & Market",
        description = "Order pastries, ask prices & chat politely",
        starterFrench = "Bonjour et bienvenue à la boulangerie ! Qu'est-ce qui vous ferait plaisir ce matin ?",
        starterEnglish = "Hello and welcome to the bakery! What would you like this morning?"
    ),
    WORK_INTERVIEW(
        id = "interview",
        title = "Entretien Pro",
        description = "Practice B1–B2 workplace & career French",
        starterFrench = "Bonjour ! Merci d'être venu(e). Pouvez-vous me présenter votre parcours en quelques mots ?",
        starterEnglish = "Hello! Thanks for coming. Can you briefly introduce your background?"
    ),
    HOUSING_DISPUTE(
        id = "housing",
        title = "Logement (TEF Sec A)",
        description = "Handle apartment questions & formal requests",
        starterFrench = "Allô, c'est le propriétaire. Vous m'avez appelé au sujet de l'appartement rue Victor-Hugo ?",
        starterEnglish = "Hello, this is the landlord. You called me about the apartment on Victor-Hugo street?"
    ),
    OPINION_DEBATE(
        id = "debate",
        title = "Débat (TEF/TCF B2–C1)",
        description = "Defend nuanced opinions with discourse connectors",
        starterFrench = "Selon vous, le télétravail améliore-t-il vraiment l'équilibre de vie ? Quel est votre avis ?",
        starterEnglish = "In your view, does remote work truly improve work-life balance? What is your opinion?"
    )
}

data class PipChatMessage(
    val id: String,
    val isFromPip: Boolean,
    val text: String,
    val englishTranslation: String = "",
    val gentleCorrection: String = "",
    val ipaFocus: String = "",
    val suggestedReplies: List<String> = emptyList(),
    val bookmarked: Boolean = false
)

enum class SrsRating(val label: String, val hint: String) {
    AGAIN("Again", "<10m"),
    HARD("Hard", "1d"),
    GOOD("Good", "3-6d"),
    EASY("Easy", "7d+")
}

data class SrsCardState(
    val cardKey: String,
    val box: Int = 0,
    val intervalDays: Int = 0,
    val dueEpochDay: Long = 0L
)

data class SrsDeckCard(
    val cardKey: String,
    val french: String,
    val english: String,
    val ipa: String,
    val tip: String,
    val originLabel: String,
    val cefrCode: String,
    val phraseId: String? = null,
    val state: SrsCardState
)

data class CulturalNote(
    val id: String,
    val title: String,
    val cefr: CefrLevel,
    val category: String,
    val region: String,
    val summary: String,
    val etiquetteTip: String,
    val frenchPhrase: String,
    val ipa: String,
    val englishMeaning: String,
    val linkedUnitIds: List<String> = emptyList()
)

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}
