package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BookmarkAdded
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material.icons.outlined.ThumbUp
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.DailyChecklistCatalog
import com.example.data.DailyPlan
import com.example.data.EnergyLevel
import com.example.data.EodAudit
import com.example.data.EodBreakdown
import com.example.i18n.ChecklistI18n
import com.example.i18n.LocalAppLanguage
import com.example.i18n.LocalAppStrings
import com.example.i18n.VerseSection
import com.example.ui.AiActionState
import com.example.ui.components.CalmingLoadingCard
import com.example.ui.components.QuietErrorBanner
import com.example.ui.components.QuranicVerseBanner

@Composable
fun EodAuditScreen(
    todayPlan: DailyPlan?,
    todayAudit: EodAudit?,
    aiState: AiActionState,
    pendingBreakdown: EodBreakdown?,
    onAnalyze: (EnergyLevel, String) -> Unit,
    onSaveAudit: (EnergyLevel, String, EodBreakdown) -> Unit,
    onClearError: () -> Unit,
    onEmailSummary: () -> Unit = {}
) {
    val lang = LocalAppLanguage.current
    val ui = ChecklistI18n.ui(lang)
    val strings = LocalAppStrings.current
    var selectedMood by remember(todayAudit?.mood) {
        mutableStateOf(EnergyLevel.fromRaw(todayAudit?.mood ?: todayPlan?.energyLevel))
    }
    var reflection by remember(todayAudit?.reflection) {
        mutableStateOf(todayAudit?.reflection.orEmpty())
    }

    val hydratedPlan = remember(todayPlan) {
        todayPlan?.let { DailyChecklistCatalog.ensureChecklist(it) }
    }
    val prayers = hydratedPlan?.prayers.orEmpty()
    val mustDos = hydratedPlan?.mustDos.orEmpty()
    val mustAvoids = hydratedPlan?.mustAvoids.orEmpty()
    val brokenAvoids = mustAvoids.filter { it.done }
    val prayersDone = prayers.count { it.done }
    val mustDosDone = mustDos.count { it.done }
    val penaltyApplied = hydratedPlan?.resetPenaltyApplied == true ||
        brokenAvoids.size >= DailyChecklistCatalog.MUST_AVOID_RESET_THRESHOLD
    val tasks = hydratedPlan?.tasks.orEmpty()
    val completed = tasks.filter { it.done }
    val missed = tasks.filter { !it.done }
    val activeBreakdown = pendingBreakdown ?: todayAudit?.let {
        EodBreakdown(it.whatNailed, it.whatSlipped, it.tomorrowTweak)
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column {
                    Text(
                        text = strings.auditTitle,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = strings.auditSubtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
                QuranicVerseBanner(section = VerseSection.AUDIT)
            }

            // Accountability Checklist Summary
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ChecklistMetricTile(
                        label = strings.prayersWord,
                        value = "$prayersDone/${if (prayers.isEmpty()) 5 else prayers.size}",
                        isWarning = prayers.isNotEmpty() && prayersDone < prayers.size,
                        modifier = Modifier.weight(1f)
                    )
                    ChecklistMetricTile(
                        label = strings.mustDoWord,
                        value = "$mustDosDone/${if (mustDos.isEmpty()) 10 else mustDos.size}",
                        isWarning = false,
                        modifier = Modifier.weight(1f)
                    )
                    ChecklistMetricTile(
                        label = strings.slipsWord,
                        value = "${brokenAvoids.size}/${if (mustAvoids.isEmpty()) 12 else mustAvoids.size}",
                        isWarning = brokenAvoids.isNotEmpty(),
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            if (brokenAvoids.isNotEmpty()) {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.72f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.35f))
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Warning,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = if (penaltyApplied) {
                                        "${strings.auditResetTriggered} (${brokenAvoids.size})"
                                    } else {
                                        strings.auditSlipsLogged
                                    },
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onErrorContainer,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            brokenAvoids.forEach { item ->
                                val loc = ChecklistI18n.mustAvoid(item.id, item.title, item.modernExample, item.resetTip, lang)
                                Text(
                                    text = "• ${loc.title}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onErrorContainer
                                )
                            }
                        }
                    }
                }
            }

            // Completed vs Missed snapshot
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = ui.secFocus,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${completed.size}/${tasks.size} ${ui.done}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        if (tasks.isEmpty()) {
                            Text(
                                text = ui.preparing,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        } else {
                            tasks.forEach { task ->
                                val loc = ChecklistI18n.task(task.id, task.title, task.takeaway, lang)
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Icon(
                                        imageVector = if (task.done) Icons.Filled.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                                        contentDescription = null,
                                        tint = if (task.done) MaterialTheme.colorScheme.primary
                                        else MaterialTheme.colorScheme.outline,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(
                                        text = loc.title,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = if (task.done) MaterialTheme.colorScheme.onSurface
                                        else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Mood & Reflection input
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "How did your energy feel?",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            EnergyLevel.entries.forEach { level ->
                                val selected = selectedMood == level
                                FilterChip(
                                    selected = selected,
                                    onClick = { selectedMood = level },
                                    label = {
                                        Text(
                                            text = when (level) {
                                                EnergyLevel.LOW -> strings.energyLow
                                                EnergyLevel.STEADY -> strings.energySteady
                                                EnergyLevel.ENERGIZED -> strings.energyEnergized
                                            },
                                            style = MaterialTheme.typography.labelLarge
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                    ),
                                    modifier = Modifier.testTag("eod_mood_${level.name.lowercase()}")
                                )
                            }
                        }

                        OutlinedTextField(
                            value = reflection,
                            onValueChange = { if (it.length <= 280) reflection = it },
                            label = { Text("1-sentence reflection (optional)") },
                            placeholder = { Text("e.g., Afternoon felt rushed, mornings felt calm.") },
                            singleLine = false,
                            maxLines = 3,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("eod_reflection_input")
                        )

                        Button(
                            onClick = { onAnalyze(selectedMood, reflection) },
                            enabled = aiState !is AiActionState.Loading,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("analyze_day_button")
                        ) {
                            if (aiState is AiActionState.Loading) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(18.dp),
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    strokeWidth = 2.dp
                                )
                                Spacer(Modifier.width(10.dp))
                                Text("Reflecting...")
                            } else {
                                Icon(
                                    imageVector = Icons.Outlined.AutoAwesome,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(8.dp))
                                Text("Analyze My Day", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }
            }

            if (aiState is AiActionState.Loading) {
                item {
                    CalmingLoadingCard("Preparing your calm 3-card breakdown...")
                }
            }

            if (aiState is AiActionState.Error) {
                item {
                    QuietErrorBanner(
                        message = aiState.message,
                        onDismiss = onClearError
                    )
                }
            }

            if (activeBreakdown != null) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        AuditCard(
                            icon = Icons.Outlined.ThumbUp,
                            title = "What You Nailed",
                            body = activeBreakdown.whatNailed,
                            accent = MaterialTheme.colorScheme.primary,
                            container = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                        )
                        AuditCard(
                            icon = Icons.Outlined.Visibility,
                            title = "What Slipped",
                            body = activeBreakdown.whatSlipped,
                            accent = MaterialTheme.colorScheme.secondary,
                            container = MaterialTheme.colorScheme.surfaceContainer
                        )
                        AuditCard(
                            icon = Icons.Outlined.Lightbulb,
                            title = "One Tweak for Tomorrow",
                            body = activeBreakdown.tomorrowTweak,
                            accent = MaterialTheme.colorScheme.tertiary,
                            container = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f)
                        )

                        if (pendingBreakdown != null) {
                            Button(
                                onClick = { onSaveAudit(selectedMood, reflection, pendingBreakdown) },
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .testTag("save_audit_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.BookmarkAdded,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = when {
                                        todayAudit != null -> "Update Today's Audit"
                                        penaltyApplied -> "Save Audit (Reset Logged)"
                                        else -> "Save Audit (+4% Journey)"
                                    },
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        } else if (todayAudit != null) {
                            OutlinedButton(
                                onClick = { onAnalyze(selectedMood, reflection) },
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Refresh breakdown")
                            }
                        }
                    }
                }
            }

            item {
                OutlinedButton(
                    onClick = onEmailSummary,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("eod_email_summary_button")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Email,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(com.example.notifications.NotificationStrings.forLanguage(lang).emailReportButton)
                }
            }

            item { Spacer(Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun AuditCard(
    icon: ImageVector,
    title: String,
    body: String,
    accent: Color,
    container: Color
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = container,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.2f))
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.8f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(20.dp)
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = body,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun ChecklistMetricTile(
    label: String,
    value: String,
    isWarning: Boolean,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = if (isWarning) {
            MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.65f)
        } else {
            MaterialTheme.colorScheme.surfaceContainerLowest
        },
        border = BorderStroke(
            1.dp,
            if (isWarning) MaterialTheme.colorScheme.error.copy(alpha = 0.35f)
            else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = if (isWarning) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
