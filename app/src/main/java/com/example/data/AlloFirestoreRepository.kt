package com.example.data

import android.content.Context
import com.example.R
import com.example.firebase.OperationType
import com.example.firebase.handleFirestoreError
import com.example.model.DailyLog
import com.example.model.ExamAttempt
import com.example.model.LearnerProfile
import com.example.model.PronunciationProgress
import com.example.model.SavedPhrase
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class AlloFirestoreRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing cloud progress.")
    }

    fun todayDateKey(): String {
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
    }

    private fun yesterdayDateKey(): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -1)
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
    }

    fun observeProfile(userId: String): Flow<LearnerProfile?> =
        db.collection("users").document(userId)
            .snapshots()
            .map { snapshot ->
                if (!snapshot.exists()) null
                else snapshot.toObject(LearnerProfile::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
            }

    fun observeDailyLogs(userId: String): Flow<List<DailyLog>> =
        db.collection("users").document(userId).collection("dailyLogs")
            .orderBy("dateKey", Query.Direction.DESCENDING)
            .limit(14)
            .snapshots()
            .map { snapshot ->
                snapshot.toObjects(DailyLog::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
            }

    fun observeSavedPhrases(userId: String): Flow<List<SavedPhrase>> =
        db.collection("users").document(userId).collection("savedPhrases")
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .limit(100)
            .snapshots()
            .map { snapshot ->
                snapshot.toObjects(SavedPhrase::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
            }

    fun observeExamAttempts(userId: String): Flow<List<ExamAttempt>> =
        db.collection("users").document(userId).collection("examAttempts")
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .limit(60)
            .snapshots()
            .map { snapshot ->
                snapshot.toObjects(ExamAttempt::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
            }

    fun observePronunciationProgress(userId: String): Flow<List<PronunciationProgress>> =
        db.collection("users").document(userId).collection("pronunciationProgress")
            .snapshots()
            .map { snapshot ->
                snapshot.toObjects(PronunciationProgress::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
            }

    suspend fun ensureProfileInitialized(userId: String, displayName: String?): Result<Unit> {
        val docPath = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Authenticated user changed." }
            val userRef = db.collection("users").document(uid)
            val snap = userRef.get().await()
            if (!snap.exists()) {
                val safeName = displayName?.trim()?.takeIf { it.isNotEmpty() }?.take(80) ?: "French Learner"
                val initialPayload = mapOf(
                    "userId" to uid,
                    "displayName" to safeName,
                    "targetExam" to "TEF",
                    "targetCefr" to "B2",
                    "dailyXpGoal" to 50L,
                    "totalXp" to 0L,
                    "weeklyXp" to 0L,
                    "goldPlumes" to 50L,
                    "currentStreak" to 0L,
                    "longestStreak" to 0L,
                    "lastActiveDate" to "",
                    "completedLessonIds" to emptyList<String>(),
                    "passedUnitRevisionIds" to emptyList<String>(),
                    "unlockedCefrLevels" to listOf("A1"),
                    "ownedAccessoryIds" to listOf("none", "scarf_sage"),
                    "equippedHatId" to "none",
                    "equippedScarfStyle" to "scarf_sage",
                    "earnedBadgeIds" to emptyList<String>(),
                    "readingScore" to 0L,
                    "listeningScore" to 0L,
                    "writingScore" to 0L,
                    "speakingScore" to 0L,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                userRef.set(initialPayload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    suspend fun recordLearningProgress(
        userId: String,
        xpDelta: Int,
        plumesDelta: Int,
        studyMinutesDelta: Int = 2,
        completedLessonId: String? = null,
        passedUnitRevisionId: String? = null,
        unlockedCefrLevel: String? = null,
        earnedBadgeId: String? = null,
        quizIncrement: Int = 0,
        translationIncrement: Int = 0,
        pronunciationIncrement: Int = 0,
        readingScoreUpdate: Int? = null,
        listeningScoreUpdate: Int? = null,
        writingScoreUpdate: Int? = null,
        speakingScoreUpdate: Int? = null
    ): Result<Unit> {
        val today = todayDateKey()
        val yesterday = yesterdayDateKey()
        val userRef = db.collection("users").document(userId)
        val logRef = userRef.collection("dailyLogs").document(today)

        return try {
            val uid = requireUserId()
            check(uid == userId) { "Authenticated user mismatch." }

            db.runTransaction { tx ->
                val profileSnap = tx.get(userRef)
                val logSnap = tx.get(logRef)

                val prevTotalXp = profileSnap.getLong("totalXp") ?: 0L
                val prevWeeklyXp = profileSnap.getLong("weeklyXp") ?: 0L
                val prevPlumes = profileSnap.getLong("goldPlumes") ?: 0L
                val prevStreak = profileSnap.getLong("currentStreak") ?: 0L
                val prevLongest = profileSnap.getLong("longestStreak") ?: 0L
                val lastActive = profileSnap.getString("lastActiveDate") ?: ""

                val newStreak = when (lastActive) {
                    today -> maxOf(prevStreak, 1L)
                    yesterday -> prevStreak + 1L
                    else -> 1L
                }
                val newLongest = maxOf(prevLongest, newStreak)

                @Suppress("UNCHECKED_CAST")
                val lessons = ((profileSnap.get("completedLessonIds") as? List<*>)
                    ?.filterIsInstance<String>() ?: emptyList()).toMutableSet()
                if (!completedLessonId.isNullOrBlank()) lessons.add(completedLessonId)

                @Suppress("UNCHECKED_CAST")
                val unitRevs = ((profileSnap.get("passedUnitRevisionIds") as? List<*>)
                    ?.filterIsInstance<String>() ?: emptyList()).toMutableSet()
                if (!passedUnitRevisionId.isNullOrBlank()) unitRevs.add(passedUnitRevisionId)

                @Suppress("UNCHECKED_CAST")
                val cefrLevels = ((profileSnap.get("unlockedCefrLevels") as? List<*>)
                    ?.filterIsInstance<String>() ?: listOf("A1")).toMutableSet()
                if (!unlockedCefrLevel.isNullOrBlank()) cefrLevels.add(unlockedCefrLevel)

                @Suppress("UNCHECKED_CAST")
                val badges = ((profileSnap.get("earnedBadgeIds") as? List<*>)
                    ?.filterIsInstance<String>() ?: emptyList()).toMutableSet()
                if (!earnedBadgeId.isNullOrBlank()) badges.add(earnedBadgeId)

                val prevRead = (profileSnap.getLong("readingScore") ?: 0L).toInt()
                val prevListen = (profileSnap.getLong("listeningScore") ?: 0L).toInt()
                val prevWrite = (profileSnap.getLong("writingScore") ?: 0L).toInt()
                val prevSpeak = (profileSnap.getLong("speakingScore") ?: 0L).toInt()

                val profileUpdates = mutableMapOf<String, Any>(
                    "totalXp" to (prevTotalXp + xpDelta).coerceAtLeast(0L),
                    "weeklyXp" to (prevWeeklyXp + xpDelta).coerceAtLeast(0L),
                    "goldPlumes" to (prevPlumes + plumesDelta).coerceAtLeast(0L),
                    "currentStreak" to newStreak,
                    "longestStreak" to newLongest,
                    "lastActiveDate" to today,
                    "completedLessonIds" to lessons.toList().take(200),
                    "passedUnitRevisionIds" to unitRevs.toList().take(100),
                    "unlockedCefrLevels" to cefrLevels.toList().take(10),
                    "earnedBadgeIds" to badges.toList().take(100),
                    "readingScore" to (readingScoreUpdate?.let { maxOf(prevRead, it) } ?: prevRead).coerceIn(0, 100).toLong(),
                    "listeningScore" to (listeningScoreUpdate?.let { maxOf(prevListen, it) } ?: prevListen).coerceIn(0, 100).toLong(),
                    "writingScore" to (writingScoreUpdate?.let { maxOf(prevWrite, it) } ?: prevWrite).coerceIn(0, 100).toLong(),
                    "speakingScore" to (speakingScoreUpdate?.let { maxOf(prevSpeak, it) } ?: prevSpeak).coerceIn(0, 100).toLong(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                tx.update(userRef, profileUpdates)

                if (!logSnap.exists()) {
                    val newLog = mapOf(
                        "dateKey" to today,
                        "xpEarned" to xpDelta.coerceAtLeast(0).toLong(),
                        "studyMinutes" to studyMinutesDelta.coerceAtLeast(0).toLong(),
                        "lessonsPassed" to if (completedLessonId != null) 1L else 0L,
                        "unitRevisionsPassed" to if (passedUnitRevisionId != null) 1L else 0L,
                        "quizzesCompleted" to quizIncrement.coerceAtLeast(0).toLong(),
                        "translationsCount" to translationIncrement.coerceAtLeast(0).toLong(),
                        "pronunciationsCount" to pronunciationIncrement.coerceAtLeast(0).toLong(),
                        "claimedQuestIds" to emptyList<String>(),
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                    tx.set(logRef, newLog)
                } else {
                    tx.update(
                        logRef,
                        mapOf(
                            "xpEarned" to ((logSnap.getLong("xpEarned") ?: 0L) + xpDelta).coerceAtLeast(0L),
                            "studyMinutes" to ((logSnap.getLong("studyMinutes") ?: 0L) + studyMinutesDelta).coerceAtLeast(0L),
                            "lessonsPassed" to ((logSnap.getLong("lessonsPassed") ?: 0L) + if (completedLessonId != null) 1L else 0L),
                            "unitRevisionsPassed" to ((logSnap.getLong("unitRevisionsPassed") ?: 0L) + if (passedUnitRevisionId != null) 1L else 0L),
                            "quizzesCompleted" to ((logSnap.getLong("quizzesCompleted") ?: 0L) + quizIncrement),
                            "translationsCount" to ((logSnap.getLong("translationsCount") ?: 0L) + translationIncrement),
                            "pronunciationsCount" to ((logSnap.getLong("pronunciationsCount") ?: 0L) + pronunciationIncrement),
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                }
            }.await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, userRef.path)
            Result.failure(e)
        }
    }

    suspend fun claimDailyQuest(userId: String, questId: String, plumeReward: Int): Result<Unit> {
        val today = todayDateKey()
        val userRef = db.collection("users").document(userId)
        val logRef = userRef.collection("dailyLogs").document(today)
        return try {
            val uid = requireUserId()
            check(uid == userId)
            require(questId.isNotBlank())

            db.runTransaction { tx ->
                val profileSnap = tx.get(userRef)
                val logSnap = tx.get(logRef)
                @Suppress("UNCHECKED_CAST")
                val claimed = ((logSnap.get("claimedQuestIds") as? List<*>)
                    ?.filterIsInstance<String>() ?: emptyList()).toMutableSet()
                if (questId in claimed) return@runTransaction
                claimed.add(questId)

                val currentPlumes = profileSnap.getLong("goldPlumes") ?: 0L
                tx.update(
                    userRef,
                    mapOf(
                        "goldPlumes" to currentPlumes + plumeReward.toLong(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
                if (logSnap.exists()) {
                    tx.update(
                        logRef,
                        mapOf(
                            "claimedQuestIds" to claimed.toList().take(20),
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                } else {
                    tx.set(
                        logRef,
                        mapOf(
                            "dateKey" to today,
                            "xpEarned" to 0L,
                            "studyMinutes" to 0L,
                            "lessonsPassed" to 0L,
                            "unitRevisionsPassed" to 0L,
                            "quizzesCompleted" to 0L,
                            "translationsCount" to 0L,
                            "pronunciationsCount" to 0L,
                            "claimedQuestIds" to claimed.toList().take(20),
                            "createdAt" to FieldValue.serverTimestamp(),
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                }
            }.await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, logRef.path)
            Result.failure(e)
        }
    }

    suspend fun purchaseOrEquipAccessory(
        userId: String,
        accessoryId: String,
        category: String,
        costPlumes: Int
    ): Result<Unit> {
        val userRef = db.collection("users").document(userId)
        return try {
            val uid = requireUserId()
            check(uid == userId)
            db.runTransaction { tx ->
                val snap = tx.get(userRef)
                val currentPlumes = snap.getLong("goldPlumes") ?: 0L
                @Suppress("UNCHECKED_CAST")
                val owned = ((snap.get("ownedAccessoryIds") as? List<*>)
                    ?.filterIsInstance<String>() ?: listOf("none", "scarf_sage")).toMutableSet()

                val isOwned = accessoryId in owned
                val newPlumes = if (isOwned) {
                    currentPlumes
                } else {
                    if (currentPlumes < costPlumes) {
                        throw IllegalStateException("Not enough Gold Plumes yet!")
                    }
                    owned.add(accessoryId)
                    currentPlumes - costPlumes
                }

                val updates = mutableMapOf<String, Any>(
                    "goldPlumes" to newPlumes,
                    "ownedAccessoryIds" to owned.toList().take(50),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                if (category == "hat") {
                    updates["equippedHatId"] = accessoryId
                } else {
                    updates["equippedScarfStyle"] = accessoryId
                }
                tx.update(userRef, updates)
            }.await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, userRef.path)
            Result.failure(e)
        }
    }

    suspend fun updateLearnerPreferences(
        userId: String,
        targetExam: String,
        targetCefr: String,
        dailyXpGoal: Long
    ): Result<Unit> {
        val userRef = db.collection("users").document(userId)
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val safeExam = if (targetExam == "TCF") "TCF" else "TEF"
            val safeCefr = if (targetCefr in listOf("A1", "A2", "B1", "B2", "C1", "C2")) targetCefr else "B2"
            val safeGoal = dailyXpGoal.coerceIn(10L, 500L)
            userRef.update(
                mapOf(
                    "targetExam" to safeExam,
                    "targetCefr" to safeCefr,
                    "dailyXpGoal" to safeGoal,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, userRef.path)
            Result.failure(e)
        }
    }

    suspend fun completeOnboardingPlacement(
        userId: String,
        targetExam: String,
        targetCefr: String,
        dailyXpGoal: Long,
        unlockedLevels: List<String>
    ): Result<Unit> {
        val userRef = db.collection("users").document(userId)
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val safeExam = if (targetExam == "TCF") "TCF" else "TEF"
            val safeCefr = if (targetCefr in listOf("A1", "A2", "B1", "B2", "C1", "C2")) targetCefr else "B2"
            val safeGoal = dailyXpGoal.coerceIn(10L, 500L)
            val safeUnlocked = unlockedLevels
                .filter { it in listOf("A1", "A2", "B1", "B2", "C1", "C2") }
                .ifEmpty { listOf("A1") }
                .distinct()
                .take(10)
            userRef.update(
                mapOf(
                    "targetExam" to safeExam,
                    "targetCefr" to safeCefr,
                    "dailyXpGoal" to safeGoal,
                    "unlockedCefrLevels" to safeUnlocked,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, userRef.path)
            Result.failure(e)
        }
    }

    suspend fun savePhrase(
        userId: String,
        sourceText: String,
        frenchText: String,
        ipaText: String,
        grammarNote: String,
        category: String = "Live Conversation"
    ): Result<Unit> {
        val colRef = db.collection("users").document(userId).collection("savedPhrases")
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val cleanSource = sourceText.trim().take(500).ifEmpty { "French phrase" }
            val cleanFrench = frenchText.trim().take(500).ifEmpty { return Result.failure(IllegalArgumentException("Empty phrase")) }
            val docRef = colRef.document()
            docRef.set(
                mapOf(
                    "sourceText" to cleanSource,
                    "frenchText" to cleanFrench,
                    "ipaText" to ipaText.trim().take(300),
                    "grammarNote" to grammarNote.trim().take(600),
                    "category" to category.trim().take(60).ifEmpty { "General" },
                    "mastered" to false,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, colRef.path)
            Result.failure(e)
        }
    }

    suspend fun togglePhraseMastered(userId: String, phraseId: String, mastered: Boolean): Result<Unit> {
        val docRef = db.collection("users").document(userId).collection("savedPhrases").document(phraseId)
        return try {
            val uid = requireUserId()
            check(uid == userId)
            require(phraseId.isNotBlank())
            docRef.update(
                mapOf(
                    "mastered" to mastered,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun deletePhrase(userId: String, phraseId: String): Result<Unit> {
        val docRef = db.collection("users").document(userId).collection("savedPhrases").document(phraseId)
        return try {
            val uid = requireUserId()
            check(uid == userId)
            require(phraseId.isNotBlank())
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun saveExamAttempt(
        userId: String,
        attemptType: String,
        sectionCode: String,
        title: String,
        scorePercent: Int,
        passed: Boolean,
        cefrLevel: String,
        nclcBand: String,
        feedbackSummary: String,
        userResponseSnippet: String
    ): Result<Unit> {
        val colRef = db.collection("users").document(userId).collection("examAttempts")
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val validType = if (attemptType in listOf("LESSON_TEST", "UNIT_REVISION", "PLACEMENT", "QUIZ", "TEF", "TCF")) attemptType else "QUIZ"
            val docRef = colRef.document()
            docRef.set(
                mapOf(
                    "attemptType" to validType,
                    "sectionCode" to sectionCode.trim().take(60).ifEmpty { "GENERAL" },
                    "title" to title.trim().take(140).ifEmpty { "Practice" },
                    "scorePercent" to scorePercent.coerceIn(0, 100).toLong(),
                    "passed" to passed,
                    "cefrLevel" to cefrLevel.trim().take(10).ifEmpty { "A1" },
                    "nclcBand" to nclcBand.trim().take(30),
                    "feedbackSummary" to feedbackSummary.trim().take(1500),
                    "userResponseSnippet" to userResponseSnippet.trim().take(1500),
                    "createdAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, colRef.path)
            Result.failure(e)
        }
    }

    suspend fun deleteExamAttempt(userId: String, attemptId: String): Result<Unit> {
        val docRef = db.collection("users").document(userId).collection("examAttempts").document(attemptId)
        return try {
            val uid = requireUserId()
            check(uid == userId)
            require(attemptId.isNotBlank())
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun recordPronunciationPractice(
        userId: String,
        guideId: String,
        scorePercent: Int,
        feedback: String
    ): Result<Unit> {
        val docRef = db.collection("users").document(userId).collection("pronunciationProgress").document(guideId)
        return try {
            val uid = requireUserId()
            check(uid == userId)
            require(guideId.isNotBlank())
            db.runTransaction { tx ->
                val snap = tx.get(docRef)
                val safeScore = scorePercent.coerceIn(0, 100).toLong()
                val cleanFeedback = feedback.trim().take(800)
                if (!snap.exists()) {
                    tx.set(
                        docRef,
                        mapOf(
                            "guideId" to guideId.take(80),
                            "practiceCount" to 1L,
                            "bestScore" to safeScore,
                            "mastered" to (safeScore >= 80L),
                            "lastFeedback" to cleanFeedback,
                            "createdAt" to FieldValue.serverTimestamp(),
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                } else {
                    val prevCount = snap.getLong("practiceCount") ?: 0L
                    val prevBest = snap.getLong("bestScore") ?: 0L
                    val best = maxOf(prevBest, safeScore)
                    tx.update(
                        docRef,
                        mapOf(
                            "practiceCount" to prevCount + 1L,
                            "bestScore" to best,
                            "mastered" to (best >= 80L),
                            "lastFeedback" to cleanFeedback,
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                }
            }.await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docRef.path)
            Result.failure(e)
        }
    }
}
