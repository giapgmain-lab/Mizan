package com.example.data

import androidx.annotation.Keep
import com.google.firebase.firestore.IgnoreExtraProperties

@Keep
@IgnoreExtraProperties
data class PrayerCheckItem(
    val id: String = "",
    val name: String = "",
    val windowLabel: String = "",
    val modernTip: String = "",
    val verseRef: String = "",
    val done: Boolean = false
) {
    fun toMap(): Map<String, Any> = mapOf(
        "id" to id.take(40),
        "name" to name.take(40),
        "windowLabel" to windowLabel.take(40),
        "modernTip" to modernTip.take(240),
        "verseRef" to verseRef.take(60),
        "done" to done
    )

    companion object {
        fun fromMap(map: Map<*, *>): PrayerCheckItem = PrayerCheckItem(
            id = map["id"] as? String ?: "",
            name = map["name"] as? String ?: "",
            windowLabel = map["windowLabel"] as? String ?: "",
            modernTip = map["modernTip"] as? String ?: "",
            verseRef = map["verseRef"] as? String ?: "",
            done = map["done"] as? Boolean ?: false
        )
    }
}

@Keep
@IgnoreExtraProperties
data class ChecklistItem(
    val id: String = "",
    val title: String = "",
    val pillar: String = PillarType.MIND.name,
    val modernExample: String = "",
    val verseRef: String = "",
    val resetTip: String = "",
    val done: Boolean = false
) {
    fun toMap(): Map<String, Any> = mapOf(
        "id" to id.take(50),
        "title" to title.take(140),
        "pillar" to PillarType.fromKey(pillar).name,
        "modernExample" to modernExample.take(320),
        "verseRef" to verseRef.take(60),
        "resetTip" to resetTip.take(240),
        "done" to done
    )

    companion object {
        fun fromMap(map: Map<*, *>): ChecklistItem = ChecklistItem(
            id = map["id"] as? String ?: "",
            title = map["title"] as? String ?: "",
            pillar = map["pillar"] as? String ?: PillarType.MIND.name,
            modernExample = map["modernExample"] as? String ?: "",
            verseRef = map["verseRef"] as? String ?: "",
            resetTip = map["resetTip"] as? String ?: "",
            done = map["done"] as? Boolean ?: false
        )
    }
}

data class DailyChecklistScore(
    val prayersDone: Int,
    val prayersTotal: Int,
    val mustDosDone: Int,
    val mustDosTotal: Int,
    val avoidBrokenCount: Int,
    val avoidTotal: Int,
    val penaltyPoints: Long,
    val completionPercent: Long,
    val needsReset: Boolean
)

object DailyChecklistCatalog {
    const val MUST_AVOID_RESET_THRESHOLD = 3
    const val PRAYER_REWARD_PCT = 1L
    const val MUST_DO_REWARD_PCT = 1L
    const val AVOID_SLIP_PENALTY_PCT = 2L
    const val RESET_TRIGGER_EXTRA_PENALTY_PCT = 5L
    const val RAMADAN_ITEM_REWARD_PCT = 1L

    fun defaultPrayers(): List<PrayerCheckItem> = listOf(
        PrayerCheckItem(
            id = "fajr",
            name = "Fajr",
            windowLabel = "Dawn",
            modernTip = "Start the morning with stillness before opening emails, news, or social feeds.",
            verseRef = "Surah 17:78 • 11:114"
        ),
        PrayerCheckItem(
            id = "dhuhr",
            name = "Dhuhr",
            windowLabel = "Midday",
            modernTip = "Block 10 quiet minutes on your calendar to reset focus in the middle of the workday.",
            verseRef = "Surah 17:78 • 30:18"
        ),
        PrayerCheckItem(
            id = "asr",
            name = "Asr",
            windowLabel = "Afternoon",
            modernTip = "Protect the late-afternoon anchor when fatigue makes distraction and reactivity loudest.",
            verseRef = "Surah 2:238 • 30:18"
        ),
        PrayerCheckItem(
            id = "maghrib",
            name = "Maghrib",
            windowLabel = "Sunset",
            modernTip = "Mark the transition from work mode to family, rest, and gratitude.",
            verseRef = "Surah 11:114 • 30:17"
        ),
        PrayerCheckItem(
            id = "isha",
            name = "Isha",
            windowLabel = "Night",
            modernTip = "Close the day with honesty and peace before screens pull you into late scrolling.",
            verseRef = "Surah 17:78 • 24:58"
        )
    )

    fun defaultMustDos(): List<ChecklistItem> = listOf(
        ChecklistItem(
            id = "md_truth",
            title = "Practice honesty & truthfulness",
            pillar = PillarType.INTEGRITY.name,
            modernExample = "Share accurate numbers at work, disclose AI assistance when relevant, and skip exaggerations in updates or resumes.",
            verseRef = "Surah 9:119 • 2:42"
        ),
        ChecklistItem(
            id = "md_promises",
            title = "Keep promises, contracts & deadlines",
            pillar = PillarType.INTEGRITY.name,
            modernExample = "Deliver commitments on time; if a delay is unavoidable, message early and renegotiate clearly.",
            verseRef = "Surah 17:34 • 5:1"
        ),
        ChecklistItem(
            id = "md_fairness",
            title = "Act with justice & fairness",
            pillar = PillarType.INTEGRITY.name,
            modernExample = "Credit teammates properly, price goods/services transparently, and judge disputes on facts rather than bias.",
            verseRef = "Surah 4:135 • 16:90"
        ),
        ChecklistItem(
            id = "md_gratitude",
            title = "Pause for remembrance & gratitude",
            pillar = PillarType.MIND.name,
            modernExample = "Take two unhurried screen-free moments to remember God and genuinely thank someone who helped you.",
            verseRef = "Surah 14:7 • 13:28"
        ),
        ChecklistItem(
            id = "md_family",
            title = "Respect & care for parents & family",
            pillar = PillarType.SPEECH.name,
            modernExample = "Call or check in patiently with parents or relatives, listen without interrupting, and offer real support.",
            verseRef = "Surah 17:23-24 • 31:14"
        ),
        ChecklistItem(
            id = "md_giving",
            title = "Give & support people in need",
            pillar = PillarType.FINANCE.name,
            modernExample = "Set aside clean money, food, skills, or mentorship for someone who needs a lift—quietly, not for clout.",
            verseRef = "Surah 2:267 • 2:274"
        ),
        ChecklistItem(
            id = "md_kind_speech",
            title = "Use calm, respectful speech",
            pillar = PillarType.SPEECH.name,
            modernExample = "Keep texts, DMs, and meetings courteous; challenge weak ideas without belittling the person.",
            verseRef = "Surah 17:53 • 2:83"
        ),
        ChecklistItem(
            id = "md_clean_wealth",
            title = "Earn cleanly & avoid waste",
            pillar = PillarType.FINANCE.name,
            modernExample = "Spend with balance between excess and stinginess, finish leftovers, and earn only from transparent value.",
            verseRef = "Surah 25:67 • 4:29"
        ),
        ChecklistItem(
            id = "md_humility",
            title = "Walk with humility & forgive slights",
            pillar = PillarType.MIND.name,
            modernExample = "Own mistakes cleanly without defensive excuses, stay composed in traffic or threads, and let minor offenses go.",
            verseRef = "Surah 25:63 • 3:134"
        ),
        ChecklistItem(
            id = "md_verify",
            title = "Seek knowledge & verify facts",
            pillar = PillarType.BALANCE.name,
            modernExample = "Learn something useful today and double-check headlines, clips, or screenshots before sharing or reacting.",
            verseRef = "Surah 20:114 • 17:36"
        )
    )

    fun defaultMustAvoids(): List<ChecklistItem> = listOf(
        ChecklistItem(
            id = "ma_ego",
            title = "Worshipping ego, clout or status",
            pillar = PillarType.MIND.name,
            modernExample = "Modern example: Compromising values for likes, flexing purchases for validation, or treating money/fame as ultimate authority.",
            verseRef = "Surah 31:13 • 31:18",
            resetTip = "Mute vanity metrics for 24 hours and do one good deed nobody else will see."
        ),
        ChecklistItem(
            id = "ma_deception",
            title = "Lying, fraud or misleading spin",
            pillar = PillarType.INTEGRITY.name,
            modernExample = "Modern example: Faking reports or metrics, hiding product defects, fabricating excuses, or passing off unverified AI claims as fact.",
            verseRef = "Surah 83:1-3 • 16:105",
            resetTip = "Correct one inaccurate statement directly today, even if it feels uncomfortable."
        ),
        ChecklistItem(
            id = "ma_backbiting",
            title = "Backbiting, gossip or mockery",
            pillar = PillarType.SPEECH.name,
            modernExample = "Modern example: Venting about a coworker in side DMs, trading group-chat rumors, or mocking someone online.",
            verseRef = "Surah 49:11-12 • 104:1",
            resetTip = "Leave or mute the gossip thread and speak only what you would say calmly to their face."
        ),
        ChecklistItem(
            id = "ma_usury",
            title = "Taking/charging usury or exploitative profit",
            pillar = PillarType.FINANCE.name,
            modernExample = "Modern example: Charging predatory interest, profiting from desperate debt, or offering exploitative lending terms.",
            verseRef = "Surah 2:275-279 • 3:130",
            resetTip = "Review any lending or pricing terms you control to ensure they remain fair and non-exploitative."
        ),
        ChecklistItem(
            id = "ma_cheating",
            title = "Unfair taking, cheating or unpaid work",
            pillar = PillarType.FINANCE.name,
            modernExample = "Modern example: Padding expenses, pirating paid software/media, withholding freelancer pay, or logging unworked hours.",
            verseRef = "Surah 2:188 • 4:29",
            resetTip = "Pay or return what is owed promptly and audit one recurring charge or time log honestly."
        ),
        ChecklistItem(
            id = "ma_parents_neglect",
            title = "Harshness to parents or cutting family ties",
            pillar = PillarType.SPEECH.name,
            modernExample = "Modern example: Snapping out of stress, giving silent treatment, or repeatedly brushing off reasonable care and contact.",
            verseRef = "Surah 17:23 • 47:22-23",
            resetTip = "Send one sincere apology or calm 5-minute check-in message today without waiting for perfection."
        ),
        ChecklistItem(
            id = "ma_indecency",
            title = "Crossing modesty & digital purity boundaries",
            pillar = PillarType.BALANCE.name,
            modernExample = "Modern example: Explicit late-night browsing, inappropriate DMs, or private habits you would hide from people you respect.",
            verseRef = "Surah 24:30-31 • 17:32",
            resetTip = "Enable app/site limits tonight and keep your phone charging outside the bedroom."
        ),
        ChecklistItem(
            id = "ma_intoxicants",
            title = "Intoxicants or mind-numbing abuse",
            pillar = PillarType.BALANCE.name,
            modernExample = "Modern example: Alcohol, recreational drugs, or compulsive numbing that clouds judgment and causes neglected responsibilities.",
            verseRef = "Surah 5:90-91 • 2:219",
            resetTip = "Clear triggers from your immediate environment and replace stress escapes with a walk, water, and prayer."
        ),
        ChecklistItem(
            id = "ma_aggression",
            title = "Anger, bullying or harming others",
            pillar = PillarType.SPEECH.name,
            modernExample = "Modern example: Sending rage texts, intimidating someone junior, road rage, or escalating arguments to win.",
            verseRef = "Surah 3:134 • 42:40",
            resetTip = "Draft hot replies in notes first and wait 15 minutes plus 3 deep breaths before sending anything."
        ),
        ChecklistItem(
            id = "ma_waste_envy",
            title = "Waste, greed, hoarding or envy",
            pillar = PillarType.FINANCE.name,
            modernExample = "Modern example: Tossing edible food, status impulse-buying, doom-comparing lifestyles, or refusing to share when able.",
            verseRef = "Surah 17:26-27 • 102:1-2",
            resetTip = "Unfollow 3 comparison-heavy accounts and donate or plan a meal from what you already have."
        ),
        ChecklistItem(
            id = "ma_rumors",
            title = "Spreading unverified rumors or false blame",
            pillar = PillarType.INTEGRITY.name,
            modernExample = "Modern example: Forwarding viral outrage clips unchecked, jumping to worst-case accusations, or amplifying misinformation.",
            verseRef = "Surah 49:6 • 17:36",
            resetTip = "Verify from two primary sources before forwarding—or stay silent until facts are clear."
        ),
        ChecklistItem(
            id = "ma_corruption",
            title = "Bribery, favoritism or breaking trust",
            pillar = PillarType.INTEGRITY.name,
            modernExample = "Modern example: Accepting kickbacks, unfair hiring favors, leaking private screenshots, or sharing confidential work data.",
            verseRef = "Surah 8:27 • 2:188",
            resetTip = "Keep private conversations locked down and recuse yourself whenever a conflict of interest appears."
        )
    )

    fun defaultRamadanItems(): List<ChecklistItem> = listOf(
        ChecklistItem(
            id = "rm_suhoor",
            title = "Pre-dawn meal (Suhoor) & clear intention",
            pillar = PillarType.BALANCE.name,
            modernExample = "Wake before dawn, hydrate calmly, and eat enough to stay steady during work or study.",
            verseRef = "Surah 2:187"
        ),
        ChecklistItem(
            id = "rm_fast",
            title = "Observe today's fast (Siyam) with patience",
            pillar = PillarType.BALANCE.name,
            modernExample = "Abstain from food and drink from dawn to sunset while keeping your energy composed.",
            verseRef = "Surah 2:183"
        ),
        ChecklistItem(
            id = "rm_iftar",
            title = "Break fast at sunset with gratitude & moderation",
            pillar = PillarType.BALANCE.name,
            modernExample = "End the fast at nightfall without excess or food waste—begin simply with water and thanks.",
            verseRef = "Surah 2:187 • 7:31"
        ),
        ChecklistItem(
            id = "rm_exemption",
            title = "Honor Quranic mercy exemptions honestly",
            pillar = PillarType.BALANCE.name,
            modernExample = "If ill, traveling, or unable to fast, accept the mercy granted—make up days or feed someone in need.",
            verseRef = "Surah 2:184–185"
        ),
        ChecklistItem(
            id = "rm_quran",
            title = "Read & reflect on the Quran (Tadabbur)",
            pillar = PillarType.MIND.name,
            modernExample = "Read even one page slowly with meaning and note one clear guidance point to apply today.",
            verseRef = "Surah 2:185 • 38:29"
        ),
        ChecklistItem(
            id = "rm_night_prayer",
            title = "Stand in quiet night prayer & remembrance",
            pillar = PillarType.MIND.name,
            modernExample = "Trade 15 minutes of late scrolling for calm recitation, prayer, and sincere supplication.",
            verseRef = "Surah 73:2–4 • 17:79"
        ),
        ChecklistItem(
            id = "rm_guard_speech",
            title = "Guard tongue, temper & feeds while fasting",
            pillar = PillarType.SPEECH.name,
            modernExample = "Fast from arguments, gossip, and outrage clips—let hunger soften your patience everywhere.",
            verseRef = "Surah 49:12 • 17:53"
        ),
        ChecklistItem(
            id = "rm_qadr",
            title = "Seek Laylatul Qadr with focused sincerity",
            pillar = PillarType.MIND.name,
            modernExample = "Especially in the final nights, clear distractions, seek forgiveness, and focus on the Quran.",
            verseRef = "Surah 97:1–5"
        ),
        ChecklistItem(
            id = "rm_zakat_review",
            title = "Review wealth & calculate Zakat obligation",
            pillar = PillarType.FINANCE.name,
            modernExample = "Check savings and surplus income transparently so your purifying charity (Zakat) is accurate.",
            verseRef = "Surah 2:110 • 9:103"
        ),
        ChecklistItem(
            id = "rm_zakat_give",
            title = "Pay Zakat or give charity quietly",
            pillar = PillarType.FINANCE.name,
            modernExample = "Direct purifying charity to those who truly need it without posting or seeking praise.",
            verseRef = "Surah 2:274 • 9:60"
        ),
        ChecklistItem(
            id = "rm_feed_needy",
            title = "Feed someone in need or share iftar",
            pillar = PillarType.FINANCE.name,
            modernExample = "Sponsor a meal, share groceries, or invite someone to iftar purely for the sake of God.",
            verseRef = "Surah 76:8–9 • 2:184"
        ),
        ChecklistItem(
            id = "rm_kinship",
            title = "Support relatives, orphans & struggling neighbors",
            pillar = PillarType.SPEECH.name,
            modernExample = "Check on family, orphans, or quiet neighbors and offer practical help with dignity.",
            verseRef = "Surah 2:215 • 4:36"
        )
    )

    fun ensureChecklist(plan: DailyPlan): DailyPlan {
        val prayers = if (plan.prayers.isEmpty()) defaultPrayers() else plan.prayers
        val mustDos = if (plan.mustDos.isEmpty()) defaultMustDos() else plan.mustDos
        val mustAvoids = if (plan.mustAvoids.isEmpty()) defaultMustAvoids() else plan.mustAvoids
        val ramadan = if (plan.ramadanItems.isEmpty()) defaultRamadanItems() else plan.ramadanItems
        return plan.copy(prayers = prayers, mustDos = mustDos, mustAvoids = mustAvoids, ramadanItems = ramadan)
    }

    fun calculateScore(
        prayers: List<PrayerCheckItem>,
        mustDos: List<ChecklistItem>,
        mustAvoids: List<ChecklistItem>
    ): DailyChecklistScore {
        val pTotal = prayers.size
        val pDone = prayers.count { it.done }
        val mTotal = mustDos.size
        val mDone = mustDos.count { it.done }
        val aTotal = mustAvoids.size
        val aBroken = mustAvoids.count { it.done }
        val needsReset = aBroken >= MUST_AVOID_RESET_THRESHOLD

        val baseTotal = (pTotal + mTotal).coerceAtLeast(1)
        val basePct = ((pDone + mDone) * 100L) / baseTotal
        val rawPenalty = (aBroken * AVOID_SLIP_PENALTY_PCT) +
            if (needsReset) RESET_TRIGGER_EXTRA_PENALTY_PCT else 0L
        val netPct = (basePct - (aBroken * 8L) - if (needsReset) 15L else 0L).coerceIn(0L, 100L)

        return DailyChecklistScore(
            prayersDone = pDone,
            prayersTotal = pTotal,
            mustDosDone = mDone,
            mustDosTotal = mTotal,
            avoidBrokenCount = aBroken,
            avoidTotal = aTotal,
            penaltyPoints = rawPenalty,
            completionPercent = netPct,
            needsReset = needsReset
        )
    }
}
