package com.example.ui.components

import android.Manifest
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.DailyPlan
import com.example.data.EodAudit
import com.example.data.UserProfile
import com.example.i18n.LocalAppLanguage
import com.example.notifications.DailySummaryReport
import com.example.notifications.LocationHelper
import com.example.notifications.NotificationPrefs
import com.example.notifications.NotificationSettings
import com.example.notifications.NotificationStrings
import com.example.notifications.PrayerCalcMethod
import com.example.notifications.PrayerNotificationManager
import com.example.notifications.PrayerScheduler
import com.example.notifications.PrayerTimeCalculator
import kotlinx.coroutines.launch

@Composable
fun PrayerRemindersSection(
    profile: UserProfile,
    todayPlan: DailyPlan?,
    todayAudit: EodAudit?,
    userEmail: String
) {
    val context = LocalContext.current
    val lang = LocalAppLanguage.current
    val text = remember(lang) { NotificationStrings.forLanguage(lang) }
    val scope = rememberCoroutineScope()

    var settings by remember {
        val loaded = NotificationPrefs.load(context)
        val withEmail = if (loaded.summaryEmail.isBlank() && userEmail.isNotBlank()) {
            loaded.copy(summaryEmail = userEmail)
        } else loaded
        mutableStateOf(withEmail)
    }
    var statusNote by remember { mutableStateOf<String?>(null) }
    var locating by remember { mutableStateOf(false) }
    var showCityPicker by remember { mutableStateOf(false) }

    val todayTimes = remember(settings.latitude, settings.longitude, settings.calcMethod) {
        PrayerScheduler.todayPrayerTimes(settings)
    }

    fun applySettings(next: NotificationSettings) {
        settings = next
        NotificationPrefs.save(context, next)
        PrayerScheduler.rescheduleAll(context)
    }

    val notifPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            applySettings(settings.copy(prayerRemindersEnabled = true))
            statusNote = null
        } else {
            statusNote = text.notifPermissionNeeded
        }
    }

    val locationPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            locating = true
            statusNote = null
            scope.launch {
                val resolved = LocationHelper.fetchApproximateLocation(context)
                locating = false
                if (resolved != null) {
                    applySettings(
                        settings.copy(
                            hasLocation = true,
                            latitude = resolved.latitude,
                            longitude = resolved.longitude,
                            locationLabel = resolved.label
                        )
                    )
                } else {
                    statusNote = text.locationDeniedFallback
                    showCityPicker = true
                }
            }
        } else {
            statusNote = text.locationDeniedFallback
            showCityPicker = true
        }
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.NotificationsActive,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(22.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = text.sectionTitle,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = text.sectionSubtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Main reminders toggle
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
                Text(
                    text = text.enableRemindersTitle,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = text.enableRemindersDesc,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Switch(
                checked = settings.prayerRemindersEnabled,
                onCheckedChange = { enable ->
                    if (!enable) {
                        applySettings(settings.copy(prayerRemindersEnabled = false))
                        statusNote = null
                    } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                        !PrayerNotificationManager.canPostNotifications(context)
                    ) {
                        notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                    } else {
                        applySettings(settings.copy(prayerRemindersEnabled = true))
                        statusNote = null
                    }
                },
                modifier = Modifier.testTag("prayer_reminders_switch")
            )
        }

        // Location badge + buttons
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.surfaceContainer,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.LocationOn,
                            contentDescription = text.locationLabel,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = settings.locationLabel,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    TextButton(
                        onClick = { showCityPicker = !showCityPicker },
                        modifier = Modifier.testTag("toggle_city_picker_button")
                    ) {
                        Text(text.chooseCity, maxLines = 1)
                    }
                }

                OutlinedButton(
                    onClick = {
                        if (LocationHelper.hasCoarseLocationPermission(context)) {
                            locating = true
                            scope.launch {
                                val resolved = LocationHelper.fetchApproximateLocation(context)
                                locating = false
                                if (resolved != null) {
                                    applySettings(
                                        settings.copy(
                                            hasLocation = true,
                                            latitude = resolved.latitude,
                                            longitude = resolved.longitude,
                                            locationLabel = resolved.label
                                        )
                                    )
                                    statusNote = null
                                } else {
                                    statusNote = text.locationDeniedFallback
                                    showCityPicker = true
                                }
                            }
                        } else {
                            locationPermissionLauncher.launch(Manifest.permission.ACCESS_COARSE_LOCATION)
                        }
                    },
                    enabled = !locating,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("use_location_button")
                ) {
                    if (locating) {
                        CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                    } else {
                        Icon(Icons.Outlined.LocationOn, contentDescription = null, modifier = Modifier.size(16.dp))
                    }
                    Spacer(Modifier.width(8.dp))
                    Text(text.useMyLocation)
                }

                if (showCityPicker) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        PrayerTimeCalculator.cityPresets.forEach { preset ->
                            FilterChip(
                                selected = settings.locationLabel == preset.name,
                                onClick = {
                                    applySettings(
                                        settings.copy(
                                            hasLocation = true,
                                            latitude = preset.lat,
                                            longitude = preset.lng,
                                            locationLabel = preset.name
                                        )
                                    )
                                    statusNote = null
                                    showCityPicker = false
                                },
                                label = { Text(preset.name, maxLines = 1) }
                            )
                        }
                    }
                }

                // Today's 5 prayer times preview
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    todayTimes.forEach { entry ->
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = NotificationStrings.prayerName(lang, entry.id),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = entry.formattedTime,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }

                // Calc method selector
                Text(
                    text = text.calcMethodLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    PrayerCalcMethod.entries.forEach { method ->
                        FilterChip(
                            selected = settings.calcMethod == method,
                            onClick = { applySettings(settings.copy(calcMethod = method)) },
                            label = { Text(method.id, maxLines = 1) }
                        )
                    }
                }
            }
        }

        // 30-min Yes/No follow-up toggle
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
                Text(
                    text = text.followUpSwitchTitle,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = text.followUpSwitchDesc,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Switch(
                checked = settings.followUpEnabled,
                onCheckedChange = { applySettings(settings.copy(followUpEnabled = it)) },
                modifier = Modifier.testTag("prayer_followup_switch")
            )
        }

        // Evening summary toggle + time chips
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
                Text(
                    text = text.eodSwitchTitle,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = text.eodSwitchDesc,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Switch(
                checked = settings.eodSummaryEnabled,
                onCheckedChange = { enable ->
                    if (enable && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                        !PrayerNotificationManager.canPostNotifications(context)
                    ) {
                        notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                    }
                    applySettings(settings.copy(eodSummaryEnabled = enable))
                },
                modifier = Modifier.testTag("eod_summary_switch")
            )
        }

        if (settings.eodSummaryEnabled) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Schedule,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(16.dp)
                )
                listOf(20 to "8:00 PM", 21 to "9:00 PM", 22 to "10:00 PM").forEach { (hour, label) ->
                    FilterChip(
                        selected = settings.eodHour == hour,
                        onClick = { applySettings(settings.copy(eodHour = hour, eodMinute = 0)) },
                        label = { Text(label) }
                    )
                }
            }
        }

        OutlinedTextField(
            value = settings.summaryEmail,
            onValueChange = { applySettings(settings.copy(summaryEmail = it)) },
            label = { Text(text.emailInputLabel) },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("summary_email_input")
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = {
                    val report = DailySummaryReport.build(
                        profile = profile,
                        plan = todayPlan,
                        audit = todayAudit,
                        locationLabel = settings.locationLabel
                    )
                    DailySummaryReport.openEmailComposer(
                        context = context,
                        recipientEmail = settings.summaryEmail.ifBlank { userEmail },
                        content = report
                    )
                },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("email_summary_button")
            ) {
                Icon(Icons.Outlined.Email, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text(text.emailReportButton, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }

            OutlinedButton(
                onClick = {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                        !PrayerNotificationManager.canPostNotifications(context)
                    ) {
                        notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                    } else {
                        PrayerScheduler.triggerTestFlow(context)
                        Toast.makeText(context, text.testSentToast, Toast.LENGTH_SHORT).show()
                    }
                },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.secondary),
                modifier = Modifier
                    .height(48.dp)
                    .testTag("test_notification_button")
            ) {
                Text(text.testNotificationButton, maxLines = 1)
            }
        }

        Text(
            text = text.honestEmailNote,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        if (!statusNote.isNullOrBlank()) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = statusNote.orEmpty(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
    }
}
