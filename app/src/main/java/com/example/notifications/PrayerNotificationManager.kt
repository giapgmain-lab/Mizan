package com.example.notifications

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.MainActivity
import com.example.R
import com.example.i18n.LanguagePrefs

object PrayerNotificationManager {
    const val CHANNEL_PRAYER_TIME = "elwazn_prayer_time"
    const val CHANNEL_PRAYER_FOLLOWUP = "elwazn_prayer_followup"
    const val CHANNEL_EOD_SUMMARY = "elwazn_eod_summary"

    const val ACTION_PRAYER_TIME = "com.example.action.PRAYER_TIME"
    const val ACTION_PRAYER_FOLLOWUP = "com.example.action.PRAYER_FOLLOWUP"
    const val ACTION_PRAYER_YES = "com.example.action.PRAYER_YES"
    const val ACTION_PRAYER_NO = "com.example.action.PRAYER_NO"
    const val ACTION_EOD_SUMMARY = "com.example.action.EOD_SUMMARY"

    const val EXTRA_PRAYER_ID = "extra_prayer_id"
    const val EXTRA_NOTIFICATION_ID = "extra_notification_id"
    const val EXTRA_IS_TEST = "extra_is_test"

    private const val NOTIF_ID_BASE_PRAYER = 2100
    private const val NOTIF_ID_BASE_FOLLOWUP = 2200
    private const val NOTIF_ID_EOD = 2300

    fun prayerNotifId(prayerId: String): Int =
        NOTIF_ID_BASE_PRAYER + PrayerTimeCalculator.PRAYER_IDS.indexOf(prayerId).coerceAtLeast(0)

    fun followUpNotifId(prayerId: String): Int =
        NOTIF_ID_BASE_FOLLOWUP + PrayerTimeCalculator.PRAYER_IDS.indexOf(prayerId).coerceAtLeast(0)

    fun canPostNotifications(context: Context): Boolean {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val granted = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
            if (!granted) return false
        }
        return NotificationManagerCompat.from(context).areNotificationsEnabled()
    }

    fun ensureChannels(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val nm = context.getSystemService(NotificationManager::class.java) ?: return
        val lang = LanguagePrefs.load(context)
        val strings = NotificationStrings.forLanguage(lang)

        val channels = listOf(
            NotificationChannel(
                CHANNEL_PRAYER_TIME,
                strings.channelPrayerName,
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = strings.enableRemindersDesc
                enableVibration(true)
            },
            NotificationChannel(
                CHANNEL_PRAYER_FOLLOWUP,
                strings.channelFollowUpName,
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = strings.followUpSwitchDesc
                enableVibration(true)
            },
            NotificationChannel(
                CHANNEL_EOD_SUMMARY,
                strings.channelEodName,
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = strings.eodSwitchDesc
            }
        )
        nm.createNotificationChannels(channels)
    }

    private fun openAppPendingIntent(context: Context, requestCode: Int): PendingIntent {
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        return PendingIntent.getActivity(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    fun showPrayerTimeNotification(context: Context, prayerId: String, locationLabel: String) {
        if (!canPostNotifications(context)) return
        ensureChannels(context)
        val lang = LanguagePrefs.load(context)
        val strings = NotificationStrings.forLanguage(lang)
        val prayerName = NotificationStrings.prayerName(lang, prayerId)
        val notifId = prayerNotifId(prayerId)

        val notification = NotificationCompat.Builder(context, CHANNEL_PRAYER_TIME)
            .setSmallIcon(R.drawable.ic_stat_elwazn)
            .setContentTitle(strings.prayerTimeTitle(prayerName))
            .setContentText(strings.prayerTimeBody(prayerName, locationLabel))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(openAppPendingIntent(context, notifId))
            .build()

        NotificationManagerCompat.from(context).notify(notifId, notification)
    }

    fun showFollowUpCheckNotification(context: Context, prayerId: String, isTest: Boolean = false) {
        if (!canPostNotifications(context)) return
        ensureChannels(context)
        val lang = LanguagePrefs.load(context)
        val strings = NotificationStrings.forLanguage(lang)
        val prayerName = NotificationStrings.prayerName(lang, prayerId)
        val notifId = if (isTest) NOTIF_ID_BASE_FOLLOWUP + 99 else followUpNotifId(prayerId)

        val yesIntent = Intent(context, PrayerReminderReceiver::class.java).apply {
            action = ACTION_PRAYER_YES
            putExtra(EXTRA_PRAYER_ID, prayerId)
            putExtra(EXTRA_NOTIFICATION_ID, notifId)
            putExtra(EXTRA_IS_TEST, isTest)
        }
        val noIntent = Intent(context, PrayerReminderReceiver::class.java).apply {
            action = ACTION_PRAYER_NO
            putExtra(EXTRA_PRAYER_ID, prayerId)
            putExtra(EXTRA_NOTIFICATION_ID, notifId)
            putExtra(EXTRA_IS_TEST, isTest)
        }

        val yesPending = PendingIntent.getBroadcast(
            context,
            notifId * 10 + 1,
            yesIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val noPending = PendingIntent.getBroadcast(
            context,
            notifId * 10 + 2,
            noIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, CHANNEL_PRAYER_FOLLOWUP)
            .setSmallIcon(R.drawable.ic_stat_elwazn)
            .setContentTitle(strings.followUpTitle(prayerName))
            .setContentText(strings.followUpBody(prayerName))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .setContentIntent(openAppPendingIntent(context, notifId))
            .addAction(0, strings.yesAction, yesPending)
            .addAction(0, strings.noAction, noPending)
            .build()

        NotificationManagerCompat.from(context).notify(notifId, notification)
    }

    fun updateFollowUpResult(
        context: Context,
        prayerId: String,
        notifId: Int,
        markedDone: Boolean
    ) {
        if (!canPostNotifications(context)) return
        ensureChannels(context)
        val lang = LanguagePrefs.load(context)
        val strings = NotificationStrings.forLanguage(lang)
        val prayerName = NotificationStrings.prayerName(lang, prayerId)

        val title = if (markedDone) strings.markedDoneTitle(prayerName) else strings.gentleDismissTitle(prayerName)
        val body = if (markedDone) strings.markedDoneBody else strings.gentleDismissBody

        val notification = NotificationCompat.Builder(context, CHANNEL_PRAYER_FOLLOWUP)
            .setSmallIcon(R.drawable.ic_stat_elwazn)
            .setContentTitle(title)
            .setContentText(body)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setAutoCancel(true)
            .setTimeoutAfter(8_000L)
            .setContentIntent(openAppPendingIntent(context, notifId))
            .build()

        NotificationManagerCompat.from(context).notify(notifId, notification)
    }

    fun showEodSummaryNotification(
        context: Context,
        recipientEmail: String,
        content: SummaryEmailContent
    ) {
        if (!canPostNotifications(context)) return
        ensureChannels(context)
        val lang = LanguagePrefs.load(context)
        val strings = NotificationStrings.forLanguage(lang)

        val emailIntent = DailySummaryReport.buildEmailIntent(recipientEmail, content.subject, content.body)
        val canHandleEmail = emailIntent.resolveActivity(context.packageManager) != null
        val emailPending = if (canHandleEmail) {
            PendingIntent.getActivity(
                context,
                NOTIF_ID_EOD + 1,
                emailIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
        } else {
            openAppPendingIntent(context, NOTIF_ID_EOD + 1)
        }

        val builder = NotificationCompat.Builder(context, CHANNEL_EOD_SUMMARY)
            .setSmallIcon(R.drawable.ic_stat_elwazn)
            .setContentTitle(strings.eodTitle)
            .setContentText(content.shortPreview.ifBlank { strings.eodDefaultBody })
            .setStyle(NotificationCompat.BigTextStyle().bigText(content.shortPreview.ifBlank { strings.eodDefaultBody }))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .setContentIntent(openAppPendingIntent(context, NOTIF_ID_EOD))
            .addAction(0, strings.emailReportAction, emailPending)

        NotificationManagerCompat.from(context).notify(NOTIF_ID_EOD, builder.build())
    }
}
