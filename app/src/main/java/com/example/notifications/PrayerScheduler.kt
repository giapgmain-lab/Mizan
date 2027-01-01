package com.example.notifications

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import java.util.Calendar

object PrayerScheduler {
    private const val FOLLOWUP_DELAY_MS = 30L * 60L * 1000L
    private const val REQ_BASE_PRAYER = 4100
    private const val REQ_BASE_FOLLOWUP = 4200
    private const val REQ_EOD = 4300

    fun todayPrayerTimes(settings: NotificationSettings): List<PrayerTimeEntry> =
        PrayerTimeCalculator.calculateForCalendar(
            cal = Calendar.getInstance(),
            latitude = settings.latitude,
            longitude = settings.longitude,
            method = settings.calcMethod
        )

    fun rescheduleAll(context: Context) {
        val settings = NotificationPrefs.load(context)
        cancelAll(context)
        PrayerNotificationManager.ensureChannels(context)

        val now = System.currentTimeMillis()
        if (settings.prayerRemindersEnabled) {
            PrayerTimeCalculator.PRAYER_IDS.forEachIndexed { idx, prayerId ->
                val nextTime = findNextPrayerTimeMillis(settings, prayerId, now + 5_000L)
                if (nextTime != null) {
                    scheduleExactOrIdle(
                        context = context,
                        triggerAtMillis = nextTime,
                        requestCode = REQ_BASE_PRAYER + idx,
                        intent = Intent(context, PrayerReminderReceiver::class.java).apply {
                            action = PrayerNotificationManager.ACTION_PRAYER_TIME
                            putExtra(PrayerNotificationManager.EXTRA_PRAYER_ID, prayerId)
                        }
                    )
                    if (settings.followUpEnabled) {
                        val followUpTime = nextTime + FOLLOWUP_DELAY_MS
                        scheduleExactOrIdle(
                            context = context,
                            triggerAtMillis = followUpTime,
                            requestCode = REQ_BASE_FOLLOWUP + idx,
                            intent = Intent(context, PrayerReminderReceiver::class.java).apply {
                                action = PrayerNotificationManager.ACTION_PRAYER_FOLLOWUP
                                putExtra(PrayerNotificationManager.EXTRA_PRAYER_ID, prayerId)
                            }
                        )
                    }
                }
            }
        }

        if (settings.eodSummaryEnabled) {
            val nextEod = nextTimeOfDayMillis(settings.eodHour, settings.eodMinute, now + 5_000L)
            scheduleExactOrIdle(
                context = context,
                triggerAtMillis = nextEod,
                requestCode = REQ_EOD,
                intent = Intent(context, PrayerReminderReceiver::class.java).apply {
                    action = PrayerNotificationManager.ACTION_EOD_SUMMARY
                }
            )
        }
    }

    fun scheduleSinglePrayerNextDay(context: Context, prayerId: String) {
        val settings = NotificationPrefs.load(context)
        if (!settings.prayerRemindersEnabled) return
        val idx = PrayerTimeCalculator.PRAYER_IDS.indexOf(prayerId).takeIf { it >= 0 } ?: return
        val nextTime = findNextPrayerTimeMillis(settings, prayerId, System.currentTimeMillis() + 60_000L) ?: return

        scheduleExactOrIdle(
            context = context,
            triggerAtMillis = nextTime,
            requestCode = REQ_BASE_PRAYER + idx,
            intent = Intent(context, PrayerReminderReceiver::class.java).apply {
                action = PrayerNotificationManager.ACTION_PRAYER_TIME
                putExtra(PrayerNotificationManager.EXTRA_PRAYER_ID, prayerId)
            }
        )
        if (settings.followUpEnabled) {
            scheduleExactOrIdle(
                context = context,
                triggerAtMillis = nextTime + FOLLOWUP_DELAY_MS,
                requestCode = REQ_BASE_FOLLOWUP + idx,
                intent = Intent(context, PrayerReminderReceiver::class.java).apply {
                    action = PrayerNotificationManager.ACTION_PRAYER_FOLLOWUP
                    putExtra(PrayerNotificationManager.EXTRA_PRAYER_ID, prayerId)
                }
            )
        }
    }

    fun scheduleFollowUpIn30Min(context: Context, prayerId: String) {
        val settings = NotificationPrefs.load(context)
        if (!settings.prayerRemindersEnabled || !settings.followUpEnabled) return
        val idx = PrayerTimeCalculator.PRAYER_IDS.indexOf(prayerId).takeIf { it >= 0 } ?: return
        scheduleExactOrIdle(
            context = context,
            triggerAtMillis = System.currentTimeMillis() + FOLLOWUP_DELAY_MS,
            requestCode = REQ_BASE_FOLLOWUP + idx,
            intent = Intent(context, PrayerReminderReceiver::class.java).apply {
                action = PrayerNotificationManager.ACTION_PRAYER_FOLLOWUP
                putExtra(PrayerNotificationManager.EXTRA_PRAYER_ID, prayerId)
            }
        )
    }

    fun scheduleNextEod(context: Context) {
        val settings = NotificationPrefs.load(context)
        if (!settings.eodSummaryEnabled) return
        val nextEod = nextTimeOfDayMillis(settings.eodHour, settings.eodMinute, System.currentTimeMillis() + 60_000L)
        scheduleExactOrIdle(
            context = context,
            triggerAtMillis = nextEod,
            requestCode = REQ_EOD,
            intent = Intent(context, PrayerReminderReceiver::class.java).apply {
                action = PrayerNotificationManager.ACTION_EOD_SUMMARY
            }
        )
    }

    fun cancelAll(context: Context) {
        val am = context.getSystemService(AlarmManager::class.java) ?: return
        PrayerTimeCalculator.PRAYER_IDS.indices.forEach { idx ->
            cancelPending(context, am, REQ_BASE_PRAYER + idx, PrayerNotificationManager.ACTION_PRAYER_TIME)
            cancelPending(context, am, REQ_BASE_FOLLOWUP + idx, PrayerNotificationManager.ACTION_PRAYER_FOLLOWUP)
        }
        cancelPending(context, am, REQ_EOD, PrayerNotificationManager.ACTION_EOD_SUMMARY)
    }

    fun triggerTestFlow(context: Context) {
        val settings = NotificationPrefs.load(context)
        PrayerNotificationManager.showPrayerTimeNotification(context, "dhuhr", settings.locationLabel)
        PrayerNotificationManager.showFollowUpCheckNotification(context, "dhuhr", isTest = true)
    }

    private fun findNextPrayerTimeMillis(
        settings: NotificationSettings,
        prayerId: String,
        afterMillis: Long
    ): Long? {
        for (dayOffset in 0..1) {
            val cal = Calendar.getInstance().apply {
                add(Calendar.DAY_OF_YEAR, dayOffset)
            }
            val list = PrayerTimeCalculator.calculateForCalendar(
                cal = cal,
                latitude = settings.latitude,
                longitude = settings.longitude,
                method = settings.calcMethod
            )
            val entry = list.firstOrNull { it.id == prayerId }
            if (entry != null && entry.timeMillis > afterMillis) {
                return entry.timeMillis
            }
        }
        return null
    }

    private fun nextTimeOfDayMillis(hour: Int, minute: Int, afterMillis: Long): Long {
        val cal = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour.coerceIn(0, 23))
            set(Calendar.MINUTE, minute.coerceIn(0, 59))
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        if (cal.timeInMillis <= afterMillis) {
            cal.add(Calendar.DAY_OF_YEAR, 1)
        }
        return cal.timeInMillis
    }

    private fun scheduleExactOrIdle(
        context: Context,
        triggerAtMillis: Long,
        requestCode: Int,
        intent: Intent
    ) {
        val am = context.getSystemService(AlarmManager::class.java) ?: return
        val pending = PendingIntent.getBroadcast(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        try {
            // Play-compliant: setAndAllowWhileIdle requires no SCHEDULE_EXACT_ALARM permission.
            am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAtMillis, pending)
        } catch (_: SecurityException) {
            // Gracefully skip if OS restricts alarm scheduling.
        }
    }

    private fun cancelPending(
        context: Context,
        am: AlarmManager,
        requestCode: Int,
        action: String
    ) {
        val intent = Intent(context, PrayerReminderReceiver::class.java).apply { this.action = action }
        val pending = PendingIntent.getBroadcast(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
        )
        if (pending != null) {
            am.cancel(pending)
            pending.cancel()
        }
    }
}
