package com.example.notifications

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.Geocoder
import android.location.Location
import android.location.LocationManager
import android.os.Build
import androidx.core.content.ContextCompat
import java.util.Locale
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import kotlin.coroutines.resume

data class ResolvedLocation(
    val latitude: Double,
    val longitude: Double,
    val label: String
)

/**
 * Play-compliant coarse-location helper using Android's built-in LocationManager (zero extra SDKs).
 */
object LocationHelper {
    fun hasCoarseLocationPermission(context: Context): Boolean =
        ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

    @SuppressLint("MissingPermission")
    suspend fun fetchApproximateLocation(context: Context): ResolvedLocation? {
        if (!hasCoarseLocationPermission(context)) return null
        val lm = context.getSystemService(LocationManager::class.java) ?: return null

        val lastKnown: Location? = listOf(
            LocationManager.NETWORK_PROVIDER,
            LocationManager.PASSIVE_PROVIDER
        ).mapNotNull { provider ->
            try {
                if (lm.isProviderEnabled(provider)) lm.getLastKnownLocation(provider) else null
            } catch (_: SecurityException) {
                null
            } catch (_: IllegalArgumentException) {
                null
            }
        }.maxByOrNull { it.time }

        val freshOrCached = if (lastKnown != null && System.currentTimeMillis() - lastKnown.time < 6 * 3_600_000L) {
            lastKnown
        } else {
            withTimeoutOrNull(8_000L) {
                requestSingleCoarseLocation(context, lm)
            } ?: lastKnown
        } ?: return null

        val label = reverseGeocodeLabel(context, freshOrCached.latitude, freshOrCached.longitude)
        return ResolvedLocation(
            latitude = freshOrCached.latitude,
            longitude = freshOrCached.longitude,
            label = label
        )
    }

    @SuppressLint("MissingPermission")
    private suspend fun requestSingleCoarseLocation(
        context: Context,
        lm: LocationManager
    ): Location? = suspendCancellableCoroutine { cont ->
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            val provider = when {
                lm.isProviderEnabled(LocationManager.NETWORK_PROVIDER) -> LocationManager.NETWORK_PROVIDER
                lm.isProviderEnabled(LocationManager.PASSIVE_PROVIDER) -> LocationManager.PASSIVE_PROVIDER
                else -> {
                    cont.resume(null)
                    return@suspendCancellableCoroutine
                }
            }
            val signal = android.os.CancellationSignal()
            cont.invokeOnCancellation { signal.cancel() }
            try {
                lm.getCurrentLocation(
                    provider,
                    signal,
                    ContextCompat.getMainExecutor(context)
                ) { location ->
                    if (cont.isActive) cont.resume(location)
                }
            } catch (_: Exception) {
                if (cont.isActive) cont.resume(null)
            }
        } else {
            cont.resume(null)
        }
    }

    @Suppress("DEPRECATION")
    private suspend fun reverseGeocodeLabel(context: Context, lat: Double, lng: Double): String =
        withContext(Dispatchers.IO) {
            try {
                if (!Geocoder.isPresent()) return@withContext formatCoords(lat, lng)
                val geo = Geocoder(context, Locale.getDefault())
                val list = geo.getFromLocation(lat, lng, 1)
                val addr = list?.firstOrNull() ?: return@withContext formatCoords(lat, lng)
                val city = addr.locality ?: addr.subAdminArea ?: addr.adminArea
                val cc = addr.countryCode
                when {
                    !city.isNullOrBlank() && !cc.isNullOrBlank() -> "$city, $cc"
                    !city.isNullOrBlank() -> city
                    else -> formatCoords(lat, lng)
                }
            } catch (_: Exception) {
                formatCoords(lat, lng)
            }
        }

    private fun formatCoords(lat: Double, lng: Double): String =
        String.format(Locale.US, "%.2f°, %.2f°", lat, lng)
}
