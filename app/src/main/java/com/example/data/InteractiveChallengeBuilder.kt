package com.example.data

import com.example.model.AssessmentQuestion
import com.example.model.CurriculumLesson
import com.example.model.CurriculumUnit
import com.example.model.QuestionKind
import com.example.model.StudyCard
import java.text.Normalizer
import kotlin.random.Random

object InteractiveChallengeBuilder {

    private val fallbackDistractors = listOf(
        "bonjour", "merci", "toujours", "demain", "avec", "sans",
        "pourquoi", "beaucoup", "maintenant", "ensemble", "cependant", "plutôt"
    )

    fun enrichLessonQuestions(
        lesson: CurriculumLesson,
        unitLessons: List<CurriculumLesson>
    ): List<AssessmentQuestion> {
        val base = lesson.testQuestions
        if (lesson.studyCards.isEmpty()) return base

        val unitCards = (lesson.studyCards + unitLessons.flatMap { it.studyCards })
            .distinctBy { it.french.trim() }

        val wordBankQuestion = buildWordBankQuestion(
            idPrefix = lesson.id,
            cards = lesson.studyCards,
            poolCards = unitCards
        )
        val matchPairsQuestion = buildMatchPairsQuestion(
            idPrefix = lesson.id,
            cards = unitCards
        )
        val speakQuestion = buildSpeakRepeatQuestion(
            idPrefix = lesson.id,
            cards = lesson.studyCards,
            avoidFrench = wordBankQuestion?.frenchAudioPrompt
        )

        val result = mutableListOf<AssessmentQuestion>()
        if (base.isNotEmpty()) result += base[0]
        if (wordBankQuestion != null) result += wordBankQuestion
        if (base.size > 1) result += base[1]
        if (matchPairsQuestion != null) result += matchPairsQuestion
        if (base.size > 2) result.addAll(base.drop(2))
        if (speakQuestion != null) result += speakQuestion

        return result
    }

    fun enrichUnitRevisionQuestions(unit: CurriculumUnit): List<AssessmentQuestion> {
        val base = unit.revisionTestQuestions
        val unitCards = unit.lessons.flatMap { it.studyCards }.distinctBy { it.french.trim() }
        if (unitCards.isEmpty()) return base

        val wordBankQuestion = buildWordBankQuestion(
            idPrefix = "${unit.id}_rev",
            cards = unitCards,
            poolCards = unitCards
        )
        val matchPairsQuestion = buildMatchPairsQuestion(
            idPrefix = "${unit.id}_rev",
            cards = unitCards
        )

        val result = mutableListOf<AssessmentQuestion>()
        if (base.isNotEmpty()) result += base[0]
        if (wordBankQuestion != null) result += wordBankQuestion
        if (base.size > 1) result += base[1]
        if (matchPairsQuestion != null) result += matchPairsQuestion
        if (base.size > 2) result.addAll(base.drop(2))
        return result
    }

    private fun buildWordBankQuestion(
        idPrefix: String,
        cards: List<StudyCard>,
        poolCards: List<StudyCard>
    ): AssessmentQuestion? {
        val naturalCards = cards.filterNot {
            it.french.contains('•') || it.french.contains('≠') || it.french.contains('→')
        }.ifEmpty { cards }
        val candidate = naturalCards.firstOrNull { tokenizeFrenchSentence(it.french).size in 3..8 }
            ?: naturalCards.firstOrNull { tokenizeFrenchSentence(it.french).size >= 2 }
            ?: return null

        val tokens = tokenizeFrenchSentence(candidate.french)
        if (tokens.size < 2) return null

        val tokenLower = tokens.map { it.lowercase() }.toSet()
        val distractors = poolCards
            .flatMap { tokenizeFrenchSentence(it.french) }
            .plus(fallbackDistractors)
            .map { it.trim() }
            .filter { it.length >= 2 && it.lowercase() !in tokenLower }
            .distinctBy { it.lowercase() }
            .take(3)

        return AssessmentQuestion(
            id = "${idPrefix}_wordbank",
            kind = QuestionKind.WORD_BANK,
            prompt = "Arrange the French words to match:\n« ${candidate.english} »",
            frenchAudioPrompt = candidate.french,
            explanation = "« ${candidate.french} » — ${candidate.tip}",
            wordBankTokens = tokens,
            distractorTokens = distractors
        )
    }

    private fun buildMatchPairsQuestion(
        idPrefix: String,
        cards: List<StudyCard>
    ): AssessmentQuestion? {
        val pairs = cards
            .map { card ->
                shortenCardSide(card.french, 42) to shortenCardSide(card.english, 42)
            }
            .distinctBy { it.first.lowercase() }
            .distinctBy { it.second.lowercase() }
            .take(4)

        if (pairs.size < 3) return null

        return AssessmentQuestion(
            id = "${idPrefix}_match",
            kind = QuestionKind.MATCH_PAIRS,
            prompt = "Tap each French card and match it with its English meaning",
            explanation = "Active matching strengthens recall between French phrasing and meaning.",
            matchPairs = pairs
        )
    }

    private fun buildSpeakRepeatQuestion(
        idPrefix: String,
        cards: List<StudyCard>,
        avoidFrench: String?
    ): AssessmentQuestion? {
        val naturalCards = cards.filterNot {
            it.french.contains('•') || it.french.contains('≠') || it.french.contains('→')
        }.ifEmpty { cards }
        val candidate = naturalCards.firstOrNull {
            it.french != avoidFrench && tokenizeFrenchSentence(it.french).size in 2..9
        } ?: naturalCards.firstOrNull {
            tokenizeFrenchSentence(it.french).isNotEmpty()
        } ?: return null

        return AssessmentQuestion(
            id = "${idPrefix}_speak",
            kind = QuestionKind.SPEAK_REPEAT,
            prompt = "Speak aloud with Pip — tap the mic and say this phrase in French:",
            frenchAudioPrompt = candidate.french,
            explanation = "« ${candidate.french} » means « ${candidate.english} ». ${candidate.tip}",
            speakTargetFrench = candidate.french,
            speakTargetIpa = candidate.ipa
        )
    }

    fun tokenizeFrenchSentence(french: String): List<String> {
        val firstClause = french
            .substringBefore("—")
            .substringBefore("/")
            .substringBefore("•")
            .substringBefore("→")
            .trim()
        return firstClause
            .split(Regex("\\s+"))
            .map { token ->
                token.trim { ch ->
                    ch in setOf('.', ',', '!', '?', ';', ':', '«', '»', '"', '(', ')')
                }
            }
            .filter { it.isNotBlank() }
    }

    fun buildShuffledWordBank(
        correctTokens: List<String>,
        distractors: List<String>,
        seed: Int
    ): List<String> {
        val combined = (correctTokens + distractors.take(3)).toMutableList()
        if (combined.size <= 1) return combined
        combined.shuffle(Random(seed))
        if (combined.take(correctTokens.size) == correctTokens && combined.size > 1) {
            val first = combined.removeAt(0)
            combined.add(first)
        }
        return combined
    }

    fun normalizeFrenchForCompare(text: String): String {
        val normalized = Normalizer.normalize(text.lowercase(), Normalizer.Form.NFD)
        val noDiacritics = normalized.replace(Regex("\\p{InCombiningDiacriticalMarks}+"), "")
        return noDiacritics
            .replace('’', '\'')
            .replace('\'', ' ')
            .replace('-', ' ')
            .replace(Regex("[^a-z0-9\\s]"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    fun scoreSpokenMatch(targetFrench: String, heardTranscript: String): Pair<Int, List<Pair<String, Boolean>>> {
        val targetDisplayWords = tokenizeFrenchSentence(targetFrench)
        if (targetDisplayWords.isEmpty()) return 100 to emptyList()

        val heardNormalized = normalizeFrenchForCompare(heardTranscript)
        val heardWords = heardNormalized.split(' ').filter { it.isNotBlank() }.toSet()

        val wordResults = targetDisplayWords.map { rawWord ->
            val cleanWordParts = normalizeFrenchForCompare(rawWord)
                .split(' ')
                .filter { it.isNotBlank() }
            val matched = cleanWordParts.isNotEmpty() && cleanWordParts.any { part ->
                part in heardWords || heardWords.any { h ->
                    h == part || (part.length >= 4 && (h.startsWith(part.take(4)) || part.startsWith(h.take(4))))
                }
            }
            rawWord to matched
        }
        val hits = wordResults.count { it.second }
        val percent = ((hits.toFloat() / targetDisplayWords.size.toFloat()) * 100f).toInt().coerceIn(0, 100)
        return percent to wordResults
    }

    private fun shortenCardSide(text: String, maxChars: Int): String {
        val primary = text.substringBefore(" / ").substringBefore(" — ").trim()
        return if (primary.length <= maxChars) primary else primary.take(maxChars - 1).trimEnd() + "…"
    }
}
