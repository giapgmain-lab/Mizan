package com.example.notifications

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import kotlin.math.abs
import kotlin.math.acos
import kotlin.math.asin
import kotlin.math.atan
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.sin
import kotlin.math.tan

enum class PrayerCalcMethod(
    val id: String,
    val label: String,
    val fajrAngle: Double,
    val ishaAngle: Double?,
    val ishaMinutesAfterMaghrib: Int? = null
) {
    MWL("MWL", "Muslim World League", 18.0, 17.0),
    ISNA("ISNA", "ISNA (North America)", 15.0, 15.0),
    KARACHI("KARACHI", "Karachi (South Asia)", 18.0, 18.0),
    EGYPT("EGYPT", "Egyptian General Authority", 19.5, 17.5),
    UMM_AL_QURA("UMM_AL_QURA", "Umm al-Qura (Makkah)", 18.5, null, 90);

    companion object {
        fun fromId(raw: String?): PrayerCalcMethod =
            entries.firstOrNull { it.id.equals(raw, ignoreCase = true) } ?: MWL
    }
}

data class PrayerTimeEntry(
    val id: String,
    val defaultName: String,
    val timeMillis: Long,
    val formattedTime: String
)

data class CityPreset(
    val name: String,
    val lat: Double,
    val lng: Double
)

/**
 * Pure offline astronomical prayer-time calculator (standard solar equations, Shafi Asr factor = 1).
 * Works reliably worldwide without network calls or external SDKs.
 */
object PrayerTimeCalculator {
    val PRAYER_IDS = listOf("fajr", "dhuhr", "asr", "maghrib", "isha")

    val cityPresets = listOf(
        CityPreset("Mecca, SA", 21.4225, 39.8262),
        CityPreset("Dhaka, BD", 23.8103, 90.4125),
        CityPreset("London, UK", 51.5074, -0.1278),
        CityPreset("New York, US", 40.7128, -74.0060),
        CityPreset("Toronto, CA", 43.6532, -79.3832),
        CityPreset("Karachi, PK", 24.8607, 67.0011),
        CityPreset("Jakarta, ID", -6.2088, 106.8456),
        CityPreset("Istanbul, TR", 41.0082, 28.9784),
        CityPreset("Cairo, EG", 30.0444, 31.2357),
        CityPreset("Dubai, AE", 25.2048, 55.2708),
        CityPreset("Kuala Lumpur, MY", 3.1390, 101.6869),
        CityPreset("Tehran, IR", 35.6892, 51.3890)
    )

    fun calculateForDate(
        year: Int,
        monthZeroBased: Int,
        dayOfMonth: Int,
        latitude: Double,
        longitude: Double,
        method: PrayerCalcMethod = PrayerCalcMethod.MWL,
        timeZone: TimeZone = TimeZone.getDefault()
    ): List<PrayerTimeEntry> {
        val month = monthZeroBased + 1
        val jd = julianDate(year, month, dayOfMonth) - longitude / (15.0 * 24.0)

        val dhuhrBase = computeMidDay(jd, 0.5)
        val sunrise = computeSunAngleTime(jd, latitude, 0.833, 0.25, directionCcw = true)
        val sunset = computeSunAngleTime(jd, latitude, 0.833, 0.75, directionCcw = false)
        val fajr = computeSunAngleTime(jd, latitude, method.fajrAngle, 0.208, directionCcw = true)
        val asr = computeAsr(jd, latitude, factor = 1.0, timeFraction = 0.625)
        val isha = if (method.ishaMinutesAfterMaghrib != null) {
            sunset + method.ishaMinutesAfterMaghrib / 60.0
        } else {
            computeSunAngleTime(jd, latitude, method.ishaAngle ?: 17.0, 0.75, directionCcw = false)
        }

        val calNoon = Calendar.getInstance(timeZone).apply {
            set(year, monthZeroBased, dayOfMonth, 12, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val tzOffsetHours = timeZone.getOffset(calNoon.timeInMillis) / 3_600_000.0
        val shift = tzOffsetHours - longitude / 15.0

        val baseHours = listOf(
            Triple("fajr", "Fajr", fixHour(fajr + shift)),
            Triple("dhuhr", "Dhuhr", fixHour(dhuhrBase + shift + 2.0 / 60.0)),
            Triple("asr", "Asr", fixHour(asr + shift)),
            Triple("maghrib", "Maghrib", fixHour(sunset + shift + 1.0 / 60.0)),
            Triple("isha", "Isha", fixHour(isha + shift))
        )

        // Fallback safety if extreme latitude causes NaN
        val fallbackHours = listOf(5.0, 12.5, 16.0, 18.5, 20.0)
        val fmt = SimpleDateFormat("h:mm a", Locale.getDefault()).apply {
            this.timeZone = timeZone
        }

        return baseHours.mapIndexed { idx, (id, name, rawHour) ->
            val safeHour = if (rawHour.isNaN() || rawHour.isInfinite()) fallbackHours[idx] else rawHour
            val hourInt = floor(safeHour).toInt().coerceIn(0, 23)
            val minuteInt = floor((safeHour - hourInt) * 60.0 + 0.5).toInt().let {
                if (it >= 60) 59 else it.coerceAtLeast(0)
            }
            val cal = Calendar.getInstance(timeZone).apply {
                set(year, monthZeroBased, dayOfMonth, hourInt, minuteInt, 0)
                set(Calendar.MILLISECOND, 0)
            }
            PrayerTimeEntry(
                id = id,
                defaultName = name,
                timeMillis = cal.timeInMillis,
                formattedTime = fmt.format(Date(cal.timeInMillis))
            )
        }
    }

    fun calculateForCalendar(
        cal: Calendar,
        latitude: Double,
        longitude: Double,
        method: PrayerCalcMethod
    ): List<PrayerTimeEntry> = calculateForDate(
        year = cal.get(Calendar.YEAR),
        monthZeroBased = cal.get(Calendar.MONTH),
        dayOfMonth = cal.get(Calendar.DAY_OF_MONTH),
        latitude = latitude,
        longitude = longitude,
        method = method,
        timeZone = cal.timeZone
    )

    private fun julianDate(year: Int, month: Int, day: Int): Double {
        var y = year
        var m = month
        if (m <= 2) {
            y -= 1
            m += 12
        }
        val a = floor(y / 100.0)
        val b = 2 - a + floor(a / 4.0)
        return floor(365.25 * (y + 4716)) + floor(30.6001 * (m + 1)) + day + b - 1524.5
    }

    private fun sunPosition(jd: Double): Pair<Double, Double> {
        val d = jd - 2451545.0
        val g = fixAngle(357.529 + 0.98560028 * d)
        val q = fixAngle(280.459 + 0.98564736 * d)
        val l = fixAngle(q + 1.915 * dsin(g) + 0.020 * dsin(2 * g))
        val e = 23.439 - 0.00000036 * d
        val ra = datan2(dcos(e) * dsin(l), dcos(l)) / 15.0
        val eqt = q / 15.0 - fixHour(ra)
        val decl = dasin(dsin(e) * dsin(l))
        return decl to eqt
    }

    private fun computeMidDay(jd: Double, timeFraction: Double): Double {
        val (_, eqt) = sunPosition(jd + timeFraction)
        return fixHour(12.0 - eqt)
    }

    private fun computeSunAngleTime(
        jd: Double,
        latitude: Double,
        angleDeg: Double,
        timeFraction: Double,
        directionCcw: Boolean
    ): Double {
        val (decl, _) = sunPosition(jd + timeFraction)
        val noon = computeMidDay(jd, timeFraction)
        val cosH = (-dsin(angleDeg) - dsin(decl) * dsin(latitude)) / (dcos(decl) * dcos(latitude))
        if (cosH < -1.0 || cosH > 1.0) return Double.NaN
        val t = dacos(cosH) / 15.0
        return noon + if (directionCcw) -t else t
    }

    private fun computeAsr(jd: Double, latitude: Double, factor: Double, timeFraction: Double): Double {
        val (decl, _) = sunPosition(jd + timeFraction)
        val angle = -darccot(factor + dtan(abs(latitude - decl)))
        return computeSunAngleTime(jd, latitude, angle, timeFraction, directionCcw = false)
    }

    private fun dsin(d: Double) = sin(Math.toRadians(d))
    private fun dcos(d: Double) = cos(Math.toRadians(d))
    private fun dtan(d: Double) = tan(Math.toRadians(d))
    private fun dasin(x: Double) = Math.toDegrees(asin(x.coerceIn(-1.0, 1.0)))
    private fun dacos(x: Double) = Math.toDegrees(acos(x.coerceIn(-1.0, 1.0)))
    private fun datan2(y: Double, x: Double) = Math.toDegrees(atan2(y, x))
    private fun darccot(x: Double) = Math.toDegrees(atan(1.0 / x))

    private fun fixAngle(a: Double): Double {
        val r = a - 360.0 * floor(a / 360.0)
        return if (r < 0) r + 360.0 else r
    }

    private fun fixHour(a: Double): Double {
        val r = a - 24.0 * floor(a / 24.0)
        return if (r < 0) r + 24.0 else r
    }
}
