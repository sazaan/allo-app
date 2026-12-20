package com.example

import com.example.data.CulturalNotesCatalog
import com.example.data.DictationCatalog
import com.example.data.FrenchCurriculumCatalog
import com.example.data.FrenchTense
import com.example.data.InteractiveChallengeBuilder
import com.example.data.LessonTeachingEngine
import com.example.data.MistakeBookEngine
import com.example.data.PracticeAndExamCatalog
import com.example.data.SpacedRepetitionEngine
import com.example.data.SubscriptionEngine
import com.example.data.VerbConjugationCatalog
import com.example.model.CefrLevel
import com.example.model.DailyAiQuotaFeature
import com.example.model.EntitlementStatus
import com.example.model.ExamAttempt
import com.example.model.LearnerProfile
import com.example.model.PipConversationScenario
import com.example.model.QuestionKind
import com.example.model.SavedPhrase
import com.example.model.SrsCardState
import com.example.model.SrsRating
import com.example.model.SubscriptionCatalog
import com.example.model.SubscriptionTier
import com.example.model.UserEntitlement
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Base64

class ExampleUnitTest {

  @Test
  fun curriculum_covers_all_a1_to_c2_levels_and_fits_firestore_caps() {
    val units = FrenchCurriculumCatalog.allUnits
    assertEquals(26, units.size)
    assertEquals(123, FrenchCurriculumCatalog.totalLessonsCount)

    val unitIds = units.map { it.id }
    assertEquals(unitIds.size, unitIds.toSet().size)

    val allLessons = units.flatMap { it.lessons }
    assertEquals(123, allLessons.size)
    assertEquals(allLessons.size, allLessons.map { it.id }.toSet().size)

    // Verify legacy cloud-compatible IDs remain preserved
    val legacyLessonIds = listOf(
      "a1_u1_l1", "a1_u1_l2", "a1_u1_l3", "a1_u2_l1", "a1_u2_l2", "a1_u2_l3", "a1_u3_l1", "a1_u3_l2", "a1_u3_l3",
      "a2_u1_l1", "a2_u1_l2", "a2_u1_l3", "a2_u2_l1", "a2_u2_l2", "a2_u2_l3", "a2_u3_l1", "a2_u3_l2", "a2_u3_l3",
      "b1_u1_l1", "b1_u1_l2", "b1_u1_l3", "b1_u2_l1", "b1_u2_l2", "b1_u2_l3", "b1_u3_l1", "b1_u3_l2", "b1_u3_l3",
      "b2_u1_l1", "b2_u1_l2", "b2_u1_l3", "b2_u2_l1", "b2_u2_l2", "b2_u2_l3", "b2_u3_l1", "b2_u3_l2", "b2_u3_l3",
      "c1_u1_l1", "c1_u1_l2", "c1_u1_l3", "c1_u2_l1", "c1_u2_l2", "c1_u2_l3"
    )
    val lessonIdSet = allLessons.map { it.id }.toSet()
    legacyLessonIds.forEach { legacyId ->
      assertTrue("Missing legacy lesson ID $legacyId", legacyId in lessonIdSet)
    }

    // Verify Firestore rule caps are never exceeded even at 100% completion
    assertTrue(units.size <= 100)
    assertTrue(allLessons.size <= 200)

    val seenQuestionIds = mutableSetOf<String>()

    CefrLevel.entries.forEach { level ->
      assertTrue(level.nclcRange.length <= 30)
      val levelUnits = FrenchCurriculumCatalog.unitsForLevel(level)
      assertTrue("Expected units for ${level.code}", levelUnits.isNotEmpty())
      if (level != CefrLevel.A1) {
        assertTrue("Expected placement questions for ${level.code}", FrenchCurriculumCatalog.placementQuestionsFor(level).size >= 6)
      }
      levelUnits.forEach { unit ->
        assertTrue("Revision test needs >= 8 questions in ${unit.id}", unit.revisionTestQuestions.size >= 8)
        unit.revisionTestQuestions.forEach { q ->
          assertTrue("Duplicate revision question id ${q.id}", seenQuestionIds.add(q.id))
          assertTrue("Invalid options in ${q.id}", q.correctIndex in q.options.indices)
        }
        unit.lessons.forEach { lesson ->
          assertTrue("Flashcards need >= 8 cards in ${lesson.id}", lesson.studyCards.size >= 8)
          assertTrue("Quiz needs >= 8 questions in ${lesson.id}", lesson.testQuestions.size >= 8)
          lesson.testQuestions.forEach { q ->
            assertTrue("Duplicate lesson question id ${q.id}", seenQuestionIds.add(q.id))
            assertTrue("Invalid options in ${q.id}", q.correctIndex in q.options.indices)
          }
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

    val c2Report = PracticeAndExamCatalog.scorePercentToSectionReport("CE", "Reading (CE)", 98)
    assertEquals(12, c2Report.nclc)
    assertEquals("C2", c2Report.cefr)
    assertTrue(c2Report.tefScoreOutOf699 >= 600)

    val sampleProfile = LearnerProfile(
      readingScore = 85L,
      listeningScore = 82L,
      writingScore = 78L,
      speakingScore = 80L
    )
    val reports = PracticeAndExamCatalog.computeCertificationReports(sampleProfile)
    assertEquals(4, reports.size)
    assertTrue(PracticeAndExamCatalog.officialBenchmarks.size >= 5)
    assertTrue(PracticeAndExamCatalog.pronunciationGuides.size >= 8)
    listOf("B1", "B2", "C1", "C2").forEach { cefr ->
      assertTrue("Expected full mock exam for $cefr", PracticeAndExamCatalog.fullMockExamQuestions("TEF", cefr).size >= 11)
    }
    PracticeAndExamCatalog.quizTopics.forEach { topic ->
      assertTrue("Expected >= 6 quiz items for $topic", PracticeAndExamCatalog.starterQuizFor(topic, "C2").size >= 6)
    }
    assertTrue(PracticeAndExamCatalog.writingPrompts.size >= 6)
    assertTrue(PracticeAndExamCatalog.speakingPrompts.size >= 6)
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
  fun interactive_challenge_builder_enriches_all_lessons_and_scores_speech() {
    FrenchCurriculumCatalog.allUnits.forEach { unit ->
      unit.lessons.forEach { lesson ->
        val enriched = InteractiveChallengeBuilder.enrichLessonQuestions(lesson, unit.lessons)
        assertTrue("Expected >= 10 enriched challenges in ${lesson.id}", enriched.size >= 10)
        assertTrue("Missing WORD_BANK in ${lesson.id}", enriched.any { it.kind == QuestionKind.WORD_BANK && it.wordBankTokens.size >= 2 })
        assertTrue("Missing MATCH_PAIRS in ${lesson.id}", enriched.any { it.kind == QuestionKind.MATCH_PAIRS && it.matchPairs.size >= 3 })
        assertTrue("Missing SPEAK_REPEAT in ${lesson.id}", enriched.any { it.kind == QuestionKind.SPEAK_REPEAT && !it.speakTargetFrench.isNullOrBlank() })
      }
    }

    val firstUnit = FrenchCurriculumCatalog.allUnits.first()
    val firstLesson = firstUnit.lessons.first()
    val wordBankQ = InteractiveChallengeBuilder.enrichLessonQuestions(firstLesson, firstUnit.lessons)
      .first { it.kind == QuestionKind.WORD_BANK }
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

  @Test
  fun teaching_engine_builds_complete_guides_for_all_123_lessons() {
    val units = FrenchCurriculumCatalog.allUnits
    val guides = units.flatMap { unit ->
      unit.lessons.map { lesson -> lesson to LessonTeachingEngine.buildGuide(lesson, unit) }
    }
    assertEquals(123, guides.size)

    guides.forEach { (lesson, guide) ->
      assertEquals(lesson.id, guide.lessonId)
      assertTrue("Missing overviewSummary in ${lesson.id}", guide.overviewSummary.isNotBlank())
      assertTrue("Missing coreRuleTitle in ${lesson.id}", guide.coreRuleTitle.isNotBlank())
      assertTrue("Missing keyTakeaways in ${lesson.id}", guide.keyTakeaways.isNotEmpty())
      assertTrue("Missing patternFormula in ${lesson.id}", guide.patternFormula.isNotBlank())
      assertTrue("Missing patternExamples in ${lesson.id}", guide.patternExamples.isNotEmpty())
      assertTrue("Expected at least 2 dialogue lines in ${lesson.id}", guide.dialogueLines.size >= 2)

      val firstCard = lesson.studyCards.first()
      val tokens = LessonTeachingEngine.wordBreakdown(firstCard)
      assertTrue("Expected word breakdown tokens for ${lesson.id}", tokens.isNotEmpty())
      assertTrue(tokens.all { it.word.isNotBlank() && it.roleOrMeaning.isNotBlank() })
      assertTrue("Missing culturalNote title in ${lesson.id}", guide.culturalNote.title.isNotBlank())
      assertTrue("Missing culturalNote phrase in ${lesson.id}", guide.culturalNote.frenchPhrase.isNotBlank())
    }
  }

  @Test
  fun cultural_notes_catalog_covers_all_cefr_levels_and_26_units() {
    val notes = CulturalNotesCatalog.allNotes
    assertEquals(26, notes.size)
    assertEquals(notes.size, notes.map { it.id }.toSet().size)

    notes.forEach { note ->
      assertTrue("Blank title in ${note.id}", note.title.isNotBlank())
      assertTrue("Blank region in ${note.id}", note.region.isNotBlank())
      assertTrue("Invalid category in ${note.id}", note.category in CulturalNotesCatalog.categories)
      assertTrue("Blank summary in ${note.id}", note.summary.isNotBlank())
      assertTrue("Blank etiquetteTip in ${note.id}", note.etiquetteTip.isNotBlank())
      assertTrue("Blank frenchPhrase in ${note.id}", note.frenchPhrase.isNotBlank())
      assertTrue("Blank ipa in ${note.id}", note.ipa.isNotBlank())
      assertTrue("Blank englishMeaning in ${note.id}", note.englishMeaning.isNotBlank())
    }

    CefrLevel.entries.forEach { level ->
      assertTrue("Expected cultural notes for ${level.code}", CulturalNotesCatalog.notesForLevel(level).isNotEmpty())
    }

    FrenchCurriculumCatalog.allUnits.forEach { unit ->
      val unitNote = CulturalNotesCatalog.noteForUnit(unit.id)
      assertTrue("Unit ${unit.id} missing dedicated linked cultural note", unit.id in unitNote.linkedUnitIds)
    }
  }

  @Test
  fun onboarding_diagnostic_conjugation_dictation_and_mistakes_work_cleanly() {
    // 1. Diagnostic Placement
    val diag = FrenchCurriculumCatalog.diagnosticPlacementQuestions
    assertEquals(8, diag.size)
    diag.forEach { q ->
      assertTrue("Invalid option index in ${q.id}", q.correctIndex in q.options.indices)
    }
    assertEquals(CefrLevel.A1, FrenchCurriculumCatalog.evaluateDiagnosticPlacement(0))
    assertEquals(CefrLevel.A2, FrenchCurriculumCatalog.evaluateDiagnosticPlacement(3))
    assertEquals(CefrLevel.B1, FrenchCurriculumCatalog.evaluateDiagnosticPlacement(4))
    assertEquals(CefrLevel.B2, FrenchCurriculumCatalog.evaluateDiagnosticPlacement(5))
    assertEquals(CefrLevel.C1, FrenchCurriculumCatalog.evaluateDiagnosticPlacement(7))
    assertEquals(CefrLevel.C2, FrenchCurriculumCatalog.evaluateDiagnosticPlacement(8))
    assertEquals(listOf("A1", "A2", "B1"), FrenchCurriculumCatalog.levelsUnlockedUpTo(CefrLevel.B1))

    // 2. Conjugation Lab (20 verbs x 6 tenses x 6 pronouns)
    val verbs = VerbConjugationCatalog.verbs
    assertEquals(20, verbs.size)
    verbs.forEach { verb ->
      FrenchTense.entries.forEach { tense ->
        val forms = verb.formsByTense[tense]
        assertEquals("Expected 6 conjugated forms for ${verb.infinitive} in ${tense.name}", 6, forms?.size)
      }
    }
    val drills = VerbConjugationCatalog.generateDrillItems(FrenchTense.SUBJONCTIF, count = 6)
    assertEquals(6, drills.size)
    assertTrue(drills.all { it.tense == FrenchTense.SUBJONCTIF })

    // 3. Dictation Catalog & Strict Accent Grading
    assertEquals(24, DictationCatalog.items.size)
    CefrLevel.entries.forEach { level ->
      assertEquals(4, DictationCatalog.itemsForLevel(level).size)
    }
    val exactGrade = DictationCatalog.gradeDictation("Un café crème, s'il vous plaît.", "Un café crème, s'il vous plaît.")
    assertEquals(100, exactGrade.accuracyPercent)
    assertTrue(exactGrade.isPass)

    val missingAccent = DictationCatalog.gradeDictation("Un café crème", "Un cafe creme")
    assertTrue(missingAccent.accuracyPercent < 100)
    assertEquals(2, missingAccent.missingOrAccentCount)

    // 4. Mistakes Notebook Engine
    val k1 = MistakeBookEngine.buildKey("Translate coffee", "le café")
    val k2 = MistakeBookEngine.buildKey("Conjugate être (nous)", "sommes")
    val attempts = listOf(
      ExamAttempt(
        id = "doc_1",
        attemptType = "QUIZ",
        sectionCode = MistakeBookEngine.MISTAKE_SECTION_CODE,
        title = "Quiz • A1",
        cefrLevel = "A1",
        feedbackSummary = "Masculine noun takes le",
        userResponseSnippet = MistakeBookEngine.encodeSnippet(k1, "Translate coffee", "le café")
      ),
      ExamAttempt(
        id = "doc_1_dup",
        attemptType = "QUIZ",
        sectionCode = MistakeBookEngine.MISTAKE_SECTION_CODE,
        title = "Quiz • A1",
        cefrLevel = "A1",
        feedbackSummary = "Duplicate key should dedup",
        userResponseSnippet = MistakeBookEngine.encodeSnippet(k1, "Translate coffee", "le café")
      ),
      ExamAttempt(
        id = "doc_2",
        attemptType = "QUIZ",
        sectionCode = MistakeBookEngine.MISTAKE_SECTION_CODE,
        title = "Verb Lab • être",
        cefrLevel = "A1",
        feedbackSummary = "Irregular nous sommes",
        userResponseSnippet = MistakeBookEngine.encodeSnippet(k2, "Conjugate être (nous)", "sommes")
      ),
      ExamAttempt(
        id = "doc_ignore",
        attemptType = "TEF",
        sectionCode = "EE",
        title = "TEF EE",
        cefrLevel = "B2",
        feedbackSummary = "Good structure",
        userResponseSnippet = "Madame, Monsieur..."
      )
    )
    val extracted = MistakeBookEngine.extractMistakes(attempts)
    assertEquals(2, extracted.size)
    assertEquals("le café", extracted[0].correctAnswer)
    assertEquals("sommes", extracted[1].correctAnswer)
  }

  @Test
  fun subscription_catalog_gates_quotas_and_renewal_work_accurately() {
    // 1. Catalog pricing and paisa conversion
    assertEquals(3, SubscriptionCatalog.allPlans.size)
    assertEquals(499, SubscriptionCatalog.MONTHLY.amountNpr)
    assertEquals(49900L, SubscriptionCatalog.MONTHLY.amountPaisa)
    assertEquals(30, SubscriptionCatalog.MONTHLY.durationDays)

    assertEquals(1299, SubscriptionCatalog.QUARTERLY.amountNpr)
    assertEquals(129900L, SubscriptionCatalog.QUARTERLY.amountPaisa)
    assertEquals(90, SubscriptionCatalog.QUARTERLY.durationDays)

    assertEquals(3999, SubscriptionCatalog.ANNUAL.amountNpr)
    assertEquals(399900L, SubscriptionCatalog.ANNUAL.amountPaisa)
    assertEquals(365, SubscriptionCatalog.ANNUAL.durationDays)
    assertTrue(SubscriptionCatalog.ANNUAL.isBestValue)
    assertEquals(SubscriptionCatalog.ANNUAL.id, SubscriptionCatalog.planById("unknown").id)

    // 2. Free vs. Pro tier feature gates
    assertTrue(SubscriptionEngine.isCefrLevelUnlockedForTier(CefrLevel.A1, isPro = false))
    CefrLevel.entries.filter { it != CefrLevel.A1 }.forEach { level ->
      assertFalse("Expected ${level.code} locked for Free", SubscriptionEngine.isCefrLevelUnlockedForTier(level, isPro = false))
      assertTrue("Expected ${level.code} unlocked for Pro", SubscriptionEngine.isCefrLevelUnlockedForTier(level, isPro = true))
    }

    assertTrue(SubscriptionEngine.isVerbTenseUnlockedForTier(FrenchTense.PRESENT, isPro = false))
    FrenchTense.entries.filter { it != FrenchTense.PRESENT }.forEach { tense ->
      assertFalse("Expected $tense locked for Free", SubscriptionEngine.isVerbTenseUnlockedForTier(tense, isPro = false))
      assertTrue("Expected $tense unlocked for Pro", SubscriptionEngine.isVerbTenseUnlockedForTier(tense, isPro = true))
    }

    assertTrue(SubscriptionEngine.isDictationLevelAllowedForTier(CefrLevel.A1, isPro = false))
    assertFalse(SubscriptionEngine.isDictationLevelAllowedForTier(null, isPro = false))
    assertFalse(SubscriptionEngine.isDictationLevelAllowedForTier(CefrLevel.B2, isPro = false))
    assertTrue(SubscriptionEngine.isDictationLevelAllowedForTier(null, isPro = true))

    assertTrue(SubscriptionEngine.isCulturalNoteAllowedForTier(CefrLevel.A1, isPro = false))
    assertFalse(SubscriptionEngine.isCulturalNoteAllowedForTier(CefrLevel.C1, isPro = false))
    assertTrue(SubscriptionEngine.isCulturalNoteAllowedForTier(CefrLevel.C1, isPro = true))

    // 3. Daily AI quotas (Free: 5/5/1, Pro: unlimited)
    val freeTransOk = SubscriptionEngine.computeQuotaStatus(DailyAiQuotaFeature.TRANSLATOR, usedToday = 4, isPro = false)
    assertTrue(freeTransOk.isAllowed)
    assertEquals(1, freeTransOk.remaining)

    val freeTransBlocked = SubscriptionEngine.computeQuotaStatus(DailyAiQuotaFeature.TRANSLATOR, usedToday = 5, isPro = false)
    assertFalse(freeTransBlocked.isAllowed)
    assertEquals(0, freeTransBlocked.remaining)

    val freeChatBlocked = SubscriptionEngine.computeQuotaStatus(DailyAiQuotaFeature.PIP_CHAT, usedToday = 5, isPro = false)
    assertFalse(freeChatBlocked.isAllowed)

    val freeQuizBlocked = SubscriptionEngine.computeQuotaStatus(DailyAiQuotaFeature.AI_QUIZ, usedToday = 1, isPro = false)
    assertFalse(freeQuizBlocked.isAllowed)

    val proQuiz = SubscriptionEngine.computeQuotaStatus(DailyAiQuotaFeature.AI_QUIZ, usedToday = 99, isPro = true)
    assertTrue(proQuiz.isAllowed)
    assertEquals(Int.MAX_VALUE, proQuiz.remaining)

    // 4. Additive pass renewal & expiring soon status
    val now = 1_700_000_000_000L
    val dayMs = SubscriptionEngine.DAY_MS

    val freshExpiry = SubscriptionEngine.computeAdditiveExpiry(nowMs = now, currentExpiresAtMs = 0L, durationDays = 30)
    assertEquals(now + 30L * dayMs, freshExpiry)

    val expiredRenewal = SubscriptionEngine.computeAdditiveExpiry(nowMs = now, currentExpiresAtMs = now - 5L * dayMs, durationDays = 30)
    assertEquals(now + 30L * dayMs, expiredRenewal)

    val activeExpiry = now + 10L * dayMs
    val stackedRenewal = SubscriptionEngine.computeAdditiveExpiry(nowMs = now, currentExpiresAtMs = activeExpiry, durationDays = 90)
    assertEquals(now + 100L * dayMs, stackedRenewal)
    assertEquals(10, SubscriptionEngine.computeDaysRemaining(now, activeExpiry))

    val expiringEnt = UserEntitlement(
      planId = SubscriptionCatalog.MONTHLY.id,
      status = EntitlementStatus.ACTIVE.code,
      expiresAtEpochMsOverride = now + 5L * dayMs
    )
    assertTrue(expiringEnt.isActive(now))
    assertEquals(SubscriptionTier.PRO, expiringEnt.tier(now))
    assertTrue(expiringEnt.isExpiringSoon(now))
    assertEquals(5, expiringEnt.daysRemaining(now))

    val expiredEnt = expiringEnt.copy(expiresAtEpochMsOverride = now - 1000L)
    assertFalse(expiredEnt.isActive(now))
    assertTrue(expiredEnt.isExpired(now))
    assertEquals(SubscriptionTier.FREE, expiredEnt.tier(now))
    assertFalse(expiredEnt.isExpiringSoon(now))
  }

  @Test
  fun payment_gateway_allowlist_html_escape_and_callback_parsing_are_safe() {
    val callbackPrefix = "https://allo.example.com/api/payments/callback"

    // Trusted HTTPS gateway hosts
    assertTrue(SubscriptionEngine.isTrustedGatewayUrl("https://rc-epay.esewa.com.np/api/epay/main/v2/form", callbackPrefix))
    assertTrue(SubscriptionEngine.isTrustedGatewayUrl("https://epay.esewa.com.np/api/epay/main/v2/form", callbackPrefix))
    assertTrue(SubscriptionEngine.isTrustedGatewayUrl("https://dev.khalti.com/payment/?pidx=123", callbackPrefix))
    assertTrue(SubscriptionEngine.isTrustedGatewayUrl("https://pay.khalti.com/?pidx=abc", callbackPrefix))
    assertTrue(SubscriptionEngine.isTrustedGatewayUrl("$callbackPrefix/esewa?data=abc", callbackPrefix))

    // Reject insecure schemes and untrusted/lookalike hosts
    assertFalse(SubscriptionEngine.isTrustedGatewayUrl("http://rc-epay.esewa.com.np/pay", callbackPrefix))
    assertFalse(SubscriptionEngine.isTrustedGatewayUrl("javascript:alert(1)", callbackPrefix))
    assertFalse(SubscriptionEngine.isTrustedGatewayUrl("file:///etc/passwd", callbackPrefix))
    assertFalse(SubscriptionEngine.isTrustedGatewayUrl("https://evil-esewa.com.np/phish", callbackPrefix))
    assertFalse(SubscriptionEngine.isTrustedGatewayUrl("https://esewa.com.np.evil.test/phish", callbackPrefix))
    assertFalse(SubscriptionEngine.isTrustedGatewayUrl("http://allo.example.com/api/payments/callback", callbackPrefix))
    assertFalse(SubscriptionEngine.isTrustedGatewayUrl("", callbackPrefix))

    // Query extraction
    assertEquals("pidx_123", SubscriptionEngine.extractUrlQueryParam("https://allo.example.com/cb?pidx=pidx_123&status=Completed", "pidx"))
    assertNull(SubscriptionEngine.extractUrlQueryParam("https://allo.example.com/cb?foo=bar", "pidx"))

    // HTML escaping in eSewa auto-submit form
    val html = SubscriptionEngine.buildEsewaPostHtml(
      gatewayUrl = "https://rc-epay.esewa.com.np/api/epay/main/v2/form",
      formFields = mapOf("product_code" to "EPAYTEST", "evil" to "\"><script>alert(1)</script>")
    )
    assertTrue(html.contains("&quot;&gt;&lt;script&gt;alert(1)&lt;/script&gt;"))
    assertFalse(html.contains("<script>alert(1)</script>"))

    // Strict Base64 invalid input handling
    assertNull(SubscriptionEngine.parseEsewaCallbackPayload("!!!not-base64!!!"))
    val encodedIncomplete = Base64.getEncoder().encodeToString("{}".toByteArray())
    assertNull(SubscriptionEngine.parseEsewaCallbackPayload(encodedIncomplete))
  }
}
