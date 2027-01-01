package com.example.notifications

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import com.example.data.DailyChecklistCatalog
import com.example.data.DailyPlan
import com.example.data.DateKeys
import com.example.data.EodAudit
import com.example.data.UserProfile
import com.example.i18n.LanguagePrefs

data class SummaryEmailContent(
    val subject: String,
    val body: String,
    val shortPreview: String
)

object DailySummaryReport {
    fun build(
        profile: UserProfile?,
        plan: DailyPlan?,
        audit: EodAudit? = null,
        dateKey: String = DateKeys.todayKey(),
        locationLabel: String = ""
    ): SummaryEmailContent {
        val hydrated = plan?.let { DailyChecklistCatalog.ensureChecklist(it) }
        val prayers = hydrated?.prayers ?: DailyChecklistCatalog.defaultPrayers()
        val mustDos = hydrated?.mustDos ?: DailyChecklistCatalog.defaultMustDos()
        val mustAvoids = hydrated?.mustAvoids ?: DailyChecklistCatalog.defaultMustAvoids()

        val prayersDone = prayers.count { it.done }
        val mustDosDone = mustDos.count { it.done }
        val avoidSlips = mustAvoids.filter { it.done }
        val journeyPct = profile?.journeyPercent ?: 0L
        val streak = profile?.currentStreak ?: 0L
        val completionPct = hydrated?.completionPercent ?: 0L

        val subject = "Elwazn Daily Progress Report — $dateKey ($completionPct%)"
        val shortPreview = "Prayers: $prayersDone/${prayers.size} • Must-Do: $mustDosDone/${mustDos.size} • Slips: ${avoidSlips.size} • Journey: $journeyPct%"

        val sb = StringBuilder()
        sb.appendLine("Elwazn — Daily Progress Summary")
        sb.appendLine("Date: $dateKey")
        if (locationLabel.isNotBlank()) sb.appendLine("Location: $locationLabel")
        if (!profile?.displayName.isNullOrBlank()) sb.appendLine("Name: ${profile?.displayName}")
        sb.appendLine()
        sb.appendLine("OVERVIEW")
        sb.appendLine("• Daily Completion: $completionPct%")
        sb.appendLine("• Journey Progress: $journeyPct%")
        sb.appendLine("• Current Streak: $streak day(s)")
        sb.appendLine("• Prayers Completed: $prayersDone / ${prayers.size}")
        sb.appendLine("• Daily Must-Dos: $mustDosDone / ${mustDos.size}")
        sb.appendLine("• Must-Avoid Slips: ${avoidSlips.size} / ${mustAvoids.size}")
        if (hydrated?.resetModeActive == true) {
            sb.appendLine("• Reset Mode: Active (take a calm restart)")
        }
        sb.appendLine()

        sb.appendLine("PRAYERS")
        prayers.forEach { p ->
            val mark = if (p.done) "[x]" else "[ ]"
            sb.appendLine("$mark ${p.name} (${p.windowLabel})")
        }
        sb.appendLine()

        sb.appendLine("DAILY OBLIGATIONS")
        mustDos.forEach { item ->
            val mark = if (item.done) "[x]" else "[ ]"
            sb.appendLine("$mark ${item.title}")
        }
        sb.appendLine()

        sb.appendLine("BOUNDARIES TO PROTECT")
        if (avoidSlips.isEmpty()) {
            sb.appendLine("✓ Zero slips logged today.")
        } else {
            avoidSlips.forEach { item ->
                sb.appendLine("! Slipped: ${item.title}")
            }
        }

        if (audit != null) {
            sb.appendLine()
            sb.appendLine("END-OF-DAY REFLECTION")
            if (audit.mood.isNotBlank()) sb.appendLine("Energy: ${audit.mood}")
            if (audit.whatNailed.isNotBlank()) sb.appendLine("What went well: ${audit.whatNailed}")
            if (audit.whatSlipped.isNotBlank()) sb.appendLine("What slipped: ${audit.whatSlipped}")
            if (audit.tomorrowTweak.isNotBlank()) sb.appendLine("Tomorrow's focus: ${audit.tomorrowTweak}")
            if (audit.reflection.isNotBlank()) sb.appendLine("Note: ${audit.reflection}")
        }

        sb.appendLine()
        sb.appendLine("— Sent from Elwazn (Quran-grounded daily balance)")

        return SummaryEmailContent(
            subject = subject,
            body = sb.toString(),
            shortPreview = shortPreview
        )
    }

    fun buildEmailIntent(recipientEmail: String, subject: String, body: String): Intent {
        val cleanEmail = recipientEmail.trim()
        return Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:")
            if (cleanEmail.isNotBlank()) {
                putExtra(Intent.EXTRA_EMAIL, arrayOf(cleanEmail))
            }
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, body)
        }
    }

    fun openEmailComposer(
        context: Context,
        recipientEmail: String,
        content: SummaryEmailContent
    ): Boolean {
        val intent = buildEmailIntent(recipientEmail, content.subject, content.body).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        return try {
            context.startActivity(intent)
            true
        } catch (_: ActivityNotFoundException) {
            val lang = LanguagePrefs.load(context)
            Toast.makeText(
                context,
                NotificationStrings.forLanguage(lang).noEmailAppToast,
                Toast.LENGTH_SHORT
            ).show()
            false
        }
    }
}
