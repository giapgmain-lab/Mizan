package com.example.notifications

import android.content.Context

data class NotificationSettings(
    val prayerRemindersEnabled: Boolean = false,
    val followUpEnabled: Boolean = true,
    val eodSummaryEnabled: Boolean = true,
    val eodHour: Int = 21,
    val eodMinute: Int = 0,
    val calcMethod: PrayerCalcMethod = PrayerCalcMethod.MWL,
    val hasLocation: Boolean = false,
    val latitude: Double = 21.4225,
    val longitude: Double = 39.8262,
    val locationLabel: String = "Mecca, SA",
    val summaryEmail: String = ""
)

object NotificationPrefs {
    private const val PREFS_NAME = "elwazn_notifications_v1"
    private const val KEY_PRAYER_ENABLED = "prayer_enabled"
    private const val KEY_FOLLOWUP_ENABLED = "followup_enabled"
    private const val KEY_EOD_ENABLED = "eod_enabled"
    private const val KEY_EOD_HOUR = "eod_hour"
    private const val KEY_EOD_MINUTE = "eod_minute"
    private const val KEY_CALC_METHOD = "calc_method"
    private const val KEY_HAS_LOC = "has_location"
    private const val KEY_LAT = "latitude"
    private const val KEY_LNG = "longitude"
    private const val KEY_LOC_LABEL = "location_label"
    private const val KEY_EMAIL = "summary_email"
    private const val KEY_LAST_SUMMARY = "last_summary_text"

    private fun prefs(context: Context) =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun load(context: Context): NotificationSettings {
        val p = prefs(context)
        return NotificationSettings(
            prayerRemindersEnabled = p.getBoolean(KEY_PRAYER_ENABLED, false),
            followUpEnabled = p.getBoolean(KEY_FOLLOWUP_ENABLED, true),
            eodSummaryEnabled = p.getBoolean(KEY_EOD_ENABLED, true),
            eodHour = p.getInt(KEY_EOD_HOUR, 21).coerceIn(0, 23),
            eodMinute = p.getInt(KEY_EOD_MINUTE, 0).coerceIn(0, 59),
            calcMethod = PrayerCalcMethod.fromId(p.getString(KEY_CALC_METHOD, PrayerCalcMethod.MWL.id)),
            hasLocation = p.getBoolean(KEY_HAS_LOC, false),
            latitude = p.getString(KEY_LAT, null)?.toDoubleOrNull() ?: 21.4225,
            longitude = p.getString(KEY_LNG, null)?.toDoubleOrNull() ?: 39.8262,
            locationLabel = p.getString(KEY_LOC_LABEL, null)?.takeIf { it.isNotBlank() } ?: "Mecca, SA",
            summaryEmail = p.getString(KEY_EMAIL, "").orEmpty()
        )
    }

    fun save(context: Context, settings: NotificationSettings) {
        prefs(context).edit()
            .putBoolean(KEY_PRAYER_ENABLED, settings.prayerRemindersEnabled)
            .putBoolean(KEY_FOLLOWUP_ENABLED, settings.followUpEnabled)
            .putBoolean(KEY_EOD_ENABLED, settings.eodSummaryEnabled)
            .putInt(KEY_EOD_HOUR, settings.eodHour.coerceIn(0, 23))
            .putInt(KEY_EOD_MINUTE, settings.eodMinute.coerceIn(0, 59))
            .putString(KEY_CALC_METHOD, settings.calcMethod.id)
            .putBoolean(KEY_HAS_LOC, settings.hasLocation)
            .putString(KEY_LAT, settings.latitude.toString())
            .putString(KEY_LNG, settings.longitude.toString())
            .putString(KEY_LOC_LABEL, settings.locationLabel.take(80))
            .putString(KEY_EMAIL, settings.summaryEmail.trim().take(120))
            .apply()
    }

    fun saveLastSummaryPreview(context: Context, text: String) {
        prefs(context).edit().putString(KEY_LAST_SUMMARY, text.take(400)).apply()
    }

    fun loadLastSummaryPreview(context: Context): String =
        prefs(context).getString(KEY_LAST_SUMMARY, "").orEmpty()
}
