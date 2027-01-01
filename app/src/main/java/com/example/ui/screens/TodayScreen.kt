package com.example.ui.screens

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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.data.DailyChecklistCatalog
import com.example.data.DailyPlan
import com.example.data.EnergyLevel
import com.example.data.MicroTask
import com.example.data.PillarType
import com.example.data.UserProfile
import com.example.i18n.AppStrings
import com.example.i18n.ChecklistI18n
import com.example.i18n.LocalAppLanguage
import com.example.i18n.LocalAppStrings
import com.example.i18n.RamadanI18n
import com.example.i18n.RamadanUiStrings
import com.example.i18n.VerseSection
import com.example.ui.AiActionState
import com.example.ui.components.AnimatedCompletionRing
import com.example.ui.components.CalmingLoadingCard
import com.example.ui.components.MasterJourneyBar
import com.example.ui.components.MustAvoidChecklistCard
import com.example.ui.components.MustDoChecklistCard
import com.example.ui.components.PillarChip
import com.example.ui.components.PrayerChecklistCard
import com.example.ui.components.DykVerseCard
import com.example.ui.components.QuietErrorBanner
import com.example.ui.components.QuranicVerseBanner
import com.example.ui.components.RamadanChecklistItemCard
import com.example.ui.components.RamadanQuickToggleCard
import com.example.ui.components.RamadanVerseMiniBanner
import com.example.data.GuideCategory
import com.example.data.ItemGuide
import com.example.data.LearnMoreCatalog
import com.example.ui.components.LearnMoreButton
import com.example.ui.components.ResetPlanBanner
import com.example.ui.components.VersePill
import java.util.Calendar

private enum class ChecklistFilter(val tag: String) {
    ALL("filter_all"),
    PRAYERS("filter_prayers"),
    MUST_DO("filter_must_do"),
    MUST_AVOID("filter_must_avoid"),
    RAMADAN("filter_ramadan");

    fun label(strings: AppStrings, ramadanUi: RamadanUiStrings): String = when (this) {
        ALL -> strings.filterAll
        PRAYERS -> strings.filterPrayers
        MUST_DO -> strings.filterMustDo
        MUST_AVOID -> strings.filterAvoid
        RAMADAN -> ramadanUi.filterRamadan
    }
}

private fun greetingForHour(strings: AppStrings): String = when (Calendar.getInstance().get(Calendar.HOUR_OF_DAY)) {
    in 4..11 -> strings.greetMorning
    in 12..16 -> strings.greetAfternoon
    else -> strings.greetEvening
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun TodayScreen(
    profile: UserProfile,
    todayPlan: DailyPlan?,
    plansLoaded: Boolean,
    adaptState: AiActionState,
    resetState: AiActionState,
    onEnsureTodayPlan: () -> Unit,
    onTogglePrayer: (DailyPlan, String) -> Unit,
    onToggleMustDo: (DailyPlan, String) -> Unit,
    onToggleMustAvoid: (DailyPlan, String) -> Unit,
    onToggleRamadanMode: (Boolean) -> Unit,
    onToggleRamadanItem: (DailyPlan, String) -> Unit,
    onGenerateResetPlan: (DailyPlan) -> Unit,
    onClearResetError: () -> Unit,
    onExitResetMode: (DailyPlan) -> Unit,
    onToggleTask: (DailyPlan, String) -> Unit,
    onAdaptPlan: (DailyPlan, EnergyLevel) -> Unit,
    onClearAdaptError: () -> Unit,
    onOpenSettings: () -> Unit,
    onLearnMore: (ItemGuide) -> Unit
) {
    val lang = LocalAppLanguage.current
    val strings = LocalAppStrings.current
    val ui = ChecklistI18n.ui(lang)
    val ramadanUi = RamadanI18n.ui(lang)
    val haptic = LocalHapticFeedback.current
    var selectedFilter by remember { mutableStateOf(ChecklistFilter.ALL) }
    var expandedId by remember { mutableStateOf<String?>(null) }
    var showAdaptSheet by remember { mutableStateOf(false) }

    LaunchedEffect(profile.ramadanModeEnabled) {
        if (!profile.ramadanModeEnabled && selectedFilter == ChecklistFilter.RAMADAN) {
            selectedFilter = ChecklistFilter.ALL
        }
    }

    LaunchedEffect(plansLoaded, todayPlan?.dateKey) {
        if (plansLoaded && todayPlan == null) onEnsureTodayPlan()
    }

    val hydratedPlan = remember(todayPlan) {
        todayPlan?.let { DailyChecklistCatalog.ensureChecklist(it) }
    }
    val prayers = hydratedPlan?.prayers.orEmpty()
    val mustDos = hydratedPlan?.mustDos.orEmpty()
    val mustAvoids = hydratedPlan?.mustAvoids.orEmpty()
    val ramadanItems = hydratedPlan?.ramadanItems.orEmpty()
    val tasks = hydratedPlan?.tasks.orEmpty()
    val brokenAvoids = mustAvoids.filter { it.done }

    val score = remember(prayers, mustDos, mustAvoids) {
        DailyChecklistCatalog.calculateScore(prayers, mustDos, mustAvoids)
    }
    val showResetBanner = hydratedPlan != null && (
        hydratedPlan.resetModeActive ||
            score.needsReset ||
            profile.resetModeActive
        )
    val firstName = profile.displayName.substringBefore(' ').ifBlank { "Friend" }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Top Greeting & Master Journey Card
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(26.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    tonalElevation = 1.dp
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = greetingForHour(strings),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = "${strings.salamPrefix} $firstName",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                            IconButton(
                                onClick = onOpenSettings,
                                modifier = Modifier.testTag("open_settings_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Settings,
                                    contentDescription = strings.settingsTitle,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }

                        Spacer(Modifier.height(12.dp))

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            StatusPill(
                                icon = {
                                    Icon(
                                        imageVector = Icons.Outlined.LocalFireDepartment,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                label = "${profile.currentStreak} ${strings.streakSuffix}",
                                containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.8f),
                                contentColor = MaterialTheme.colorScheme.onSurface
                            )

                            StatusPill(
                                icon = {
                                    Icon(
                                        imageVector = Icons.Outlined.Shield,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.tertiary,
                                        modifier = Modifier.size(15.dp)
                                    )
                                },
                                label = "${profile.graceTokens} ${strings.graceSuffix}",
                                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                contentColor = MaterialTheme.colorScheme.onTertiaryContainer
                            )

                            if (profile.resetModeActive || hydratedPlan?.resetModeActive == true) {
                                StatusPill(
                                    icon = {
                                        Icon(
                                            imageVector = Icons.Filled.Warning,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.error,
                                            modifier = Modifier.size(15.dp)
                                        )
                                    },
                                    label = strings.resetActive,
                                    containerColor = MaterialTheme.colorScheme.errorContainer,
                                    contentColor = MaterialTheme.colorScheme.onErrorContainer
                                )
                            }

                            if (profile.totalPenalties > 0L) {
                                StatusPill(
                                    icon = {
                                        Icon(
                                            imageVector = Icons.Filled.Warning,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.error,
                                            modifier = Modifier.size(14.dp)
                                        )
                                    },
                                    label = "${profile.totalPenalties} ${ui.resetsLabel}",
                                    containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.72f),
                                    contentColor = MaterialTheme.colorScheme.error
                                )
                            }
                        }

                        Spacer(Modifier.height(16.dp))

                        MasterJourneyBar(percent = profile.journeyPercent.toInt())
                    }
                }
            }

            // Unified Daily Score Ring Card
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        AnimatedCompletionRing(
                            progress = (score.completionPercent / 100f).coerceIn(0f, 1f),
                            size = 112.dp,
                            strokeWidth = 10.dp
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "${score.completionPercent}%",
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = if (score.needsReset) {
                                        MaterialTheme.colorScheme.error
                                    } else {
                                        MaterialTheme.colorScheme.primary
                                    },
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (score.penaltyPoints > 0L) "-${score.penaltyPoints}% ${ui.penAbbr}" else strings.todayWord,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (score.penaltyPoints > 0L) {
                                        MaterialTheme.colorScheme.error
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    }
                                )
                            }
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = strings.dailyAccountability,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${strings.prayersWord} ${score.prayersDone}/${score.prayersTotal} • ${strings.mustDoWord} ${score.mustDosDone}/${score.mustDosTotal}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = if (score.avoidBrokenCount == 0) {
                                    "${ui.boundariesClear} ${score.avoidTotal}/${score.avoidTotal}"
                                } else {
                                    "${strings.slipsWord}: ${score.avoidBrokenCount} (${ui.resetAtLabel} ${DailyChecklistCatalog.MUST_AVOID_RESET_THRESHOLD})"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = if (score.avoidBrokenCount > 0) {
                                    MaterialTheme.colorScheme.error
                                } else {
                                    MaterialTheme.colorScheme.primary
                                },
                                fontWeight = FontWeight.Medium
                            )
                            FilledTonalButton(
                                onClick = { showAdaptSheet = true },
                                enabled = hydratedPlan != null && adaptState !is AiActionState.Loading,
                                shape = RoundedCornerShape(12.dp),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                                modifier = Modifier.testTag("adapt_plan_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Tune,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(ui.adaptFocus, style = MaterialTheme.typography.labelMedium)
                            }
                        }
                    }
                }
            }

            item {
                QuranicVerseBanner(section = VerseSection.TODAY)
            }

            item {
                RamadanQuickToggleCard(
                    enabled = profile.ramadanModeEnabled,
                    onToggle = {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onToggleRamadanMode(!profile.ramadanModeEnabled)
                    }
                )
            }

            if (showResetBanner && hydratedPlan != null) {
                item {
                    ResetPlanBanner(
                        brokenAvoids = brokenAvoids,
                        penaltyPoints = score.penaltyPoints,
                        resetPlanSummary = hydratedPlan.resetPlanSummary,
                        resetFocusItems = hydratedPlan.resetFocusItems,
                        resetState = resetState,
                        onGenerateResetPlan = { onGenerateResetPlan(hydratedPlan) },
                        onClearResetError = onClearResetError,
                        onExitResetMode = { onExitResetMode(hydratedPlan) }
                    )
                }
            }

            // Segmented Filter Chips for the unified daily checklist
            item {
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    ChecklistFilter.entries
                        .filter { it != ChecklistFilter.RAMADAN || profile.ramadanModeEnabled }
                        .forEach { filter ->
                            FilterChip(
                                selected = selectedFilter == filter,
                                onClick = { selectedFilter = filter },
                                label = { Text(filter.label(strings, ramadanUi)) },
                                modifier = Modifier.testTag(filter.tag)
                            )
                        }
                }
            }

            if (hydratedPlan == null) {
                item {
                    CalmingLoadingCard(ui.preparing)
                }
            } else {
                // 0. Ramadan Mode Checklist (Siyam, Quran & Zakat)
                if (
                    profile.ramadanModeEnabled &&
                    ramadanItems.isNotEmpty() &&
                    (selectedFilter == ChecklistFilter.ALL || selectedFilter == ChecklistFilter.RAMADAN)
                ) {
                    item {
                        ChecklistSectionHeader(
                            title = ramadanUi.sectionTitle,
                            subtitle = "${ramadanItems.count { it.done }}/${ramadanItems.size} ${ui.done}",
                            badge = "+${DailyChecklistCatalog.RAMADAN_ITEM_REWARD_PCT}% ${ui.each}"
                        )
                    }
                    item {
                        RamadanVerseMiniBanner()
                    }
                    items(items = ramadanItems, key = { "ramadan_${it.id}" }) { item ->
                        RamadanChecklistItemCard(
                            item = item,
                            expanded = expandedId == item.id,
                            onToggleExpand = { expandedId = if (expandedId == item.id) null else item.id },
                            onToggleDone = {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onToggleRamadanItem(hydratedPlan, item.id)
                            },
                            onLearnMore = {
                                onLearnMore(
                                    LearnMoreCatalog.getGuide(
                                        id = item.id,
                                        fallbackTitle = item.title,
                                        fallbackSummary = item.modernExample,
                                        fallbackVerseRef = item.verseRef,
                                        fallbackCategory = GuideCategory.RAMADAN_QURAN
                                    )
                                )
                            }
                        )
                    }
                }

                // 1. Mandatory Daily Prayers
                if (selectedFilter == ChecklistFilter.ALL || selectedFilter == ChecklistFilter.PRAYERS) {
                    item {
                        ChecklistSectionHeader(
                            title = ui.secPrayers,
                            subtitle = "${score.prayersDone}/${score.prayersTotal} ${ui.prayed}",
                            badge = "+${DailyChecklistCatalog.PRAYER_REWARD_PCT}% ${ui.each}"
                        )
                    }
                    item {
                        PrayerChecklistCard(
                            prayers = prayers,
                            expandedId = expandedId,
                            onToggleExpand = { id -> expandedId = if (expandedId == id) null else id },
                            onTogglePrayer = { prayerId ->
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onTogglePrayer(hydratedPlan, prayerId)
                            },
                            onLearnMore = { prayer ->
                                onLearnMore(
                                    LearnMoreCatalog.getGuide(
                                        id = prayer.id,
                                        fallbackTitle = prayer.name,
                                        fallbackSummary = prayer.modernTip,
                                        fallbackVerseRef = prayer.verseRef,
                                        fallbackCategory = GuideCategory.PRAYER
                                    )
                                )
                            }
                        )
                    }
                }

                // 2. Quranic Must-Avoid Checklist (check if broken)
                if (selectedFilter == ChecklistFilter.ALL || selectedFilter == ChecklistFilter.MUST_AVOID) {
                    item {
                        ChecklistSectionHeader(
                            title = ui.secAvoid,
                            subtitle = if (score.avoidBrokenCount == 0) {
                                ui.tapBoundary
                            } else {
                                "${score.avoidBrokenCount} • ${DailyChecklistCatalog.MUST_AVOID_RESET_THRESHOLD}+ ${ui.triggersReset}"
                            },
                            badge = "-${DailyChecklistCatalog.AVOID_SLIP_PENALTY_PCT}% ${ui.slip}",
                            isWarning = true
                        )
                    }
                    items(items = mustAvoids, key = { "avoid_${it.id}" }) { item ->
                        MustAvoidChecklistCard(
                            item = item,
                            expanded = expandedId == item.id,
                            onToggleExpand = { expandedId = if (expandedId == item.id) null else item.id },
                            onToggleBroken = {
                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                onToggleMustAvoid(hydratedPlan, item.id)
                            },
                            onLearnMore = {
                                onLearnMore(
                                    LearnMoreCatalog.getGuide(
                                        id = item.id,
                                        fallbackTitle = item.title,
                                        fallbackSummary = item.modernExample,
                                        fallbackVerseRef = item.verseRef,
                                        fallbackCategory = GuideCategory.MUST_AVOID
                                    )
                                )
                            }
                        )
                    }
                }

                // 3. Quranic Must-Do Obligations
                if (selectedFilter == ChecklistFilter.ALL || selectedFilter == ChecklistFilter.MUST_DO) {
                    item {
                        ChecklistSectionHeader(
                            title = ui.secMustDo,
                            subtitle = "${score.mustDosDone}/${score.mustDosTotal} ${ui.done}",
                            badge = "+${DailyChecklistCatalog.MUST_DO_REWARD_PCT}% ${ui.each}"
                        )
                    }
                    items(items = mustDos, key = { "do_${it.id}" }) { item ->
                        MustDoChecklistCard(
                            item = item,
                            expanded = expandedId == item.id,
                            onToggleExpand = { expandedId = if (expandedId == item.id) null else item.id },
                            onToggleDone = {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onToggleMustDo(hydratedPlan, item.id)
                            },
                            onLearnMore = {
                                onLearnMore(
                                    LearnMoreCatalog.getGuide(
                                        id = item.id,
                                        fallbackTitle = item.title,
                                        fallbackSummary = item.modernExample,
                                        fallbackVerseRef = item.verseRef,
                                        fallbackCategory = GuideCategory.MUST_DO
                                    )
                                )
                            }
                        )
                    }
                }

                // 4. Focused Reset / Daily Actions
                if (selectedFilter == ChecklistFilter.ALL && tasks.isNotEmpty()) {
                    if (adaptState is AiActionState.Loading) {
                        item {
                            CalmingLoadingCard(ui.adjusting)
                        }
                    }
                    if (adaptState is AiActionState.Error) {
                        item {
                            QuietErrorBanner(
                                message = adaptState.message,
                                onDismiss = onClearAdaptError
                            )
                        }
                    }
                    item {
                        ChecklistSectionHeader(
                            title = if (showResetBanner) ui.secRecovery else ui.secFocus,
                            subtitle = "${tasks.count { it.done }}/${tasks.size} ${ui.done}",
                            badge = "+2% ${ui.each}"
                        )
                    }
                    items(items = tasks, key = { "task_${it.id}" }) { task ->
                        FocusTaskCard(
                            task = task,
                            expanded = expandedId == task.id,
                            onToggleExpand = { expandedId = if (expandedId == task.id) null else task.id },
                            onToggleDone = {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onToggleTask(hydratedPlan, task.id)
                            },
                            onLearnMore = {
                                onLearnMore(
                                    LearnMoreCatalog.getGuide(
                                        id = task.id,
                                        fallbackTitle = task.title,
                                        fallbackSummary = task.takeaway,
                                        fallbackVerseRef = task.verseRef,
                                        fallbackCategory = GuideCategory.FOCUS
                                    )
                                )
                            }
                        )
                    }
                }
            }

            item {
                DykVerseCard()
            }

            item {
                Spacer(Modifier.height(14.dp))
            }
        }
    }

    if (showAdaptSheet && hydratedPlan != null) {
        val sheetState = rememberModalBottomSheetState()
        ModalBottomSheet(
            onDismissRequest = { showAdaptSheet = false },
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AutoAwesome,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = ui.adaptTitle,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Text(
                    text = ui.adaptSub,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                EnergyLevel.entries.forEach { level ->
                    val desc = when (level) {
                        EnergyLevel.LOW -> ui.lowDesc
                        EnergyLevel.STEADY -> ui.steadyDesc
                        EnergyLevel.ENERGIZED -> ui.energizedDesc
                    }
                    Surface(
                        onClick = {
                            showAdaptSheet = false
                            onAdaptPlan(hydratedPlan, level)
                        },
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(
                            1.dp,
                            if (hydratedPlan.energyLevel == level.name) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("adapt_energy_${level.name.lowercase()}")
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = when (level) {
                                    EnergyLevel.LOW -> strings.energyLow
                                    EnergyLevel.STEADY -> strings.energySteady
                                    EnergyLevel.ENERGIZED -> strings.energyEnergized
                                },
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = desc,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                Button(
                    onClick = { showAdaptSheet = false },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(ui.keepActions)
                }
            }
        }
    }
}

@Composable
private fun StatusPill(
    icon: @Composable () -> Unit,
    label: String,
    containerColor: androidx.compose.ui.graphics.Color,
    contentColor: androidx.compose.ui.graphics.Color
) {
    Surface(
        color = containerColor,
        shape = RoundedCornerShape(999.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            icon()
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = contentColor,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun ChecklistSectionHeader(
    title: String,
    subtitle: String,
    badge: String,
    isWarning: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = if (isWarning) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(Modifier.width(8.dp))
        Surface(
            shape = RoundedCornerShape(999.dp),
            color = if (isWarning) {
                MaterialTheme.colorScheme.errorContainer
            } else {
                MaterialTheme.colorScheme.tertiaryContainer
            }
        ) {
            Text(
                text = badge,
                style = MaterialTheme.typography.labelSmall,
                color = if (isWarning) {
                    MaterialTheme.colorScheme.onErrorContainer
                } else {
                    MaterialTheme.colorScheme.onTertiaryContainer
                },
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
            )
        }
    }
}

@Composable
private fun FocusTaskCard(
    task: MicroTask,
    expanded: Boolean,
    onToggleExpand: () -> Unit,
    onToggleDone: () -> Unit,
    onLearnMore: () -> Unit
) {
    val lang = LocalAppLanguage.current
    val loc = ChecklistI18n.task(task.id, task.title, task.takeaway, lang)
    val ui = ChecklistI18n.ui(lang)
    val pillar = PillarType.fromKey(task.pillar)
    val bgColor by animateColorAsState(
        targetValue = if (task.done) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
        else MaterialTheme.colorScheme.surfaceContainerLowest,
        label = "task_bg"
    )
    val checkScale by animateFloatAsState(
        targetValue = if (task.done) 1.08f else 1f,
        animationSpec = spring(dampingRatio = 0.55f),
        label = "check_scale"
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onToggleExpand)
            .testTag("task_card_${task.id}"),
        shape = RoundedCornerShape(20.dp),
        color = bgColor,
        border = BorderStroke(
            width = 1.dp,
            color = if (task.done) MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)
            else MaterialTheme.colorScheme.outlineVariant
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
                        .testTag("task_check_${task.id}"),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (task.done) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                        contentDescription = if (task.done) "${ui.done}: ${loc.title}" else loc.title,
                        tint = if (task.done) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.outline,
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
                        color = if (task.done) MaterialTheme.colorScheme.onSurfaceVariant
                        else MaterialTheme.colorScheme.onSurface,
                        textDecoration = if (task.done) TextDecoration.LineThrough else TextDecoration.None,
                        fontWeight = FontWeight.SemiBold
                    )
                    PillarChip(pillar = pillar)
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
                    if (loc.takeaway.isNotBlank()) {
                        Text(
                            text = loc.takeaway,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (task.verseRef.isNotBlank()) {
                        VersePill(task.verseRef)
                    }
                    LearnMoreButton(
                        tag = "learn_more_${task.id}",
                        onClick = onLearnMore
                    )
                }
            }
        }
    }
}
