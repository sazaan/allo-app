const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_allo_123";
const BOB_UID = "bob_allo_456";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function validProfilePayload(uid, now = new Date(Date.now() - 2000)) {
  return {
    userId: uid,
    displayName: "Camille Laurent",
    targetExam: "TEF",
    targetCefr: "B2",
    dailyXpGoal: 50,
    totalXp: 0,
    weeklyXp: 0,
    goldPlumes: 50,
    currentStreak: 0,
    longestStreak: 0,
    lastActiveDate: "",
    completedLessonIds: [],
    passedUnitRevisionIds: [],
    unlockedCefrLevels: ["A1"],
    ownedAccessoryIds: ["none", "scarf_sage"],
    equippedHatId: "none",
    equippedScarfStyle: "scarf_sage",
    earnedBadgeIds: [],
    readingScore: 0,
    listeningScore: 0,
    writingScore: 0,
    speakingScore: 0,
    createdAt: now,
    updatedAt: now,
  };
}

function validDailyLogPayload(dateKey, now = new Date(Date.now() - 2000)) {
  return {
    dateKey,
    xpEarned: 35,
    studyMinutes: 4,
    lessonsPassed: 1,
    unitRevisionsPassed: 0,
    quizzesCompleted: 0,
    translationsCount: 0,
    pronunciationsCount: 0,
    claimedQuestIds: [],
    createdAt: now,
    updatedAt: now,
  };
}

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated users cannot read or write any user documents or subcollections", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set(validProfilePayload(ALICE_UID))
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("dailyLogs").get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("savedPhrases").get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("examAttempts").get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("pronunciationProgress").get()
  );
});

test("Owner can create LearnerProfile and perform partial Kotlin-mirrored updates", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const userRef = aliceDb.collection("users").doc(ALICE_UID);
  const created = new Date(Date.now() - 10000);

  await assertSucceeds(userRef.set(validProfilePayload(ALICE_UID, created)));

  // Mirror recordLearningProgress update
  await assertSucceeds(
    userRef.update({
      totalXp: 45,
      weeklyXp: 45,
      goldPlumes: 65,
      currentStreak: 1,
      longestStreak: 1,
      lastActiveDate: "2026-12-16",
      completedLessonIds: ["a1_u1_l1"],
      passedUnitRevisionIds: [],
      unlockedCefrLevels: ["A1"],
      earnedBadgeIds: [],
      readingScore: 85,
      listeningScore: 0,
      writingScore: 0,
      speakingScore: 0,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Mirror purchaseOrEquipAccessory update
  await assertSucceeds(
    userRef.update({
      goldPlumes: 25,
      ownedAccessoryIds: ["none", "scarf_sage", "hat_beret"],
      equippedHatId: "hat_beret",
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Mirror updateLearnerPreferences update including C2
  await assertSucceeds(
    userRef.update({
      targetExam: "TCF",
      targetCefr: "C2",
      dailyXpGoal: 80,
      updatedAt: new Date(Date.now() - 250),
    })
  );
});

test("Profile rejects list queries, immutable tampering, extra keys, future timestamps, and invalid enums", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const userRef = aliceDb.collection("users").doc(ALICE_UID);
  const created = new Date(Date.now() - 10000);

  await assertSucceeds(userRef.set(validProfilePayload(ALICE_UID, created)));

  // Top-level users list is forbidden
  await assertFails(aliceDb.collection("users").get());

  // Immutable createdAt cannot change
  await assertFails(
    userRef.update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Immutable userId cannot change
  await assertFails(
    userRef.update({
      userId: BOB_UID,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Future timestamp rejected
  await assertFails(
    userRef.update({
      totalXp: 100,
      updatedAt: new Date(Date.now() + 60000),
    })
  );

  // Invalid targetExam / targetCefr rejected
  await assertFails(
    userRef.update({
      targetExam: "DELF",
      updatedAt: new Date(Date.now() - 500),
    })
  );
  await assertFails(
    userRef.update({
      targetCefr: "D1",
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Extra unpermitted field rejected
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).set({
      ...validProfilePayload(ALICE_UID),
      role: "admin",
    })
  );
});

test("Cross-user isolation: Alice cannot read, update, or delete Bob's profile or subcollections", async () => {
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    const db = ctx.firestore();
    const now = new Date(Date.now() - 10000);
    await db.collection("users").doc(BOB_UID).set(validProfilePayload(BOB_UID, now));
    await db
      .collection("users")
      .doc(BOB_UID)
      .collection("dailyLogs")
      .doc("2026-12-16")
      .set(validDailyLogPayload("2026-12-16", now));
    await db
      .collection("users")
      .doc(BOB_UID)
      .collection("savedPhrases")
      .doc("phrase_1")
      .set({
        sourceText: "Good morning",
        frenchText: "Bonjour",
        ipaText: "/bɔ̃.ʒuʁ/",
        grammarNote: "Standard greeting",
        category: "Live Conversation",
        mastered: false,
        createdAt: now,
        updatedAt: now,
      });
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(aliceDb.collection("users").doc(BOB_UID).get());
  await assertFails(
    aliceDb.collection("users").doc(BOB_UID).update({ totalXp: 9999 })
  );
  await assertFails(aliceDb.collection("users").doc(BOB_UID).delete());
  await assertFails(
    aliceDb.collection("users").doc(BOB_UID).collection("dailyLogs").get()
  );
  await assertFails(
    aliceDb.collection("users").doc(BOB_UID).collection("savedPhrases").get()
  );
  await assertFails(
    aliceDb
      .collection("users")
      .doc(BOB_UID)
      .collection("savedPhrases")
      .doc("phrase_1")
      .delete()
  );
});

test("DailyLogs subcollection: valid create, update, dateKey matching, and Kotlin list query succeed", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const logsCol = aliceDb.collection("users").doc(ALICE_UID).collection("dailyLogs");
  const created = new Date(Date.now() - 8000);

  await assertSucceeds(
    logsCol.doc("2026-12-16").set(validDailyLogPayload("2026-12-16", created))
  );

  // Partial update (XP & claimedQuestIds)
  await assertSucceeds(
    logsCol.doc("2026-12-16").update({
      xpEarned: 75,
      claimedQuestIds: ["quest_lesson"],
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Kotlin observeDailyLogs query (including on empty / populated subcollection)
  await assertSucceeds(logsCol.orderBy("dateKey", "desc").limit(14).get());

  // Reject dateKey != docId or bad date format
  await assertFails(
    logsCol.doc("2026-12-17").set(validDailyLogPayload("2026-12-16", created))
  );
  await assertFails(
    logsCol.doc("bad_date").set(validDailyLogPayload("bad_date", created))
  );
});

test("SavedPhrases subcollection: create without id, update mastered, list query, and delete succeed", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const phrasesCol = aliceDb.collection("users").doc(ALICE_UID).collection("savedPhrases");
  const created = new Date(Date.now() - 5000);

  // Empty list query succeeds
  await assertSucceeds(
    phrasesCol.orderBy("createdAt", "desc").limit(100).get()
  );

  await assertSucceeds(
    phrasesCol.doc("phrase_abc").set({
      sourceText: "Where is the train station?",
      frenchText: "Où se trouve la gare ?",
      ipaText: "/u sə tʁuv la ɡaʁ/",
      grammarNote: "Polite spatial verb 'se trouver'",
      category: "Live Conversation",
      mastered: false,
      createdAt: created,
      updatedAt: created,
    })
  );

  // Reject storing @DocumentId `id` field inside payload
  await assertFails(
    phrasesCol.doc("phrase_bad").set({
      id: "phrase_bad",
      sourceText: "Hi",
      frenchText: "Salut",
      ipaText: "/sa.ly/",
      grammarNote: "Informal",
      category: "Live Conversation",
      mastered: false,
      createdAt: created,
      updatedAt: created,
    })
  );

  // Update mastered flag
  await assertSucceeds(
    phrasesCol.doc("phrase_abc").update({
      mastered: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Populated list query matching AlloFirestoreRepository.observeSavedPhrases
  await assertSucceeds(
    phrasesCol.orderBy("createdAt", "desc").limit(100).get()
  );

  await assertSucceeds(phrasesCol.doc("phrase_abc").delete());
});

test("ExamAttempts subcollection: create & list succeed, updates denied, invalid attemptType rejected", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const attemptsCol = aliceDb.collection("users").doc(ALICE_UID).collection("examAttempts");
  const created = new Date(Date.now() - 4000);

  await assertSucceeds(
    attemptsCol.doc("att_1").set({
      attemptType: "TEF",
      sectionCode: "EE",
      title: "TEF Section A • Fait divers",
      scorePercent: 84,
      passed: true,
      cefrLevel: "B2",
      nclcBand: "NCLC 8",
      feedbackSummary: "Strong passé composé / imparfait control.",
      userResponseSnippet: "Hier matin, un chat courageux...",
      createdAt: created,
    })
  );

  // Updates are immutable (denied)
  await assertFails(
    attemptsCol.doc("att_1").update({ scorePercent: 100 })
  );

  // Invalid attemptType denied
  await assertFails(
    attemptsCol.doc("att_2").set({
      attemptType: "CHEAT",
      sectionCode: "CE",
      title: "Invalid",
      scorePercent: 100,
      passed: true,
      cefrLevel: "C1",
      nclcBand: "NCLC 10",
      feedbackSummary: "",
      userResponseSnippet: "",
      createdAt: created,
    })
  );

  // Matches AlloFirestoreRepository.observeExamAttempts
  await assertSucceeds(
    attemptsCol.orderBy("createdAt", "desc").limit(60).get()
  );
});

test("PronunciationProgress subcollection: create, update, guideId match, and list succeed", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const pronCol = aliceDb
    .collection("users")
    .doc(ALICE_UID)
    .collection("pronunciationProgress");
  const created = new Date(Date.now() - 3000);

  await assertSucceeds(
    pronCol.doc("guide_nasal_vowels").set({
      guideId: "guide_nasal_vowels",
      practiceCount: 1,
      bestScore: 88,
      mastered: true,
      lastFeedback: "Great soft nasal vowel without pronouncing the trailing n.",
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(
    pronCol.doc("guide_nasal_vowels").update({
      practiceCount: 2,
      bestScore: 92,
      mastered: true,
      lastFeedback: "Crisp /ɑ̃/ and /ɔ̃/ distinction.",
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Mismatched guideId rejected
  await assertFails(
    pronCol.doc("guide_french_r").set({
      guideId: "guide_wrong",
      practiceCount: 1,
      bestScore: 70,
      mastered: false,
      lastFeedback: "Test",
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(pronCol.get());
});

test("Entitlement and paymentReceipts are owner-read-only and deny all client writes", async () => {
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    const db = ctx.firestore();
    const now = new Date(Date.now() - 5000);
    const future = new Date(Date.now() + 30 * 24 * 60 * 60 * 1000);
    await db
      .collection("users")
      .doc(ALICE_UID)
      .collection("entitlement")
      .doc("current")
      .set({
        planId: "pro_monthly",
        status: "ACTIVE",
        provider: "ESEWA",
        expiresAt: future,
        lastTransactionId: "ALLO-ESW-TEST01",
        updatedAt: now,
      });
    await db
      .collection("users")
      .doc(ALICE_UID)
      .collection("paymentReceipts")
      .doc("rcpt_1")
      .set({
        planId: "pro_monthly",
        provider: "ESEWA",
        amountNpr: 499,
        status: "VERIFIED",
        externalRef: "0001TEST",
        durationDays: 30,
        createdAt: now,
      });
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const unauthDb = testEnv.unauthenticatedContext().firestore();

  // Owner can read own entitlement and list/read own receipts
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("entitlement").doc("current").get()
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("paymentReceipts").orderBy("createdAt", "desc").limit(30).get()
  );
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("paymentReceipts").doc("rcpt_1").get()
  );

  // List query on entitlement is forbidden
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("entitlement").get()
  );

  // Owner CANNOT self-upgrade or forge receipts
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("entitlement").doc("current").set({
      planId: "pro_annual",
      status: "ACTIVE",
      provider: "ESEWA",
    })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("entitlement").doc("current").update({
      planId: "pro_annual",
    })
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("entitlement").doc("current").delete()
  );
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("paymentReceipts").doc("rcpt_fake").set({
      planId: "pro_annual",
      provider: "KHALTI",
      amountNpr: 3999,
      status: "VERIFIED",
    })
  );

  // Cross-user and unauthenticated reads denied
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("entitlement").doc("current").get()
  );
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("paymentReceipts").get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("entitlement").doc("current").get()
  );
});
