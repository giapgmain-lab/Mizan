package com.example.data

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

object DateKeys {
    private val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.US)

    fun todayKey(): String = synchronized(formatter) {
        formatter.format(Calendar.getInstance().time)
    }

    fun daysAgoKey(daysAgo: Int): String = synchronized(formatter) {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -daysAgo)
        formatter.format(cal.time)
    }

    fun shortLabel(dateKey: String): String = try {
        val date = synchronized(formatter) { formatter.parse(dateKey) }
        val out = SimpleDateFormat("EEE", Locale.US)
        if (date != null) out.format(date) else dateKey.takeLast(2)
    } catch (_: Exception) {
        dateKey.takeLast(2)
    }

    fun dayNumber(dateKey: String): String = dateKey.takeLast(2).trimStart('0').ifEmpty { "0" }
}

object DemoDataGenerator {
    private val demoTemplates: List<List<MicroTask>> = listOf(
        listOf(
            MicroTask("d1", "Pause for 3 slow breaths before checking notifications", PillarType.MIND.name, "A steady pause breaks autopilot loops before the morning rush.", "Surah 13:28", false, 20),
            MicroTask("d2", "Finish one 20-minute single-task block with phone across the room", PillarType.INTEGRITY.name, "Focused effort honors your time and keeps promises to yourself.", "Surah 94:7-8", false, 20),
            MicroTask("d3", "Review one recurring subscription or expense with honesty", PillarType.FINANCE.name, "Clarity over money removes quiet anxiety and encourages fairness.", "Surah 25:67", false, 20),
            MicroTask("d4", "Send one brief, kind message without expecting a quick reply", PillarType.SPEECH.name, "Gentle words lower friction and build steady trust.", "Surah 17:53", false, 20),
            MicroTask("d5", "Step outside for 10 minutes of daylight and water", PillarType.BALANCE.name, "Small physical resets keep executive function online.", "Surah 7:31", false, 20)
        ),
        listOf(
            MicroTask("d1", "Write one genuine gratitude line after lunch", PillarType.MIND.name, "Noticing what is already steady widens emotional bandwidth.", "Surah 14:7", false, 20),
            MicroTask("d2", "Close one lingering message or small commitment", PillarType.INTEGRITY.name, "Finishing tiny open loops frees working memory fast.", "Surah 17:34", false, 20),
            MicroTask("d3", "Set aside a small amount for future charity or savings", PillarType.FINANCE.name, "Quiet, consistent giving keeps wealth in healthy perspective.", "Surah 2:274", false, 20),
            MicroTask("d4", "Wait two seconds before answering in a tense conversation", PillarType.SPEECH.name, "A two-second buffer protects relationships from reactive speech.", "Surah 41:34", false, 20),
            MicroTask("d5", "Stretch shoulders and neck for 3 minutes before bed", PillarType.BALANCE.name, "Rest is a trust, not something you earn by burning out.", "Surah 78:9", false, 20)
        )
    )

    private val demoCompletionPattern = listOf(80, 100, 60, 80, 100, 40, 80, 100, 60, 100, 80, 60, 80, 100)
    private val demoMoods = listOf(
        EnergyLevel.STEADY, EnergyLevel.ENERGIZED, EnergyLevel.LOW, EnergyLevel.STEADY,
        EnergyLevel.ENERGIZED, EnergyLevel.LOW, EnergyLevel.STEADY, EnergyLevel.ENERGIZED,
        EnergyLevel.STEADY, EnergyLevel.ENERGIZED, EnergyLevel.STEADY, EnergyLevel.LOW,
        EnergyLevel.STEADY, EnergyLevel.STEADY
    )
    private val demoReflections = listOf(
        "Morning focus block felt noticeably lighter today.",
        "Kept my energy steady by walking right after lunch.",
        "Low sleep made distractions louder. Used a grace mindset.",
        "Answered a tricky work note calmly instead of rushing.",
        "Finished my top promise before opening social feeds.",
        "Mid-week dip hit hard; kept two tiny habits alive.",
        "Cleared a lingering bill and felt real relief.",
        "Strong clarity after ten quiet minutes outside.",
        "Skipped evening stretch but stayed kind to myself.",
        "Felt grounded and present in conversations today.",
        "One short focus sprint carried most of my momentum.",
        "Energy dipped around 3pm; paused instead of forcing it.",
        "Honest check-in helped me spot what actually mattered.",
        "Starting today with calm intention and zero overwhelm."
    )

    private val demoNailed = listOf(
        "You protected your first calm morning window.",
        "You followed through on every micro-action gently.",
        "You showed up even with low battery.",
        "You paused before reacting in conversation.",
        "You honored deep focus with real consistency."
    )
    private val demoSlipped = listOf(
        "Evening wind-down slid when screens stayed close.",
        "Mid-afternoon tasks felt scattered without a break.",
        "A couple of habits got crowded out by urgent messages.",
        "Physical rest got pushed later than planned."
    )
    private val demoTweaks = listOf(
        "Put your charger across the room at 10:30pm.",
        "Shrink tomorrow's hardest task to a 5-minute start.",
        "Drink water before opening your laptop.",
        "Take a 3-minute walk between afternoon calls."
    )

    fun buildSeededPlans(days: Int = 14): List<DailyPlan> {
        // Seed daysAgo = 14 down to 1 (yesterday), leaving today fresh for interactive check-offs
        return (days downTo 1).mapIndexed { idx, daysAgo ->
            val dateKey = DateKeys.daysAgoKey(daysAgo)
            val template = demoTemplates[idx % demoTemplates.size]
            val targetPct = demoCompletionPattern[idx % demoCompletionPattern.size]
            val doneCount = (targetPct / 20).coerceIn(0, template.size)
            // Rotate which task was missed so pillar chart shows realistic variation
            val offset = idx % template.size
            val tasks = template.mapIndexed { tIdx, base ->
                val rotatedIdx = (tIdx + offset) % template.size
                base.copy(id = "demo_${dateKey}_$tIdx", done = rotatedIdx < doneCount)
            }
            val pct = if (tasks.isEmpty()) 0L else ((tasks.count { it.done } * 100L) / tasks.size)
            val prayersDoneTarget = when {
                targetPct >= 100 -> 5
                targetPct >= 80 -> 4
                targetPct >= 60 -> 4
                else -> 3
            }
            val prayers = DailyChecklistCatalog.defaultPrayers().mapIndexed { pIdx, p ->
                p.copy(done = pIdx < prayersDoneTarget)
            }
            val mustDoDoneTarget = ((targetPct / 10).coerceIn(3, 10))
            val mustDos = DailyChecklistCatalog.defaultMustDos().mapIndexed { mIdx, m ->
                m.copy(done = mIdx < mustDoDoneTarget)
            }
            val avoidBrokenCount = if (targetPct <= 40) 2 else if (targetPct <= 60) 1 else 0
            val mustAvoids = DailyChecklistCatalog.defaultMustAvoids().mapIndexed { aIdx, a ->
                a.copy(done = aIdx == (idx % 12) && avoidBrokenCount >= 1 || aIdx == ((idx + 3) % 12) && avoidBrokenCount >= 2)
            }
            val score = DailyChecklistCatalog.calculateScore(prayers, mustDos, mustAvoids)
            DailyPlan(
                userId = "",
                dateKey = dateKey,
                tasks = tasks,
                completionPercent = score.completionPercent,
                energyLevel = demoMoods[idx % demoMoods.size].name,
                demoSeeded = true,
                prayers = prayers,
                mustDos = mustDos,
                mustAvoids = mustAvoids,
                resetModeActive = score.needsReset,
                resetPenaltyApplied = score.needsReset,
                penaltyPoints = score.penaltyPoints
            )
        }
    }

    fun buildSeededAudits(days: Int = 14): List<EodAudit> {
        return (days downTo 1).mapIndexed { idx, daysAgo ->
            val dateKey = DateKeys.daysAgoKey(daysAgo)
            val targetPct = demoCompletionPattern[idx % demoCompletionPattern.size]
            val completed = (targetPct / 20).coerceIn(0, 5)
            val missed = 5 - completed
            val prayersDone = when {
                targetPct >= 100 -> 5L
                targetPct >= 60 -> 4L
                else -> 3L
            }
            val mustDosDone = (targetPct / 10).coerceIn(3, 10).toLong()
            val avoidBroken = if (targetPct <= 40) 2L else if (targetPct <= 60) 1L else 0L
            EodAudit(
                userId = "",
                dateKey = dateKey,
                mood = demoMoods[idx % demoMoods.size].name,
                reflection = demoReflections[idx % demoReflections.size],
                completedCount = completed.toLong(),
                missedCount = missed.toLong(),
                completionPercent = targetPct.toLong(),
                whatNailed = demoNailed[idx % demoNailed.size],
                whatSlipped = demoSlipped[idx % demoSlipped.size],
                tomorrowTweak = demoTweaks[idx % demoTweaks.size],
                demoSeeded = true,
                prayersDoneCount = prayersDone,
                prayersTotal = 5L,
                mustDosDoneCount = mustDosDone,
                mustDosTotal = 10L,
                mustAvoidBrokenCount = avoidBroken,
                penaltyApplied = avoidBroken >= DailyChecklistCatalog.MUST_AVOID_RESET_THRESHOLD.toLong()
            )
        }
    }

    fun starterTasksForToday(pillars: PillarScores = PillarScores()): List<MicroTask> {
        val lowestPillar = PillarType.entries.minByOrNull { pillars.scoreFor(it) } ?: PillarType.MIND
        val first = when (lowestPillar) {
            PillarType.MIND -> MicroTask("t1", "Take 3 quiet breaths before unlocking your phone", PillarType.MIND.name, "Mindful stillness resets attention before digital noise begins.", "Surah 13:28", false, 20)
            PillarType.INTEGRITY -> MicroTask("t1", "Do one 15-minute focus sprint on your main task", PillarType.INTEGRITY.name, "Small finished blocks beat hours of scattered effort.", "Surah 94:7-8", false, 20)
            PillarType.FINANCE -> MicroTask("t1", "Check today's spending for 2 minutes with curiosity", PillarType.FINANCE.name, "Calm awareness builds fair and sustainable money habits.", "Surah 25:67", false, 20)
            PillarType.SPEECH -> MicroTask("t1", "Offer one sincere thank-you or kind check-in", PillarType.SPEECH.name, "Intentional kindness eases tension in modern relationships.", "Surah 17:53", false, 20)
            PillarType.BALANCE -> MicroTask("t1", "Drink a full glass of water and stretch for 2 minutes", PillarType.BALANCE.name, "Steady physical care anchors your focus all day.", "Surah 7:31", false, 20)
        }
        return listOf(
            first,
            MicroTask("t2", "Complete one small promise you made to yourself", PillarType.INTEGRITY.name, "Kept micro-commitments quietly rebuild self-trust.", "Surah 17:34", false, 20),
            MicroTask("t3", "Skip one impulse scroll by switching apps away", PillarType.MIND.name, "Reducing friction around calm beats relying on willpower.", "Surah 23:3", false, 20),
            MicroTask("t4", "Pause 2 seconds before replying to a tricky message", PillarType.SPEECH.name, "Brief space turns reaction into thoughtful response.", "Surah 41:34", false, 20),
            MicroTask("t5", "Set a calm stopping time for work screens tonight", PillarType.BALANCE.name, "Rest protects tomorrow's clarity and emotional patience.", "Surah 78:9", false, 20)
        )
    }
}
