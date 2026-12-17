package com.example.data

import com.example.model.ExamAttempt
import com.example.model.LearnerProfile
import com.example.model.SavedPhrase
import com.example.model.SrsCardState
import com.example.model.SrsDeckCard
import com.example.model.SrsRating

/**
 * Pure-Kotlin SM-2-inspired spaced-repetition scheduler.
 * Persists compact progress tokens inside cloud ExamAttempt history (`SRS_REVIEW`)
 * and SavedPhrase mastery flags so due queues stay synced across devices.
 */
object SpacedRepetitionEngine {

    private const val MILLIS_PER_DAY = 86_400_000L

    fun currentEpochDay(nowMillis: Long = System.currentTimeMillis()): Long =
        nowMillis / MILLIS_PER_DAY

    fun extractStateMap(examAttempts: List<ExamAttempt>): Map<String, SrsCardState> {
        // Oldest -> newest so later reviews overwrite earlier state for each cardKey
        val map = mutableMapOf<String, SrsCardState>()
        examAttempts
            .filter { it.sectionCode == "SRS_REVIEW" && it.userResponseSnippet.isNotBlank() }
            .sortedBy { it.createdAt?.seconds ?: 0L }
            .forEach { attempt ->
                attempt.userResponseSnippet.split(";").forEach { token ->
                    val clean = token.trim()
                    if (clean.isEmpty()) return@forEach
                    val eqIdx = clean.indexOf('=')
                    val atIdx = clean.indexOf('@')
                    if (eqIdx <= 0 || atIdx <= eqIdx + 1) return@forEach
                    val key = clean.substring(0, eqIdx)
                    val boxAndInterval = clean.substring(eqIdx + 1, atIdx).split(":")
                    val box = boxAndInterval.getOrNull(0)?.toIntOrNull() ?: 0
                    val interval = boxAndInterval.getOrNull(1)?.toIntOrNull() ?: intervalForBox(box)
                    val dueDay = clean.substring(atIdx + 1).toLongOrNull() ?: 0L
                    map[key] = SrsCardState(
                        cardKey = key,
                        box = box.coerceIn(0, 6),
                        intervalDays = interval.coerceAtLeast(0),
                        dueEpochDay = dueDay
                    )
                }
            }
        return map
    }

    fun applyRating(
        previous: SrsCardState,
        rating: SrsRating,
        todayEpochDay: Long = currentEpochDay()
    ): SrsCardState {
        return when (rating) {
            SrsRating.AGAIN -> SrsCardState(
                cardKey = previous.cardKey,
                box = 0,
                intervalDays = 0,
                dueEpochDay = todayEpochDay
            )
            SrsRating.HARD -> {
                val nextBox = previous.box.coerceAtLeast(1)
                SrsCardState(
                    cardKey = previous.cardKey,
                    box = nextBox,
                    intervalDays = 1,
                    dueEpochDay = todayEpochDay + 1L
                )
            }
            SrsRating.GOOD -> {
                val nextBox = (previous.box + 1).coerceIn(1, 6)
                val interval = intervalForBox(nextBox)
                SrsCardState(
                    cardKey = previous.cardKey,
                    box = nextBox,
                    intervalDays = interval,
                    dueEpochDay = todayEpochDay + interval.toLong()
                )
            }
            SrsRating.EASY -> {
                val nextBox = (previous.box + 2).coerceIn(2, 6)
                val interval = (intervalForBox(nextBox) * 1.4f).toInt().coerceAtLeast(4)
                SrsCardState(
                    cardKey = previous.cardKey,
                    box = nextBox,
                    intervalDays = interval,
                    dueEpochDay = todayEpochDay + interval.toLong()
                )
            }
        }
    }

    private fun intervalForBox(box: Int): Int = when (box) {
        0 -> 0
        1 -> 1
        2 -> 3
        3 -> 6
        4 -> 14
        5 -> 30
        else -> 60
    }

    fun serializeStateSnapshot(states: Map<String, SrsCardState>): String {
        // Keep newest/most relevant entries within Firestore 1500-char userResponseSnippet limit
        val tokens = states.values
            .sortedByDescending { it.dueEpochDay }
            .map { "${it.cardKey}=${it.box}:${it.intervalDays}@${it.dueEpochDay}" }
        val sb = StringBuilder()
        for (tok in tokens) {
            val nextLen = if (sb.isEmpty()) tok.length else sb.length + 1 + tok.length
            if (nextLen > 1450) break
            if (sb.isNotEmpty()) sb.append(';')
            sb.append(tok)
        }
        return sb.toString()
    }

    /**
     * Collects reviewable cards from completed lessons (prioritizing older units first)
     * plus cloud-saved phrases. Falls back to Lesson 1 starter cards if none completed yet.
     */
    fun buildAllCandidateCards(
        profile: LearnerProfile,
        savedPhrases: List<SavedPhrase>,
        stateMap: Map<String, SrsCardState>,
        todayEpochDay: Long = currentEpochDay()
    ): List<SrsDeckCard> {
        val candidates = mutableListOf<SrsDeckCard>()
        val completedIds = profile.completedLessonIds.toSet()

        val sourceUnits = FrenchCurriculumCatalog.allUnits
        for (unit in sourceUnits) {
            for (lesson in unit.lessons) {
                val includeLesson = lesson.id in completedIds ||
                    (completedIds.isEmpty() && unit.id == "a1_u1" && lesson.orderInUnit == 1)
                if (!includeLesson) continue
                lesson.studyCards.forEachIndexed { idx, card ->
                    val key = "${lesson.id}_c$idx"
                    val state = stateMap[key] ?: SrsCardState(
                        cardKey = key,
                        box = if (lesson.id in completedIds) 1 else 0,
                        intervalDays = 0,
                        dueEpochDay = todayEpochDay
                    )
                    candidates += SrsDeckCard(
                        cardKey = key,
                        french = card.french,
                        english = card.english,
                        ipa = card.ipa,
                        tip = card.tip,
                        originLabel = "${unit.cefr.code} • ${lesson.title}",
                        cefrCode = unit.cefr.code,
                        state = state
                    )
                }
            }
        }

        savedPhrases.forEach { phrase ->
            val key = "phr_${phrase.id.take(18)}"
            val fallbackBox = if (phrase.mastered) 3 else 0
            val defaultDue = if (phrase.mastered) todayEpochDay + 3L else todayEpochDay
            val state = stateMap[key] ?: SrsCardState(
                cardKey = key,
                box = fallbackBox,
                intervalDays = intervalForBox(fallbackBox),
                dueEpochDay = defaultDue
            )
            candidates += SrsDeckCard(
                cardKey = key,
                french = phrase.frenchText,
                english = phrase.sourceText,
                ipa = phrase.ipaText,
                tip = phrase.grammarNote.ifBlank { "Saved from ${phrase.category}" },
                originLabel = "Phrasebook • ${phrase.category}",
                cefrCode = "Saved",
                phraseId = phrase.id,
                state = state
            )
        }

        return candidates
    }

    fun buildDueQueue(
        profile: LearnerProfile,
        savedPhrases: List<SavedPhrase>,
        stateMap: Map<String, SrsCardState>,
        maxCards: Int = 12,
        includeUpcomingIfEmpty: Boolean = true,
        todayEpochDay: Long = currentEpochDay()
    ): List<SrsDeckCard> {
        val all = buildAllCandidateCards(profile, savedPhrases, stateMap, todayEpochDay)
        val dueNow = all
            .filter { it.state.dueEpochDay <= todayEpochDay }
            .sortedWith(compareBy<SrsDeckCard> { it.state.dueEpochDay }.thenBy { it.state.box })
        if (dueNow.isNotEmpty() || !includeUpcomingIfEmpty) {
            return dueNow.take(maxCards)
        }
        return all.sortedBy { it.state.dueEpochDay }.take(maxCards.coerceAtMost(8))
    }
}
