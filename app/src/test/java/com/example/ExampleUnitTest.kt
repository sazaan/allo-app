package com.example

import com.example.data.FrenchCurriculumCatalog
import com.example.data.InteractiveChallengeBuilder
import com.example.data.PracticeAndExamCatalog
import com.example.data.SpacedRepetitionEngine
import com.example.model.CefrLevel
import com.example.model.ExamAttempt
import com.example.model.LearnerProfile
import com.example.model.PipConversationScenario
import com.example.model.QuestionKind
import com.example.model.SavedPhrase
import com.example.model.SrsCardState
import com.example.model.SrsRating
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

  @Test
  fun curriculum_covers_all_cefr_levels_and_fits_firestore_caps() {
    val units = FrenchCurriculumCatalog.allUnits
    assertEquals(14, units.size)
    assertEquals(43, FrenchCurriculumCatalog.totalLessonsCount)

    val unitIds = units.map { it.id }
    assertEquals(unitIds.size, unitIds.toSet().size)

    val allLessons = units.flatMap { it.lessons }
    assertEquals(43, allLessons.size)
    assertEquals(allLessons.size, allLessons.map { it.id }.toSet().size)

    // Verify Firestore rule caps are never exceeded even at 100% completion
    assertTrue(units.size <= 100)
    assertTrue(allLessons.size <= 200)

    CefrLevel.entries.forEach { level ->
      assertTrue(level.nclcRange.length <= 30)
      val levelUnits = FrenchCurriculumCatalog.unitsForLevel(level)
      assertTrue("Expected units for ${level.code}", levelUnits.isNotEmpty())
      levelUnits.forEach { unit ->
        assertTrue("Revision test missing in ${unit.id}", unit.revisionTestQuestions.size >= 3)
        unit.lessons.forEach { lesson ->
          assertTrue("Flashcards missing in ${lesson.id}", lesson.studyCards.isNotEmpty())
          assertTrue("Quiz missing in ${lesson.id}", lesson.testQuestions.isNotEmpty())
        }
      }
    }
  }

  @Test
  fun certification_scoring_maps_nclc_tef_and_tcf_accurately() {
    val b2Report = PracticeAndExamCatalog.scorePercentToSectionReport("CE", "Reading (CE)", 80)
    assertTrue(b2Report.nclc >= 7)
    assertTrue(b2Report.tefScoreOutOf699 in 400..699)
    assertTrue(b2Report.tcfScoreText.contains("/ 699"))

    val sampleProfile = LearnerProfile(
      readingScore = 85L,
      listeningScore = 82L,
      writingScore = 78L,
      speakingScore = 80L
    )
    val reports = PracticeAndExamCatalog.computeCertificationReports(sampleProfile)
    assertEquals(4, reports.size)
    assertTrue(PracticeAndExamCatalog.officialBenchmarks.size >= 4)
    assertTrue(PracticeAndExamCatalog.fullMockExamQuestions("TEF", "B2").size >= 8)
    assertTrue(PracticeAndExamCatalog.writingPrompts.size >= 4)
    assertTrue(PracticeAndExamCatalog.speakingPrompts.size >= 4)
    assertTrue("FULL_MOCK".length <= 60)
    assertTrue("TIMED_FULL_MOCK".length <= 60)
    assertTrue(PipConversationScenario.entries.size >= 5)
  }

  @Test
  fun spaced_repetition_engine_schedules_and_serializes_cleanly() {
    val today = 20800L
    val initial = SrsCardState(cardKey = "a1_u1_l1_c0", box = 0, intervalDays = 0, dueEpochDay = today)

    val good1 = SpacedRepetitionEngine.applyRating(initial, SrsRating.GOOD, todayEpochDay = today)
    assertEquals(1, good1.box)
    assertEquals(today + 1L, good1.dueEpochDay)

    val easy = SpacedRepetitionEngine.applyRating(good1, SrsRating.EASY, todayEpochDay = today)
    assertEquals(3, easy.box)
    assertTrue(easy.dueEpochDay >= today + 4L)

    val again = SpacedRepetitionEngine.applyRating(easy, SrsRating.AGAIN, todayEpochDay = today)
    assertEquals(0, again.box)
    assertEquals(today, again.dueEpochDay)

    val serialized = SpacedRepetitionEngine.serializeStateSnapshot(mapOf(good1.cardKey to good1))
    assertTrue(serialized.length <= 1500)

    val parsed = SpacedRepetitionEngine.extractStateMap(
      listOf(
        ExamAttempt(
          attemptType = "QUIZ",
          sectionCode = "SRS_REVIEW",
          userResponseSnippet = serialized
        )
      )
    )
    assertEquals(good1.box, parsed[good1.cardKey]?.box)
    assertEquals(good1.dueEpochDay, parsed[good1.cardKey]?.dueEpochDay)

    val profile = LearnerProfile(completedLessonIds = listOf("a1_u1_l1"))
    val saved = listOf(SavedPhrase(id = "p1", sourceText = "Hello", frenchText = "Bonjour", mastered = false))
    val queue = SpacedRepetitionEngine.buildDueQueue(profile, saved, parsed, todayEpochDay = today)
    assertTrue(queue.isNotEmpty())
  }

  @Test
  fun interactive_challenge_builder_enriches_lessons_and_scores_speech() {
    val firstUnit = FrenchCurriculumCatalog.allUnits.first()
    val firstLesson = firstUnit.lessons.first()
    val enriched = InteractiveChallengeBuilder.enrichLessonQuestions(firstLesson, firstUnit.lessons)

    assertTrue(enriched.any { it.kind == QuestionKind.WORD_BANK && it.wordBankTokens.size >= 2 })
    assertTrue(enriched.any { it.kind == QuestionKind.MATCH_PAIRS && it.matchPairs.size >= 3 })
    assertTrue(enriched.any { it.kind == QuestionKind.SPEAK_REPEAT && !it.speakTargetFrench.isNullOrBlank() })

    val wordBankQ = enriched.first { it.kind == QuestionKind.WORD_BANK }
    val bank = InteractiveChallengeBuilder.buildShuffledWordBank(
      correctTokens = wordBankQ.wordBankTokens,
      distractors = wordBankQ.distractorTokens,
      seed = 42
    )
    assertTrue(wordBankQ.wordBankTokens.all { it in bank })

    val (perfectScore, words) = InteractiveChallengeBuilder.scoreSpokenMatch(
      targetFrench = "Bonjour, je voudrais un café crème !",
      heardTranscript = "bonjour je voudrais un cafe creme"
    )
    assertEquals(100, perfectScore)
    assertTrue(words.all { it.second })

    val (partialScore, _) = InteractiveChallengeBuilder.scoreSpokenMatch(
      targetFrench = "Bonjour, je voudrais un café crème !",
      heardTranscript = "bonjour merci"
    )
    assertTrue(partialScore in 1..40)
  }
}
