package com.example.data

import android.content.Context
import com.example.R
import com.example.model.LessonProgress
import com.example.model.SavedCard
import com.example.model.UserProfile
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import kotlin.math.max

class LearningProgressRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String {
        val uid = auth.currentUser?.uid
        check(!uid.isNullOrBlank()) {
            "User must be signed in with Google before accessing Firestore."
        }
        return uid
    }

    fun observeUserProfile(userId: String): Flow<UserProfile?> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Signed-in user mismatch for profile observation." }
        val path = "users/$uid"
        emitAll(
            db.collection("users").document(uid)
                .snapshots()
                .map { snapshot ->
                    if (snapshot.exists()) {
                        snapshot.toObject(
                            UserProfile::class.java,
                            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                        )
                    } else {
                        null
                    }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exceptionToLog, OperationType.GET, path)
                    }
                    throw error
                }
        )
    }

    fun observeLessonProgress(userId: String): Flow<List<LessonProgress>> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Signed-in user mismatch for lesson progress." }
        val path = "users/$uid/lessonProgress"
        emitAll(
            db.collection("users").document(uid).collection("lessonProgress")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        LessonProgress::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeSavedCards(userId: String): Flow<List<SavedCard>> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Signed-in user mismatch for saved cards." }
        val path = "users/$uid/savedCards"
        emitAll(
            db.collection("users").document(uid).collection("savedCards")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        SavedCard::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.createdAt?.seconds ?: 0L }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun ensureUserProfile(userId: String, displayName: String): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Refusing cross-user profile initialization." }
            val docRef = db.collection("users").document(uid)
            val snapshot = docRef.get().await()
            if (!snapshot.exists()) {
                val safeName = displayName.trim().ifBlank { "Kurdish Learner" }.take(80)
                val payload = mapOf(
                    "userId" to uid,
                    "displayName" to safeName,
                    "totalXp" to 0L,
                    "streakDays" to 1L,
                    "preferredAccent" to "US",
                    "speechRate" to 1.0,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                docRef.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun updateAudioPreferences(
        userId: String,
        preferredAccent: String,
        speechRate: Double
    ): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Refusing cross-user preference update." }
            val validAccent = if (preferredAccent == "UK") "UK" else "US"
            val clampedRate = speechRate.coerceIn(0.5, 1.5)
            db.collection("users").document(uid)
                .update(
                    mapOf(
                        "preferredAccent" to validAccent,
                        "speechRate" to clampedRate,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
                .await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun recordQuizResult(
        userId: String,
        lessonId: String,
        levelId: String,
        scorePercent: Int,
        xpEarned: Int
    ): Result<Unit> {
        val path = "users/$userId/lessonProgress/$lessonId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Refusing cross-user progress write." }
            require(lessonId.isNotBlank() && lessonId.length <= 128) { "Invalid lessonId" }
            val validLevel = if (levelId in listOf("A1", "A2", "B1", "B2", "C1", "C2")) levelId else "A1"
            val clampedScore = scorePercent.coerceIn(0, 100)
            val isMasteredNow = clampedScore >= 70

            val progressRef = db.collection("users").document(uid)
                .collection("lessonProgress").document(lessonId)
            val existing = progressRef.get().await()

            if (!existing.exists()) {
                val createPayload = mapOf(
                    "userId" to uid,
                    "lessonId" to lessonId,
                    "levelId" to validLevel,
                    "bestScore" to clampedScore.toLong(),
                    "attempts" to 1L,
                    "mastered" to isMasteredNow,
                    "completedAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                progressRef.set(createPayload).await()
            } else {
                val prevBest = (existing.getLong("bestScore") ?: 0L).toInt()
                val prevMastered = existing.getBoolean("mastered") ?: false
                val updatePayload = mapOf(
                    "bestScore" to max(prevBest, clampedScore).toLong(),
                    "attempts" to FieldValue.increment(1L),
                    "mastered" to (prevMastered || isMasteredNow),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                progressRef.update(updatePayload).await()
            }

            if (xpEarned > 0) {
                db.collection("users").document(uid)
                    .update(
                        mapOf(
                            "totalXp" to FieldValue.increment(xpEarned.toLong()),
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                    .await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun saveFlashcard(
        userId: String,
        english: String,
        sorani: String,
        ipa: String,
        soraniPhonetic: String,
        levelId: String,
        notes: String
    ): Result<Unit> {
        var path = "users/$userId/savedCards"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Refusing cross-user card write." }
            val cleanEn = english.trim().take(160)
            val cleanKu = sorani.trim().take(200)
            require(cleanEn.isNotEmpty() && cleanKu.isNotEmpty()) {
                "English and Sorani fields are required."
            }
            val validLevel = if (levelId in listOf("A1", "A2", "B1", "B2", "C1", "C2", "CUSTOM")) levelId else "CUSTOM"
            val docRef = db.collection("users").document(uid).collection("savedCards").document()
            path = docRef.path
            val payload = mapOf(
                "userId" to uid,
                "english" to cleanEn,
                "sorani" to cleanKu,
                "ipa" to ipa.trim().take(120),
                "soraniPhonetic" to soraniPhonetic.trim().take(160),
                "levelId" to validLevel,
                "notes" to notes.trim().take(240),
                "reviewCount" to 0L,
                "mastered" to false,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun toggleCardMastered(
        userId: String,
        cardId: String,
        mastered: Boolean
    ): Result<Unit> {
        val path = "users/$userId/savedCards/$cardId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Refusing cross-user card update." }
            require(cardId.isNotBlank()) { "Card ID required" }
            db.collection("users").document(uid)
                .collection("savedCards").document(cardId)
                .update(
                    mapOf(
                        "mastered" to mastered,
                        "reviewCount" to FieldValue.increment(1L),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
                .await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, path)
            Result.failure(e)
        }
    }

    suspend fun deleteSavedCard(userId: String, cardId: String): Result<Unit> {
        val path = "users/$userId/savedCards/$cardId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Refusing cross-user card delete." }
            require(cardId.isNotBlank()) { "Card ID required" }
            db.collection("users").document(uid)
                .collection("savedCards").document(cardId)
                .delete()
                .await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }
}
