package com.example.data

import android.content.Context
import com.example.R
import com.example.core.OperationType
import com.example.core.handleFirestoreError
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

data class ChecklistUpdateResult(
    val journeyPercent: Long,
    val resetTriggeredNow: Boolean,
    val streakResetNow: Boolean
)

class MizanRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String =
        auth.currentUser?.uid
            ?: throw IllegalStateException("Please sign in with Google first.")

    private fun userDoc(uid: String) = db.collection("users").document(uid)

    private fun plansCol(uid: String) = userDoc(uid).collection("daily_plans")

    private fun auditsCol(uid: String) = userDoc(uid).collection("eod_audits")

    private fun messagesCol(uid: String) = userDoc(uid).collection("advisor_messages")

    private fun insightsCol(uid: String) = userDoc(uid).collection("insights")

    private fun <T> Flow<T>.logFirestoreErrors(uid: String, op: OperationType, path: String): Flow<T> =
        catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val toLog = firestoreError ?: (error as? Exception)
            if (toLog != null && auth.currentUser?.uid == uid) {
                handleFirestoreError(toLog, op, path)
            }
            throw error
        }

    fun observeProfile(uid: String): Flow<UserProfile?> = flow {
        val path = "users/$uid"
        emitAll(
            userDoc(uid).snapshots()
                .map { snap ->
                    if (!snap.exists()) null
                    else snap.toObject(UserProfile::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .logFirestoreErrors(uid, OperationType.GET, path)
        )
    }

    fun observePlans(uid: String): Flow<List<DailyPlan>> = flow {
        val path = "users/$uid/daily_plans"
        emitAll(
            plansCol(uid)
                .orderBy("dateKey", Query.Direction.DESCENDING)
                .limit(35)
                .snapshots()
                .map { snapshot ->
                    snapshot.documents.mapNotNull { doc ->
                        try {
                            doc.toObject(DailyPlan::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        } catch (_: Exception) {
                            val data = doc.data ?: return@mapNotNull null
                            val rawTasks = (data["tasks"] as? List<*>)
                                ?.mapNotNull { it as? Map<*, *> }
                                ?.map(MicroTask::fromMap)
                                .orEmpty()
                            val rawPrayers = (data["prayers"] as? List<*>)
                                ?.mapNotNull { it as? Map<*, *> }
                                ?.map(PrayerCheckItem::fromMap)
                                .orEmpty()
                            val rawMustDos = (data["mustDos"] as? List<*>)
                                ?.mapNotNull { it as? Map<*, *> }
                                ?.map(ChecklistItem::fromMap)
                                .orEmpty()
                            val rawMustAvoids = (data["mustAvoids"] as? List<*>)
                                ?.mapNotNull { it as? Map<*, *> }
                                ?.map(ChecklistItem::fromMap)
                                .orEmpty()
                            val rawRamadan = (data["ramadanItems"] as? List<*>)
                                ?.mapNotNull { it as? Map<*, *> }
                                ?.map(ChecklistItem::fromMap)
                                .orEmpty()
                            val rawFocus = (data["resetFocusItems"] as? List<*>)
                                ?.filterIsInstance<String>()
                                .orEmpty()
                            DailyPlan(
                                id = doc.id,
                                userId = data["userId"] as? String ?: uid,
                                dateKey = data["dateKey"] as? String ?: doc.id,
                                tasks = rawTasks,
                                completionPercent = (data["completionPercent"] as? Number)?.toLong() ?: 0L,
                                energyLevel = data["energyLevel"] as? String ?: EnergyLevel.STEADY.name,
                                demoSeeded = data["demoSeeded"] as? Boolean ?: false,
                                prayers = rawPrayers,
                                mustDos = rawMustDos,
                                mustAvoids = rawMustAvoids,
                                ramadanItems = rawRamadan,
                                resetModeActive = data["resetModeActive"] as? Boolean ?: false,
                                resetPenaltyApplied = data["resetPenaltyApplied"] as? Boolean ?: false,
                                penaltyPoints = (data["penaltyPoints"] as? Number)?.toLong() ?: 0L,
                                resetPlanSummary = data["resetPlanSummary"] as? String ?: "",
                                resetFocusItems = rawFocus
                            )
                        }
                    }.sortedBy { it.dateKey }
                }
                .logFirestoreErrors(uid, OperationType.LIST, path)
        )
    }

    fun observeAudits(uid: String): Flow<List<EodAudit>> = flow {
        val path = "users/$uid/eod_audits"
        emitAll(
            auditsCol(uid)
                .orderBy("dateKey", Query.Direction.DESCENDING)
                .limit(35)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(EodAudit::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .sortedBy { it.dateKey }
                }
                .logFirestoreErrors(uid, OperationType.LIST, path)
        )
    }

    fun observeMessages(uid: String): Flow<List<AdvisorMessage>> = flow {
        val path = "users/$uid/advisor_messages"
        emitAll(
            messagesCol(uid)
                .orderBy("createdAt", Query.Direction.ASCENDING)
                .limit(60)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(AdvisorMessage::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .logFirestoreErrors(uid, OperationType.LIST, path)
        )
    }

    fun observeInsights(uid: String): Flow<List<PatternInsight>> = flow {
        val path = "users/$uid/insights"
        emitAll(
            insightsCol(uid)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(PatternInsight::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                }
                .logFirestoreErrors(uid, OperationType.LIST, path)
        )
    }

    suspend fun ensureUserInitialized(displayName: String): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        val path = "users/$uid"
        return try {
            val cleanName = displayName.trim().take(80).ifEmpty { "Friend" }
            val created = db.runTransaction { tx ->
                val ref = userDoc(uid)
                val doc = tx.get(ref)
                if (!doc.exists()) {
                    val profilePayload = mapOf(
                        "userId" to uid,
                        "displayName" to cleanName,
                        "onboardingCompleted" to false,
                        "pillars" to PillarScores().toMap(),
                        "journeyPercent" to 26L,
                        "currentStreak" to 5L,
                        "graceTokens" to 2L,
                        "selectedThemeId" to "sage",
                        "unlockedBadges" to listOf("first_spark", "3_day_momentum", "honest_auditor"),
                        "demoDataLoaded" to true,
                        "resetModeActive" to false,
                        "ramadanModeEnabled" to false,
                        "totalPenalties" to 0L,
                        "lastPenaltyDate" to "",
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                    tx.set(ref, profilePayload)
                    true
                } else {
                    false
                }
            }.await()
            if (created) {
                seedDemoHistoryInternal(uid)
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    private suspend fun seedDemoHistoryInternal(uid: String) {
        val existingPlansSnap = plansCol(uid).get().await()
        val existingPlans = existingPlansSnap.documents.associateBy { it.id }
        val existingAuditsSnap = auditsCol(uid).get().await()
        val existingAudits = existingAuditsSnap.documents.associateBy { it.id }

        val batch = db.batch()
        var writeCount = 0
        DemoDataGenerator.buildSeededPlans(14).forEach { plan ->
            val existing = existingPlans[plan.dateKey]
            val docRef = plansCol(uid).document(plan.dateKey)
            if (existing == null) {
                batch.set(
                    docRef,
                    mapOf(
                        "userId" to uid,
                        "dateKey" to plan.dateKey,
                        "tasks" to plan.tasks.map { it.toMap() },
                        "completionPercent" to plan.completionPercent,
                        "energyLevel" to plan.energyLevel,
                        "demoSeeded" to true,
                        "prayers" to plan.prayers.map { it.toMap() },
                        "mustDos" to plan.mustDos.map { it.toMap() },
                        "mustAvoids" to plan.mustAvoids.map { it.toMap() },
                        "resetModeActive" to plan.resetModeActive,
                        "resetPenaltyApplied" to plan.resetPenaltyApplied,
                        "penaltyPoints" to plan.penaltyPoints.coerceIn(0L, 100L),
                        "resetPlanSummary" to "",
                        "resetFocusItems" to emptyList<String>(),
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
                writeCount++
            } else if (existing.getBoolean("demoSeeded") == true) {
                batch.update(
                    docRef,
                    mapOf(
                        "tasks" to plan.tasks.map { it.toMap() },
                        "completionPercent" to plan.completionPercent,
                        "energyLevel" to plan.energyLevel,
                        "demoSeeded" to true,
                        "prayers" to plan.prayers.map { it.toMap() },
                        "mustDos" to plan.mustDos.map { it.toMap() },
                        "mustAvoids" to plan.mustAvoids.map { it.toMap() },
                        "resetModeActive" to plan.resetModeActive,
                        "resetPenaltyApplied" to plan.resetPenaltyApplied,
                        "penaltyPoints" to plan.penaltyPoints.coerceIn(0L, 100L),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
                writeCount++
            }
        }
        DemoDataGenerator.buildSeededAudits(14).forEach { audit ->
            val existing = existingAudits[audit.dateKey]
            val docRef = auditsCol(uid).document(audit.dateKey)
            if (existing == null) {
                batch.set(
                    docRef,
                    mapOf(
                        "userId" to uid,
                        "dateKey" to audit.dateKey,
                        "mood" to audit.mood,
                        "reflection" to audit.reflection.take(500),
                        "completedCount" to audit.completedCount,
                        "missedCount" to audit.missedCount,
                        "completionPercent" to audit.completionPercent,
                        "whatNailed" to audit.whatNailed.take(600),
                        "whatSlipped" to audit.whatSlipped.take(600),
                        "tomorrowTweak" to audit.tomorrowTweak.take(600),
                        "demoSeeded" to true,
                        "prayersDoneCount" to audit.prayersDoneCount.coerceIn(0L, 10L),
                        "prayersTotal" to audit.prayersTotal.coerceIn(0L, 10L),
                        "mustDosDoneCount" to audit.mustDosDoneCount.coerceIn(0L, 20L),
                        "mustDosTotal" to audit.mustDosTotal.coerceIn(0L, 20L),
                        "mustAvoidBrokenCount" to audit.mustAvoidBrokenCount.coerceIn(0L, 25L),
                        "penaltyApplied" to audit.penaltyApplied,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
                writeCount++
            } else if (existing.getBoolean("demoSeeded") == true) {
                batch.update(
                    docRef,
                    mapOf(
                        "mood" to audit.mood,
                        "reflection" to audit.reflection.take(500),
                        "completedCount" to audit.completedCount,
                        "missedCount" to audit.missedCount,
                        "completionPercent" to audit.completionPercent,
                        "whatNailed" to audit.whatNailed.take(600),
                        "whatSlipped" to audit.whatSlipped.take(600),
                        "tomorrowTweak" to audit.tomorrowTweak.take(600),
                        "demoSeeded" to true,
                        "prayersDoneCount" to audit.prayersDoneCount.coerceIn(0L, 10L),
                        "prayersTotal" to audit.prayersTotal.coerceIn(0L, 10L),
                        "mustDosDoneCount" to audit.mustDosDoneCount.coerceIn(0L, 20L),
                        "mustDosTotal" to audit.mustDosTotal.coerceIn(0L, 20L),
                        "mustAvoidBrokenCount" to audit.mustAvoidBrokenCount.coerceIn(0L, 25L),
                        "penaltyApplied" to audit.penaltyApplied,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
                writeCount++
            }
        }
        if (writeCount > 0) {
            batch.commit().await()
        }
    }

    suspend fun toggleDemoHistory(loadDemo: Boolean): Result<Unit> {
        val uid = auth.currentUser?.uid ?: return Result.failure(IllegalStateException("Not signed in"))
        return try {
            val today = DateKeys.todayKey()
            if (loadDemo) {
                seedDemoHistoryInternal(uid)
                userDoc(uid).update(
                    mapOf(
                        "demoDataLoaded" to true,
                        "currentStreak" to 5L,
                        "journeyPercent" to 26L,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                val plansSnap = plansCol(uid).whereEqualTo("demoSeeded", true).get().await()
                val auditsSnap = auditsCol(uid).whereEqualTo("demoSeeded", true).get().await()
                val batch = db.batch()
                plansSnap.documents.filter { it.id != today }.forEach { batch.delete(it.reference) }
                auditsSnap.documents.filter { it.id != today }.forEach { batch.delete(it.reference) }
                batch.commit().await()
                userDoc(uid).update(
                    mapOf(
                        "demoDataLoaded" to false,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, "users/$uid")
            Result.failure(e)
        }
    }

    suspend fun completeOnboarding(
        pillars: PillarScores,
        tasks: List<MicroTask>
    ): Result<Unit> {
        val uid = requireUserId()
        val today = DateKeys.todayKey()
        val profileRef = userDoc(uid)
        val planRef = plansCol(uid).document(today)
        val safeTasks = tasks.take(5)
        val completionPct = if (safeTasks.isEmpty()) 0L else ((safeTasks.count { it.done } * 100L) / safeTasks.size)
        val fallbackName = auth.currentUser?.displayName?.trim()?.take(80)?.ifEmpty { "Friend" } ?: "Friend"
        return try {
            db.runTransaction { tx ->
                // Firestore transactions require all reads before any writes.
                val profileSnap = tx.get(profileRef)
                val planSnap = tx.get(planRef)

                if (profileSnap.exists()) {
                    tx.update(
                        profileRef,
                        mapOf(
                            "onboardingCompleted" to true,
                            "pillars" to pillars.toMap(),
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                } else {
                    tx.set(
                        profileRef,
                        mapOf(
                            "userId" to uid,
                            "displayName" to fallbackName,
                            "onboardingCompleted" to true,
                            "pillars" to pillars.toMap(),
                            "journeyPercent" to 26L,
                            "currentStreak" to 5L,
                            "graceTokens" to 2L,
                            "selectedThemeId" to "sage",
                            "unlockedBadges" to listOf("first_spark", "3_day_momentum", "honest_auditor"),
                            "demoDataLoaded" to false,
                            "resetModeActive" to false,
                            "totalPenalties" to 0L,
                            "lastPenaltyDate" to "",
                            "createdAt" to FieldValue.serverTimestamp(),
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                }

                val defaultPrayers = DailyChecklistCatalog.defaultPrayers().map { it.toMap() }
                val defaultMustDos = DailyChecklistCatalog.defaultMustDos().map { it.toMap() }
                val defaultMustAvoids = DailyChecklistCatalog.defaultMustAvoids().map { it.toMap() }

                if (planSnap.exists()) {
                    val updates = mutableMapOf<String, Any>(
                        "tasks" to safeTasks.map { it.toMap() },
                        "completionPercent" to completionPct.coerceIn(0L, 100L),
                        "energyLevel" to EnergyLevel.STEADY.name,
                        "demoSeeded" to false,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                    if ((planSnap.get("prayers") as? List<*>).isNullOrEmpty()) {
                        updates["prayers"] = defaultPrayers
                    }
                    if ((planSnap.get("mustDos") as? List<*>).isNullOrEmpty()) {
                        updates["mustDos"] = defaultMustDos
                    }
                    if ((planSnap.get("mustAvoids") as? List<*>).isNullOrEmpty()) {
                        updates["mustAvoids"] = defaultMustAvoids
                    }
                    tx.update(planRef, updates)
                } else {
                    tx.set(
                        planRef,
                        mapOf(
                            "userId" to uid,
                            "dateKey" to today,
                            "tasks" to safeTasks.map { it.toMap() },
                            "completionPercent" to completionPct.coerceIn(0L, 100L),
                            "energyLevel" to EnergyLevel.STEADY.name,
                            "demoSeeded" to false,
                            "prayers" to defaultPrayers,
                            "mustDos" to defaultMustDos,
                            "mustAvoids" to defaultMustAvoids,
                            "resetModeActive" to false,
                            "resetPenaltyApplied" to false,
                            "penaltyPoints" to 0L,
                            "resetPlanSummary" to "",
                            "resetFocusItems" to emptyList<String>(),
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
            handleFirestoreError(e, OperationType.WRITE, "users/$uid (daily_plans/$today)")
            Result.failure(e)
        }
    }

    suspend fun saveDailyPlan(
        dateKey: String,
        tasks: List<MicroTask>,
        energy: EnergyLevel,
        demoSeeded: Boolean = false
    ): Result<Unit> {
        val uid = requireUserId()
        val docRef = plansCol(uid).document(dateKey)
        val safeTasks = tasks.take(10)
        val completionPct = if (safeTasks.isEmpty()) 0L else ((safeTasks.count { it.done } * 100L) / safeTasks.size)
        return try {
            db.runTransaction { tx ->
                val existing = tx.get(docRef)
                if (existing.exists()) {
                    tx.update(
                        docRef,
                        mapOf(
                            "tasks" to safeTasks.map { it.toMap() },
                            "completionPercent" to completionPct.coerceIn(0L, 100L),
                            "energyLevel" to energy.name,
                            "demoSeeded" to demoSeeded,
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                } else {
                    tx.set(
                        docRef,
                        mapOf(
                            "userId" to uid,
                            "dateKey" to dateKey,
                            "tasks" to safeTasks.map { it.toMap() },
                            "completionPercent" to completionPct.coerceIn(0L, 100L),
                            "energyLevel" to energy.name,
                            "demoSeeded" to demoSeeded,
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
            handleFirestoreError(e, OperationType.WRITE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun ensureDailyPlanIfMissing(
        dateKey: String,
        tasks: List<MicroTask>,
        energy: EnergyLevel
    ): Result<Unit> {
        val uid = requireUserId()
        val docRef = plansCol(uid).document(dateKey)
        val safeTasks = tasks.take(10)
        val completionPct = if (safeTasks.isEmpty()) 0L else ((safeTasks.count { it.done } * 100L) / safeTasks.size)
        return try {
            db.runTransaction { tx ->
                val existing = tx.get(docRef)
                if (!existing.exists()) {
                    tx.set(
                        docRef,
                        mapOf(
                            "userId" to uid,
                            "dateKey" to dateKey,
                            "tasks" to safeTasks.map { it.toMap() },
                            "completionPercent" to 0L,
                            "energyLevel" to energy.name,
                            "demoSeeded" to false,
                            "prayers" to DailyChecklistCatalog.defaultPrayers().map { it.toMap() },
                            "mustDos" to DailyChecklistCatalog.defaultMustDos().map { it.toMap() },
                            "mustAvoids" to DailyChecklistCatalog.defaultMustAvoids().map { it.toMap() },
                            "resetModeActive" to false,
                            "resetPenaltyApplied" to false,
                            "penaltyPoints" to 0L,
                            "resetPlanSummary" to "",
                            "resetFocusItems" to emptyList<String>(),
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
            handleFirestoreError(e, OperationType.WRITE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun saveChecklistUpdate(
        dateKey: String,
        prayers: List<PrayerCheckItem>,
        mustDos: List<ChecklistItem>,
        mustAvoids: List<ChecklistItem>,
        journeyDelta: Long,
        newBadges: List<String> = emptyList()
    ): Result<ChecklistUpdateResult> {
        val uid = requireUserId()
        val planRef = plansCol(uid).document(dateKey)
        val profileRef = userDoc(uid)
        val safePrayers = prayers.take(10)
        val safeMustDos = mustDos.take(15)
        val safeMustAvoids = mustAvoids.take(20)
        val score = DailyChecklistCatalog.calculateScore(safePrayers, safeMustDos, safeMustAvoids)
        return try {
            val result = db.runTransaction { tx ->
                // All reads before any writes.
                val planSnap = tx.get(planRef)
                val profileSnap = tx.get(profileRef)

                val existingResetApplied = planSnap.getBoolean("resetPenaltyApplied") ?: false
                val existingResetModeOnPlan = planSnap.getBoolean("resetModeActive") ?: false
                val resetTriggeredNow = score.needsReset && !existingResetApplied
                val nextResetApplied = existingResetApplied || resetTriggeredNow
                val nextPlanResetMode = score.needsReset || existingResetModeOnPlan

                val currentPct = profileSnap.getLong("journeyPercent") ?: 0L
                val extraPenalty = if (resetTriggeredNow) DailyChecklistCatalog.RESET_TRIGGER_EXTRA_PENALTY_PCT else 0L
                val nextPct = (currentPct + journeyDelta - extraPenalty).coerceIn(0L, 100L)

                val currentStreak = profileSnap.getLong("currentStreak") ?: 0L
                val nextStreak = if (resetTriggeredNow) 0L else currentStreak
                val totalPenalties = profileSnap.getLong("totalPenalties") ?: 0L
                val nextPenalties = if (resetTriggeredNow) (totalPenalties + 1L).coerceAtMost(10000L) else totalPenalties

                val currentBadges = (profileSnap.get("unlockedBadges") as? List<*>)
                    ?.filterIsInstance<String>()
                    .orEmpty()
                    .toMutableSet()
                currentBadges.addAll(newBadges)
                if (nextPct >= 10L) currentBadges.add("first_spark")
                if (nextPct >= 50L) currentBadges.add("mizan_balanced")
                if (score.prayersTotal > 0 && score.prayersDone == score.prayersTotal) {
                    currentBadges.add("all_five_prayers")
                }

                if (planSnap.exists()) {
                    tx.update(
                        planRef,
                        mapOf(
                            "prayers" to safePrayers.map { it.toMap() },
                            "mustDos" to safeMustDos.map { it.toMap() },
                            "mustAvoids" to safeMustAvoids.map { it.toMap() },
                            "completionPercent" to score.completionPercent.coerceIn(0L, 100L),
                            "penaltyPoints" to score.penaltyPoints.coerceIn(0L, 100L),
                            "resetModeActive" to nextPlanResetMode,
                            "resetPenaltyApplied" to nextResetApplied,
                            "demoSeeded" to false,
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                } else {
                    tx.set(
                        planRef,
                        mapOf(
                            "userId" to uid,
                            "dateKey" to dateKey,
                            "tasks" to DemoDataGenerator.starterTasksForToday().map { it.toMap() },
                            "prayers" to safePrayers.map { it.toMap() },
                            "mustDos" to safeMustDos.map { it.toMap() },
                            "mustAvoids" to safeMustAvoids.map { it.toMap() },
                            "completionPercent" to score.completionPercent.coerceIn(0L, 100L),
                            "energyLevel" to EnergyLevel.STEADY.name,
                            "penaltyPoints" to score.penaltyPoints.coerceIn(0L, 100L),
                            "resetModeActive" to nextPlanResetMode,
                            "resetPenaltyApplied" to nextResetApplied,
                            "resetPlanSummary" to "",
                            "resetFocusItems" to emptyList<String>(),
                            "demoSeeded" to false,
                            "createdAt" to FieldValue.serverTimestamp(),
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                }

                if (profileSnap.exists()) {
                    val profileUpdates = mutableMapOf<String, Any>(
                        "journeyPercent" to nextPct,
                        "currentStreak" to nextStreak,
                        "unlockedBadges" to currentBadges.toList().take(30),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                    if (resetTriggeredNow) {
                        profileUpdates["resetModeActive"] = true
                        profileUpdates["totalPenalties"] = nextPenalties
                        profileUpdates["lastPenaltyDate"] = dateKey
                    }
                    tx.update(profileRef, profileUpdates)
                }

                ChecklistUpdateResult(
                    journeyPercent = nextPct,
                    resetTriggeredNow = resetTriggeredNow,
                    streakResetNow = resetTriggeredNow && currentStreak > 0L
                )
            }.await()
            Result.success(result)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, "users/$uid (daily_plans/$dateKey)")
            Result.failure(e)
        }
    }

    suspend fun saveResetPlan(
        dateKey: String,
        summary: String,
        focusSteps: List<String>,
        replacementTasks: List<MicroTask>
    ): Result<Unit> {
        val uid = requireUserId()
        val planRef = plansCol(uid).document(dateKey)
        val profileRef = userDoc(uid)
        val safeSummary = summary.take(1200)
        val safeSteps = focusSteps.map { it.take(240) }.take(10)
        val safeTasks = replacementTasks.take(10)
        return try {
            db.runTransaction { tx ->
                val planSnap = tx.get(planRef)
                val profileSnap = tx.get(profileRef)
                if (planSnap.exists()) {
                    tx.update(
                        planRef,
                        mapOf(
                            "resetPlanSummary" to safeSummary,
                            "resetFocusItems" to safeSteps,
                            "tasks" to safeTasks.map { it.toMap() },
                            "resetModeActive" to true,
                            "demoSeeded" to false,
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                }
                if (profileSnap.exists()) {
                    tx.update(
                        profileRef,
                        mapOf(
                            "resetModeActive" to true,
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                }
            }.await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, planRef.path)
            Result.failure(e)
        }
    }

    suspend fun clearResetMode(dateKey: String): Result<Unit> {
        val uid = requireUserId()
        val planRef = plansCol(uid).document(dateKey)
        val profileRef = userDoc(uid)
        return try {
            db.runTransaction { tx ->
                val planSnap = tx.get(planRef)
                val profileSnap = tx.get(profileRef)
                if (planSnap.exists()) {
                    tx.update(
                        planRef,
                        mapOf(
                            "resetModeActive" to false,
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                }
                if (profileSnap.exists()) {
                    tx.update(
                        profileRef,
                        mapOf(
                            "resetModeActive" to false,
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                }
            }.await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, planRef.path)
            Result.failure(e)
        }
    }

    suspend fun advanceJourney(
        deltaPercent: Long,
        newBadges: List<String> = emptyList(),
        incrementStreak: Boolean = false
    ): Result<Unit> {
        val uid = requireUserId()
        val profileRef = userDoc(uid)
        return try {
            db.runTransaction { tx ->
                val snap = tx.get(profileRef)
                if (!snap.exists()) return@runTransaction
                val currentPct = snap.getLong("journeyPercent") ?: 0L
                val nextPct = (currentPct + deltaPercent).coerceIn(0L, 100L)
                val currentBadges = (snap.get("unlockedBadges") as? List<*>)
                    ?.filterIsInstance<String>()
                    .orEmpty()
                    .toMutableSet()
                currentBadges.addAll(newBadges)
                if (nextPct >= 10L) currentBadges.add("first_spark")
                if (nextPct >= 50L) currentBadges.add("mizan_balanced")
                val currentStreak = snap.getLong("currentStreak") ?: 0L
                val nextStreak = if (incrementStreak) (currentStreak + 1L).coerceAtMost(10000L) else currentStreak
                tx.update(
                    profileRef,
                    mapOf(
                        "journeyPercent" to nextPct,
                        "unlockedBadges" to currentBadges.toList().take(30),
                        "currentStreak" to nextStreak,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
            }.await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, "users/$uid")
            Result.failure(e)
        }
    }

    suspend fun selectTheme(themeId: String): Result<Unit> {
        val uid = requireUserId()
        val safeTheme = if (themeId in setOf("sage", "sand", "slate", "amber")) themeId else "sage"
        return try {
            userDoc(uid).update(
                mapOf(
                    "selectedThemeId" to safeTheme,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, "users/$uid")
            Result.failure(e)
        }
    }

    suspend fun setRamadanMode(enabled: Boolean): Result<Unit> {
        val uid = requireUserId()
        val today = DateKeys.todayKey()
        val profileRef = userDoc(uid)
        val planRef = plansCol(uid).document(today)
        return try {
            db.runTransaction { tx ->
                val planSnap = tx.get(planRef)
                tx.update(
                    profileRef,
                    mapOf(
                        "ramadanModeEnabled" to enabled,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
                if (enabled && planSnap.exists()) {
                    val existing = planSnap.get("ramadanItems") as? List<*>
                    if (existing.isNullOrEmpty()) {
                        tx.update(
                            planRef,
                            mapOf(
                                "ramadanItems" to DailyChecklistCatalog.defaultRamadanItems().map { it.toMap() },
                                "updatedAt" to FieldValue.serverTimestamp()
                            )
                        )
                    }
                }
            }.await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, "users/$uid")
            Result.failure(e)
        }
    }

    suspend fun saveRamadanChecklistUpdate(
        dateKey: String,
        items: List<ChecklistItem>,
        journeyDelta: Long
    ): Result<Unit> {
        val uid = requireUserId()
        val planRef = plansCol(uid).document(dateKey)
        val profileRef = userDoc(uid)
        val safeItems = items.take(15)
        return try {
            db.runTransaction { tx ->
                val planSnap = tx.get(planRef)
                val profileSnap = tx.get(profileRef)
                if (planSnap.exists()) {
                    tx.update(
                        planRef,
                        mapOf(
                            "ramadanItems" to safeItems.map { it.toMap() },
                            "demoSeeded" to false,
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                } else {
                    val prayers = DailyChecklistCatalog.defaultPrayers()
                    val mustDos = DailyChecklistCatalog.defaultMustDos()
                    val mustAvoids = DailyChecklistCatalog.defaultMustAvoids()
                    val score = DailyChecklistCatalog.calculateScore(prayers, mustDos, mustAvoids)
                    tx.set(
                        planRef,
                        mapOf(
                            "userId" to uid,
                            "dateKey" to dateKey,
                            "tasks" to DemoDataGenerator.starterTasksForToday().map { it.toMap() },
                            "prayers" to prayers.map { it.toMap() },
                            "mustDos" to mustDos.map { it.toMap() },
                            "mustAvoids" to mustAvoids.map { it.toMap() },
                            "ramadanItems" to safeItems.map { it.toMap() },
                            "completionPercent" to score.completionPercent.coerceIn(0L, 100L),
                            "energyLevel" to EnergyLevel.STEADY.name,
                            "demoSeeded" to false,
                            "resetModeActive" to false,
                            "resetPenaltyApplied" to false,
                            "penaltyPoints" to 0L,
                            "resetPlanSummary" to "",
                            "resetFocusItems" to emptyList<String>(),
                            "createdAt" to FieldValue.serverTimestamp(),
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                }
                if (profileSnap.exists()) {
                    val currentPct = profileSnap.getLong("journeyPercent") ?: 0L
                    val nextPct = (currentPct + journeyDelta).coerceIn(0L, 100L)
                    val badges = (profileSnap.get("unlockedBadges") as? List<*>)
                        ?.filterIsInstance<String>()
                        .orEmpty()
                        .toMutableSet()
                    if (journeyDelta > 0L) badges.add("first_spark")
                    if (nextPct >= 50L) badges.add("mizan_balanced")
                    tx.update(
                        profileRef,
                        mapOf(
                            "journeyPercent" to nextPct,
                            "unlockedBadges" to badges.toList().take(30),
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                }
            }.await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, "users/$uid (daily_plans/$dateKey)")
            Result.failure(e)
        }
    }

    suspend fun saveEodAudit(audit: EodAudit): Result<Unit> {
        val uid = requireUserId()
        val docRef = auditsCol(uid).document(audit.dateKey)
        return try {
            db.runTransaction { tx ->
                val existing = tx.get(docRef)
                if (existing.exists()) {
                    tx.update(
                        docRef,
                        mapOf(
                            "mood" to EnergyLevel.fromRaw(audit.mood).name,
                            "reflection" to audit.reflection.take(500),
                            "completedCount" to audit.completedCount.coerceIn(0L, 50L),
                            "missedCount" to audit.missedCount.coerceIn(0L, 50L),
                            "completionPercent" to audit.completionPercent.coerceIn(0L, 100L),
                            "whatNailed" to audit.whatNailed.take(600),
                            "whatSlipped" to audit.whatSlipped.take(600),
                            "tomorrowTweak" to audit.tomorrowTweak.take(600),
                            "demoSeeded" to false,
                            "prayersDoneCount" to audit.prayersDoneCount.coerceIn(0L, 10L),
                            "prayersTotal" to audit.prayersTotal.coerceIn(0L, 10L),
                            "mustDosDoneCount" to audit.mustDosDoneCount.coerceIn(0L, 20L),
                            "mustDosTotal" to audit.mustDosTotal.coerceIn(0L, 20L),
                            "mustAvoidBrokenCount" to audit.mustAvoidBrokenCount.coerceIn(0L, 25L),
                            "penaltyApplied" to audit.penaltyApplied,
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                } else {
                    tx.set(
                        docRef,
                        mapOf(
                            "userId" to uid,
                            "dateKey" to audit.dateKey,
                            "mood" to EnergyLevel.fromRaw(audit.mood).name,
                            "reflection" to audit.reflection.take(500),
                            "completedCount" to audit.completedCount.coerceIn(0L, 50L),
                            "missedCount" to audit.missedCount.coerceIn(0L, 50L),
                            "completionPercent" to audit.completionPercent.coerceIn(0L, 100L),
                            "whatNailed" to audit.whatNailed.take(600),
                            "whatSlipped" to audit.whatSlipped.take(600),
                            "tomorrowTweak" to audit.tomorrowTweak.take(600),
                            "demoSeeded" to false,
                            "prayersDoneCount" to audit.prayersDoneCount.coerceIn(0L, 10L),
                            "prayersTotal" to audit.prayersTotal.coerceIn(0L, 10L),
                            "mustDosDoneCount" to audit.mustDosDoneCount.coerceIn(0L, 20L),
                            "mustDosTotal" to audit.mustDosTotal.coerceIn(0L, 20L),
                            "mustAvoidBrokenCount" to audit.mustAvoidBrokenCount.coerceIn(0L, 25L),
                            "penaltyApplied" to audit.penaltyApplied,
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
            handleFirestoreError(e, OperationType.WRITE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun saveAdvisorMessage(role: String, text: String, verseRef: String): Result<Unit> {
        val uid = requireUserId()
        val safeRole = if (role == "model") "model" else "user"
        val docRef = messagesCol(uid).document()
        return try {
            docRef.set(
                mapOf(
                    "userId" to uid,
                    "role" to safeRole,
                    "text" to text.trim().take(4000).ifEmpty { "..." },
                    "verseRef" to verseRef.take(120),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun clearAdvisorHistory(): Result<Unit> {
        val uid = requireUserId()
        return try {
            val snap = messagesCol(uid).get().await()
            val batch = db.batch()
            snap.documents.forEach { batch.delete(it.reference) }
            batch.commit().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, "users/$uid/advisor_messages")
            Result.failure(e)
        }
    }

    suspend fun saveInsight(period: String, insight: GeneratedInsight): Result<Unit> {
        val uid = requireUserId()
        val safePeriod = if (period.equals("MONTHLY", ignoreCase = true)) "MONTHLY" else "WEEKLY"
        val docRef = insightsCol(uid).document(safePeriod)
        return try {
            db.runTransaction { tx ->
                val existing = tx.get(docRef)
                if (existing.exists()) {
                    tx.update(
                        docRef,
                        mapOf(
                            "strengths" to insight.strengths.take(600),
                            "dropOffPattern" to insight.dropOffPattern.take(600),
                            "nextFocus" to insight.nextFocus.take(600),
                            "summary" to insight.summary.take(1000),
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                } else {
                    tx.set(
                        docRef,
                        mapOf(
                            "userId" to uid,
                            "period" to safePeriod,
                            "strengths" to insight.strengths.take(600),
                            "dropOffPattern" to insight.dropOffPattern.take(600),
                            "nextFocus" to insight.nextFocus.take(600),
                            "summary" to insight.summary.take(1000),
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
            handleFirestoreError(e, OperationType.WRITE, docRef.path)
            Result.failure(e)
        }
    }

    suspend fun fetchNotificationContext(dateKey: String): Triple<UserProfile?, DailyPlan?, EodAudit?>? {
        val uid = auth.currentUser?.uid ?: return null
        return try {
            val profileSnap = userDoc(uid).get().await()
            val planSnap = plansCol(uid).document(dateKey).get().await()
            val auditSnap = auditsCol(uid).document(dateKey).get().await()

            val profile = if (profileSnap.exists()) {
                profileSnap.toObject(UserProfile::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
            } else null

            val plan = if (planSnap.exists()) {
                try {
                    planSnap.toObject(DailyPlan::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                } catch (_: Exception) {
                    val data = planSnap.data
                    if (data != null) {
                        DailyPlan(
                            id = planSnap.id,
                            userId = data["userId"] as? String ?: uid,
                            dateKey = data["dateKey"] as? String ?: planSnap.id,
                            completionPercent = (data["completionPercent"] as? Number)?.toLong() ?: 0L,
                            energyLevel = data["energyLevel"] as? String ?: EnergyLevel.STEADY.name,
                            prayers = (data["prayers"] as? List<*>)?.mapNotNull { it as? Map<*, *> }?.map(PrayerCheckItem::fromMap).orEmpty(),
                            mustDos = (data["mustDos"] as? List<*>)?.mapNotNull { it as? Map<*, *> }?.map(ChecklistItem::fromMap).orEmpty(),
                            mustAvoids = (data["mustAvoids"] as? List<*>)?.mapNotNull { it as? Map<*, *> }?.map(ChecklistItem::fromMap).orEmpty(),
                            resetModeActive = data["resetModeActive"] as? Boolean ?: false,
                            resetPenaltyApplied = data["resetPenaltyApplied"] as? Boolean ?: false,
                            penaltyPoints = (data["penaltyPoints"] as? Number)?.toLong() ?: 0L
                        )
                    } else null
                }
            } else null

            val audit = if (auditSnap.exists()) {
                auditSnap.toObject(EodAudit::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
            } else null

            Triple(profile, plan, audit)
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            null
        }
    }
}

