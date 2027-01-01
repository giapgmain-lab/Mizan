package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ChecklistItem
import com.example.data.DailyChecklistCatalog
import com.example.data.PillarType
import com.example.data.PrayerCheckItem
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.OutlinedButton
import com.example.i18n.ChecklistI18n
import com.example.i18n.LearnMoreI18n
import com.example.i18n.LocalAppLanguage
import com.example.ui.AiActionState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ResetPlanBanner(
    brokenAvoids: List<ChecklistItem>,
    penaltyPoints: Long,
    resetPlanSummary: String,
    resetFocusItems: List<String>,
    resetState: AiActionState,
    onGenerateResetPlan: () -> Unit,
    onClearResetError: () -> Unit,
    onExitResetMode: () -> Unit
) {
    val lang = LocalAppLanguage.current
    val ui = ChecklistI18n.ui(lang)
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("reset_plan_banner"),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.errorContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.35f))
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.error.copy(alpha = 0.14f)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Warning,
                        contentDescription = ui.resetPlanActive,
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier
                            .padding(8.dp)
                            .size(20.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = ui.resetPlanActive,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${ui.resetSub} (-${penaltyPoints}%)",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onErrorContainer.copy(alpha = 0.85f)
                    )
                }
            }

            if (brokenAvoids.isNotEmpty()) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    brokenAvoids.forEach { item ->
                        val loc = ChecklistI18n.mustAvoid(item.id, item.title, item.modernExample, item.resetTip, lang)
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.72f)
                        ) {
                            Text(
                                text = loc.title,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.error,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }
                }
            }

            if (resetPlanSummary.isNotBlank()) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = resetPlanSummary,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (resetFocusItems.isNotEmpty()) {
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                            Text(
                                text = ui.priorityGuardrails,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.error,
                                fontWeight = FontWeight.SemiBold
                            )
                            resetFocusItems.forEach { step ->
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Shield,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.error,
                                        modifier = Modifier
                                            .padding(top = 2.dp)
                                            .size(15.dp)
                                    )
                                    Text(
                                        text = step,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (resetState is AiActionState.Loading) {
                CalmingLoadingCard(ui.buildingReset)
            }

            if (resetState is AiActionState.Error) {
                QuietErrorBanner(
                    message = resetState.message,
                    onDismiss = onClearResetError
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onGenerateResetPlan,
                    enabled = resetState !is AiActionState.Loading,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError
                    ),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("build_reset_plan_button")
                ) {
                    Icon(
                        imageVector = if (resetPlanSummary.isBlank()) Icons.Outlined.AutoAwesome else Icons.Outlined.Refresh,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = if (resetPlanSummary.isBlank()) ui.buildReset else ui.refreshReset,
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                if (brokenAvoids.size < DailyChecklistCatalog.MUST_AVOID_RESET_THRESHOLD) {
                    TextButton(
                        onClick = onExitResetMode,
                        modifier = Modifier.testTag("exit_reset_mode_button")
                    ) {
                        Text(
                            text = ui.exitReset,
                            color = MaterialTheme.colorScheme.onErrorContainer
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PrayerChecklistCard(
    prayers: List<PrayerCheckItem>,
    expandedId: String?,
    onToggleExpand: (String) -> Unit,
    onTogglePrayer: (String) -> Unit,
    onLearnMore: (PrayerCheckItem) -> Unit
) {
    val doneCount = prayers.count { it.done }
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("prayer_checklist_card"),
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(
            width = 1.dp,
            color = if (doneCount == prayers.size && prayers.isNotEmpty()) {
                MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
            } else {
                MaterialTheme.colorScheme.outlineVariant
            }
        )
    ) {
        Column(modifier = Modifier.padding(vertical = 8.dp)) {
            prayers.forEachIndexed { idx, prayer ->
                PrayerRow(
                    prayer = prayer,
                    expanded = expandedId == prayer.id,
                    onToggleExpand = { onToggleExpand(prayer.id) },
                    onToggleDone = { onTogglePrayer(prayer.id) },
                    onLearnMore = { onLearnMore(prayer) }
                )
                if (idx < prayers.lastIndex) {
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f)
                    )
                }
            }
        }
    }
}

@Composable
private fun PrayerRow(
    prayer: PrayerCheckItem,
    expanded: Boolean,
    onToggleExpand: () -> Unit,
    onToggleDone: () -> Unit,
    onLearnMore: () -> Unit
) {
    val lang = LocalAppLanguage.current
    val ui = ChecklistI18n.ui(lang)
    val loc = ChecklistI18n.prayer(prayer.id, prayer.name, prayer.windowLabel, prayer.modernTip, lang)
    val checkScale by animateFloatAsState(
        targetValue = if (prayer.done) 1.08f else 1f,
        animationSpec = spring(dampingRatio = 0.55f),
        label = "prayer_check_scale"
    )
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onToggleExpand)
            .padding(horizontal = 8.dp, vertical = 4.dp)
            .testTag("prayer_row_${prayer.id}")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .size(48.dp)
                    .clip(CircleShape)
                    .clickable(onClick = onToggleDone)
                    .testTag("prayer_check_${prayer.id}"),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (prayer.done) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                    contentDescription = if (prayer.done) "${loc.name} ${ui.prayed}" else loc.name,
                    tint = if (prayer.done) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                    modifier = Modifier
                        .size(26.dp)
                        .scale(checkScale)
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 6.dp)
            ) {
                Text(
                    text = loc.name,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = loc.windowLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Surface(
                shape = RoundedCornerShape(999.dp),
                color = if (prayer.done) {
                    MaterialTheme.colorScheme.primaryContainer
                } else {
                    MaterialTheme.colorScheme.surfaceContainerHigh
                }
            ) {
                Text(
                    text = if (prayer.done) ui.prayed else "+${DailyChecklistCatalog.PRAYER_REWARD_PCT}%",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (prayer.done) {
                        MaterialTheme.colorScheme.onPrimaryContainer
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }

            Icon(
                imageVector = if (expanded) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
                contentDescription = if (expanded) "Collapse" else "Expand",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .padding(horizontal = 6.dp)
                    .size(20.dp)
            )
        }

        AnimatedVisibility(visible = expanded) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 54.dp, end = 12.dp, bottom = 10.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                if (loc.modernTip.isNotBlank()) {
                    Text(
                        text = loc.modernTip,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (prayer.verseRef.isNotBlank()) {
                    VersePill(prayer.verseRef)
                }
                LearnMoreButton(
                    tag = "learn_more_${prayer.id}",
                    onClick = onLearnMore
                )
            }
        }
    }
}

@Composable
fun MustDoChecklistCard(
    item: ChecklistItem,
    expanded: Boolean,
    onToggleExpand: () -> Unit,
    onToggleDone: () -> Unit,
    onLearnMore: () -> Unit
) {
    val lang = LocalAppLanguage.current
    val ui = ChecklistI18n.ui(lang)
    val loc = ChecklistI18n.mustDo(item.id, item.title, item.modernExample, lang)
    val bgColor by animateColorAsState(
        targetValue = if (item.done) {
            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.36f)
        } else {
            MaterialTheme.colorScheme.surfaceContainerLowest
        },
        label = "must_do_bg"
    )
    val checkScale by animateFloatAsState(
        targetValue = if (item.done) 1.08f else 1f,
        animationSpec = spring(dampingRatio = 0.55f),
        label = "must_do_scale"
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onToggleExpand)
            .testTag("must_do_card_${item.id}"),
        shape = RoundedCornerShape(20.dp),
        color = bgColor,
        border = BorderStroke(
            width = 1.dp,
            color = if (item.done) {
                MaterialTheme.colorScheme.primary.copy(alpha = 0.38f)
            } else {
                MaterialTheme.colorScheme.outlineVariant
            }
        )
    ) {
        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .size(48.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onToggleDone)
                        .testTag("must_do_check_${item.id}"),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (item.done) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                        contentDescription = if (item.done) "${ui.done}: ${loc.title}" else loc.title,
                        tint = if (item.done) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                        modifier = Modifier
                            .size(26.dp)
                            .scale(checkScale)
                    )
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = loc.title,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.SemiBold
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        PillarChip(pillar = PillarType.fromKey(item.pillar))
                        Text(
                            text = if (item.done) ui.done else "+${DailyChecklistCatalog.MUST_DO_REWARD_PCT}%",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (item.done) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.tertiary
                            },
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                Icon(
                    imageVector = if (expanded) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .padding(end = 6.dp)
                        .size(20.dp)
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 54.dp, end = 10.dp, top = 6.dp, bottom = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (loc.modernExample.isNotBlank()) {
                        Text(
                            text = loc.modernExample,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (item.verseRef.isNotBlank()) {
                        VersePill(item.verseRef)
                    }
                    LearnMoreButton(
                        tag = "learn_more_${item.id}",
                        onClick = onLearnMore
                    )
                }
            }
        }
    }
}

@Composable
fun MustAvoidChecklistCard(
    item: ChecklistItem,
    expanded: Boolean,
    onToggleExpand: () -> Unit,
    onToggleBroken: () -> Unit,
    onLearnMore: () -> Unit
) {
    val lang = LocalAppLanguage.current
    val ui = ChecklistI18n.ui(lang)
    val loc = ChecklistI18n.mustAvoid(item.id, item.title, item.modernExample, item.resetTip, lang)
    val isBroken = item.done
    val bgColor by animateColorAsState(
        targetValue = if (isBroken) {
            MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.72f)
        } else {
            MaterialTheme.colorScheme.surfaceContainerLowest
        },
        label = "must_avoid_bg"
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onToggleExpand)
            .testTag("must_avoid_card_${item.id}"),
        shape = RoundedCornerShape(20.dp),
        color = bgColor,
        border = BorderStroke(
            width = 1.dp,
            color = if (isBroken) {
                MaterialTheme.colorScheme.error.copy(alpha = 0.55f)
            } else {
                MaterialTheme.colorScheme.outlineVariant
            }
        )
    ) {
        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .size(48.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onToggleBroken)
                        .testTag("must_avoid_check_${item.id}"),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isBroken) Icons.Filled.Warning else Icons.Outlined.WarningAmber,
                        contentDescription = if (isBroken) "${ui.clear}: ${loc.title}" else "${ui.slip}: ${loc.title}",
                        tint = if (isBroken) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.outline,
                        modifier = Modifier.size(25.dp)
                    )
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 6.dp, vertical = 4.dp),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = loc.title,
                            style = MaterialTheme.typography.titleSmall,
                            color = if (isBroken) {
                                MaterialTheme.colorScheme.onErrorContainer
                            } else {
                                MaterialTheme.colorScheme.onSurface
                            },
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(Modifier.width(6.dp))
                        Surface(
                            shape = RoundedCornerShape(999.dp),
                            color = if (isBroken) {
                                MaterialTheme.colorScheme.error
                            } else {
                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                            }
                        ) {
                            Text(
                                text = if (isBroken) {
                                    "${ui.slip} -${DailyChecklistCatalog.AVOID_SLIP_PENALTY_PCT}%"
                                } else {
                                    ui.clear
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isBroken) {
                                    MaterialTheme.colorScheme.onError
                                } else {
                                    MaterialTheme.colorScheme.onPrimaryContainer
                                },
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                            )
                        }
                    }

                    // Keep the collapsed row brief; full context shows cleanly when expanded
                }

                Icon(
                    imageVector = if (expanded) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .padding(top = 12.dp, end = 6.dp)
                        .size(20.dp)
                )
            }

            AnimatedVisibility(visible = expanded || isBroken) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 54.dp, end = 12.dp, top = 4.dp, bottom = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (loc.modernExample.isNotBlank()) {
                        Text(
                            text = loc.modernExample,
                            style = MaterialTheme.typography.bodySmall,
                            color = if (isBroken) {
                                MaterialTheme.colorScheme.onErrorContainer.copy(alpha = 0.9f)
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                    }
                    if (loc.resetTip.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.72f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Shield,
                                    contentDescription = null,
                                    tint = if (isBroken) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                                    modifier = Modifier
                                        .padding(top = 1.dp)
                                        .size(15.dp)
                                )
                                Text(
                                    text = "${ui.resetStep} ${loc.resetTip}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                    if (item.verseRef.isNotBlank()) {
                        VersePill(item.verseRef)
                    }
                    LearnMoreButton(
                        tag = "learn_more_${item.id}",
                        onClick = onLearnMore
                    )
                }
            }
        }
    }
}

@Composable
fun LearnMoreButton(
    tag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val label = LearnMoreI18n.ui(LocalAppLanguage.current).learnMore
    OutlinedButton(
        onClick = onClick,
        shape = RoundedCornerShape(999.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)),
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
        modifier = modifier
            .minimumInteractiveComponentSize()
            .testTag(tag)
    ) {
        Icon(
            imageVector = Icons.Outlined.MenuBook,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(15.dp)
        )
        Spacer(Modifier.width(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(Modifier.width(5.dp))
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(15.dp)
        )
    }
}

@Composable
fun VersePill(verseRef: String) {
    Surface(
        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.72f),
        shape = RoundedCornerShape(10.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.MenuBook,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = verseRef,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onTertiaryContainer,
                fontStyle = FontStyle.Italic
            )
        }
    }
}
