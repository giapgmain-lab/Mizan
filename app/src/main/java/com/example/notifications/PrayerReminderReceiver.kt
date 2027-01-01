package com.example.notifications

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.data.DailyChecklistCatalog
import com.example.data.DateKeys
import com.example.data.MizanRepository
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull

class PrayerReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.action ?: return
        val appContext = context.applicationContext

        when (action) {
            Intent.ACTION_BOOT_COMPLETED,
            Intent.ACTION_TIME_CHANGED,
            Intent.ACTION_TIMEZONE_CHANGED -> {
                PrayerScheduler.rescheduleAll(appContext)
            }

            PrayerNotificationManager.ACTION_PRAYER_TIME -> {
                val prayerId = intent.getStringExtra(PrayerNotificationManager.EXTRA_PRAYER_ID) ?: return
                val settings = NotificationPrefs.load(appContext)
                if (settings.prayerRemindersEnabled) {
                    PrayerNotificationManager.showPrayerTimeNotification(
                        context = appContext,
                        prayerId = prayerId,
                        locationLabel = settings.locationLabel
                    )
                    PrayerScheduler.scheduleSinglePrayerNextDay(appContext, prayerId)
                }
            }

            PrayerNotificationManager.ACTION_PRAYER_FOLLOWUP -> {
                val prayerId = intent.getStringExtra(PrayerNotificationManager.EXTRA_PRAYER_ID) ?: return
                val settings = NotificationPrefs.load(appContext)
                if (!settings.prayerRemindersEnabled || !settings.followUpEnabled) return

                val pendingResult = goAsync()
                CoroutineScope(Dispatchers.IO).launch {
                    try {
                        val alreadyDone = withTimeoutOrNull(7_000L) {
                            val repo = MizanRepository(appContext)
                            val snap = repo.fetchNotificationContext(DateKeys.todayKey())
                            val hydrated = snap?.second?.let { DailyChecklistCatalog.ensureChecklist(it) }
                            hydrated?.prayers?.firstOrNull { it.id.equals(prayerId, ignoreCase = true) }?.done == true
                        } ?: false

                        if (!alreadyDone) {
                            PrayerNotificationManager.showFollowUpCheckNotification(
                                context = appContext,
                                prayerId = prayerId,
                                isTest = false
                            )
                        }
                    } finally {
                        pendingResult.finish()
                    }
                }
            }

            PrayerNotificationManager.ACTION_PRAYER_YES -> {
                val prayerId = intent.getStringExtra(PrayerNotificationManager.EXTRA_PRAYER_ID) ?: return
                val notifId = intent.getIntExtra(
                    PrayerNotificationManager.EXTRA_NOTIFICATION_ID,
                    PrayerNotificationManager.followUpNotifId(prayerId)
                )
                val isTest = intent.getBooleanExtra(PrayerNotificationManager.EXTRA_IS_TEST, false)
                if (isTest) {
                    PrayerNotificationManager.updateFollowUpResult(
                        context = appContext,
                        prayerId = prayerId,
                        notifId = notifId,
                        markedDone = true
                    )
                    return
                }

                val pendingResult = goAsync()
                CoroutineScope(Dispatchers.IO).launch {
                    try {
                        withTimeoutOrNull(8_000L) {
                            if (Firebase.auth.currentUser != null) {
                                val todayKey = DateKeys.todayKey()
                                val repo = MizanRepository(appContext)
                                val snap = repo.fetchNotificationContext(todayKey)
                                val hydrated = snap?.second?.let { DailyChecklistCatalog.ensureChecklist(it) }
                                val currentPrayers = hydrated?.prayers ?: DailyChecklistCatalog.defaultPrayers()
                                val currentMustDos = hydrated?.mustDos ?: DailyChecklistCatalog.defaultMustDos()
                                val currentAvoids = hydrated?.mustAvoids ?: DailyChecklistCatalog.defaultMustAvoids()

                                val target = currentPrayers.firstOrNull { it.id.equals(prayerId, ignoreCase = true) }
                                if (target != null && !target.done) {
                                    val updatedPrayers = currentPrayers.map { item ->
                                        if (item.id.equals(prayerId, ignoreCase = true)) item.copy(done = true) else item
                                    }
                                    val allDone = updatedPrayers.isNotEmpty() && updatedPrayers.all { it.done }
                                    repo.saveChecklistUpdate(
                                        dateKey = todayKey,
                                        prayers = updatedPrayers,
                                        mustDos = currentMustDos,
                                        mustAvoids = currentAvoids,
                                        journeyDelta = DailyChecklistCatalog.PRAYER_REWARD_PCT,
                                        newBadges = if (allDone) listOf("all_five_prayers") else emptyList()
                                    )
                                }
                            }
                        }
                        PrayerNotificationManager.updateFollowUpResult(
                            context = appContext,
                            prayerId = prayerId,
                            notifId = notifId,
                            markedDone = true
                        )
                    } finally {
                        pendingResult.finish()
                    }
                }
            }

            PrayerNotificationManager.ACTION_PRAYER_NO -> {
                val prayerId = intent.getStringExtra(PrayerNotificationManager.EXTRA_PRAYER_ID) ?: return
                val notifId = intent.getIntExtra(
                    PrayerNotificationManager.EXTRA_NOTIFICATION_ID,
                    PrayerNotificationManager.followUpNotifId(prayerId)
                )
                PrayerNotificationManager.updateFollowUpResult(
                    context = appContext,
                    prayerId = prayerId,
                    notifId = notifId,
                    markedDone = false
                )
            }

            PrayerNotificationManager.ACTION_EOD_SUMMARY -> {
                val settings = NotificationPrefs.load(appContext)
                if (!settings.eodSummaryEnabled) return

                val pendingResult = goAsync()
                CoroutineScope(Dispatchers.IO).launch {
                    try {
                        val todayKey = DateKeys.todayKey()
                        val loaded = withTimeoutOrNull(8_000L) {
                            val repo = MizanRepository(appContext)
                            repo.fetchNotificationContext(todayKey)
                        }
                        val recipient = settings.summaryEmail.ifBlank {
                            Firebase.auth.currentUser?.email.orEmpty()
                        }
                        val content = if (loaded != null) {
                            DailySummaryReport.build(
                                profile = loaded.first,
                                plan = loaded.second,
                                audit = loaded.third,
                                dateKey = todayKey,
                                locationLabel = settings.locationLabel
                            )
                        } else {
                            val cached = NotificationPrefs.loadLastSummaryPreview(appContext)
                            DailySummaryReport.build(
                                profile = null,
                                plan = null,
                                audit = null,
                                dateKey = todayKey,
                                locationLabel = settings.locationLabel
                            ).let { base ->
                                if (cached.isNotBlank()) base.copy(shortPreview = cached) else base
                            }
                        }
                        PrayerNotificationManager.showEodSummaryNotification(
                            context = appContext,
                            recipientEmail = recipient,
                            content = content
                        )
                        PrayerScheduler.scheduleNextEod(appContext)
                    } finally {
                        pendingResult.finish()
                    }
                }
            }
        }
    }
}
