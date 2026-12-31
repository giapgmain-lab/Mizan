package com.example.data

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

enum class PillarType(val id: String, val label: String, val shortLabel: String, val description: String) {
    MIND("mind", "Mind & Reflection", "Mind", "Mindfulness, gratitude, focused prayer & quiet connection"),
    INTEGRITY("integrity", "Integrity & Excellence", "Integrity", "Honesty, deep focus & keeping commitments"),
    FINANCE("finance", "Financial Ethics", "Finance", "Clean earnings, fairness & quiet generosity"),
    SPEECH("speech", "Speech & Relationships", "Speech", "Kindness, patience & avoiding gossip or toxicity"),
    BALANCE("balance", "Balance & Health", "Balance", "Moderation, restorative rest & physical stewardship");

    companion object {
        fun fromKey(raw: String?): PillarType =
            entries.firstOrNull { it.name.equals(raw, ignoreCase = true) || it.id.equals(raw, ignoreCase = true) }
                ?: MIND
    }
}

enum class EnergyLevel(val label: String) {
    LOW("Low"),
    STEADY("Steady"),
    ENERGIZED("Energized");

    companion object {
        fun fromRaw(raw: String?): EnergyLevel =
            entries.firstOrNull { it.name.equals(raw, ignoreCase = true) } ?: STEADY
    }
}

@Keep
@IgnoreExtraProperties
data class PillarScores(
    val mind: Long = 3L,
    val integrity: Long = 3L,
    val finance: Long = 3L,
    val speech: Long = 3L,
    val balance: Long = 3L
) {
    fun scoreFor(pillar: PillarType): Int = when (pillar) {
        PillarType.MIND -> mind.toInt()
        PillarType.INTEGRITY -> integrity.toInt()
        PillarType.FINANCE -> finance.toInt()
        PillarType.SPEECH -> speech.toInt()
        PillarType.BALANCE -> balance.toInt()
    }.coerceIn(1, 5)

    fun withScore(pillar: PillarType, score: Int): PillarScores {
        val clamped = score.coerceIn(1, 5).toLong()
        return when (pillar) {
            PillarType.MIND -> copy(mind = clamped)
            PillarType.INTEGRITY -> copy(integrity = clamped)
            PillarType.FINANCE -> copy(finance = clamped)
            PillarType.SPEECH -> copy(speech = clamped)
            PillarType.BALANCE -> copy(balance = clamped)
        }
    }

    fun toMap(): Map<String, Long> = mapOf(
        "mind" to mind.coerceIn(1L, 5L),
        "integrity" to integrity.coerceIn(1L, 5L),
        "finance" to finance.coerceIn(1L, 5L),
        "speech" to speech.coerceIn(1L, 5L),
        "balance" to balance.coerceIn(1L, 5L)
    )
}

@Keep
@IgnoreExtraProperties
data class UserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "Friend",
    val onboardingCompleted: Boolean = false,
    val pillars: PillarScores = PillarScores(),
    val journeyPercent: Long = 0L,
    val currentStreak: Long = 0L,
    val graceTokens: Long = 2L,
    val selectedThemeId: String = "sage",
    val unlockedBadges: List<String> = emptyList(),
    val demoDataLoaded: Boolean = false,
    val resetModeActive: Boolean = false,
    val ramadanModeEnabled: Boolean = false,
    val totalPenalties: Long = 0L,
    val lastPenaltyDate: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class MicroTask(
    val id: String = "",
    val title: String = "",
    val pillar: String = PillarType.MIND.name,
    val takeaway: String = "",
    val verseRef: String = "",
    val done: Boolean = false,
    val points: Long = 20L
) {
    fun toMap(): Map<String, Any> = mapOf(
        "id" to id,
        "title" to title.take(160),
        "pillar" to PillarType.fromKey(pillar).name,
        "takeaway" to takeaway.take(260),
        "verseRef" to verseRef.take(80),
        "done" to done,
        "points" to points.coerceIn(1L, 100L)
    )

    companion object {
        fun fromMap(map: Map<*, *>): MicroTask = MicroTask(
            id = map["id"] as? String ?: "",
            title = map["title"] as? String ?: "",
            pillar = map["pillar"] as? String ?: PillarType.MIND.name,
            takeaway = map["takeaway"] as? String ?: "",
            verseRef = map["verseRef"] as? String ?: "",
            done = map["done"] as? Boolean ?: false,
            points = (map["points"] as? Number)?.toLong() ?: 20L
        )
    }
}

@Keep
@IgnoreExtraProperties
data class DailyPlan(
    @DocumentId val id: String = "",
    val userId: String = "",
    val dateKey: String = "",
    val tasks: List<MicroTask> = emptyList(),
    val completionPercent: Long = 0L,
    val energyLevel: String = EnergyLevel.STEADY.name,
    val demoSeeded: Boolean = false,
    val prayers: List<PrayerCheckItem> = emptyList(),
    val mustDos: List<ChecklistItem> = emptyList(),
    val mustAvoids: List<ChecklistItem> = emptyList(),
    val ramadanItems: List<ChecklistItem> = emptyList(),
    val resetModeActive: Boolean = false,
    val resetPenaltyApplied: Boolean = false,
    val penaltyPoints: Long = 0L,
    val resetPlanSummary: String = "",
    val resetFocusItems: List<String> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class EodAudit(
    @DocumentId val id: String = "",
    val userId: String = "",
    val dateKey: String = "",
    val mood: String = EnergyLevel.STEADY.name,
    val reflection: String = "",
    val completedCount: Long = 0L,
    val missedCount: Long = 0L,
    val completionPercent: Long = 0L,
    val whatNailed: String = "",
    val whatSlipped: String = "",
    val tomorrowTweak: String = "",
    val demoSeeded: Boolean = false,
    val prayersDoneCount: Long = 0L,
    val prayersTotal: Long = 0L,
    val mustDosDoneCount: Long = 0L,
    val mustDosTotal: Long = 0L,
    val mustAvoidBrokenCount: Long = 0L,
    val penaltyApplied: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class AdvisorMessage(
    @DocumentId val id: String = "",
    val userId: String = "",
    val role: String = "user",
    val text: String = "",
    val verseRef: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class PatternInsight(
    @DocumentId val id: String = "",
    val userId: String = "",
    val period: String = "WEEKLY",
    val strengths: String = "",
    val dropOffPattern: String = "",
    val nextFocus: String = "",
    val summary: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

data class EodBreakdown(
    val whatNailed: String,
    val whatSlipped: String,
    val tomorrowTweak: String
)

data class MilestoneSpec(
    val percent: Int,
    val title: String,
    val subtitle: String,
    val rewardLabel: String
)

data class BadgeSpec(
    val id: String,
    val title: String,
    val description: String,
    val iconKey: String
)

data class AccentThemeSpec(
    val id: String,
    val name: String,
    val subtitle: String,
    val requiredPercent: Int,
    val swatchHex: Long
)

object MizanCatalog {
    val milestones = listOf(
        MilestoneSpec(10, "First Spark", "You started showing up gently.", "First Spark Badge"),
        MilestoneSpec(25, "Steady Rhythm", "Small wins are becoming automatic.", "Desert Sand Theme"),
        MilestoneSpec(50, "Balanced Core", "Halfway toward calm daily alignment.", "Calm Slate Theme"),
        MilestoneSpec(75, "Resilient Mind", "Grace tokens keep momentum intact.", "Golden Olive Theme"),
        MilestoneSpec(100, "Elwazn Mastery", "Your compass works under real pressure.", "Mastery Emblem")
    )

    val badges = listOf(
        BadgeSpec("first_spark", "First Anchor", "Complete your first daily prayer or obligation", "spark"),
        BadgeSpec("3_day_momentum", "3-Day Steadiness", "Keep a 3-day honest accountability streak", "flame"),
        BadgeSpec("all_five_prayers", "All 5 Prayers", "Complete all 5 mandatory prayers in one day", "spark"),
        BadgeSpec("boundary_keeper", "Boundary Keeper", "Finish a day with zero Must-Avoid slips", "balance"),
        BadgeSpec("honest_auditor", "Honest Auditor", "Save an End-of-Day review", "checklist"),
        BadgeSpec("calm_communicator", "Calm Speech", "Honor speech & relationship habits consistently", "chat"),
        BadgeSpec("clean_steward", "Clean Steward", "Practice fair financial stewardship", "wallet"),
        BadgeSpec("mizan_balanced", "Balanced Core", "Reach 50% Master Journey", "balance")
    )

    val themes = listOf(
        AccentThemeSpec("sage", "Soft Sage", "Calming forest neutral", 0, 0xFF3E6655),
        AccentThemeSpec("sand", "Desert Sand", "Warm grounded linen", 25, 0xFF7D5D42),
        AccentThemeSpec("slate", "Calm Slate", "Clear coastal focus", 50, 0xFF3B596A),
        AccentThemeSpec("amber", "Golden Olive", "Warm sunrise clarity", 75, 0xFF666033)
    )
}

sealed interface ResourceState<out T> {
    data object Loading : ResourceState<Nothing>
    data class Success<T>(val data: T) : ResourceState<T>
    data class Error(val message: String) : ResourceState<Nothing>
}
