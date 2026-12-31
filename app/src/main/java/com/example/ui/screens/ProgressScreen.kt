package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.DailyPlan
import com.example.data.DateKeys
import com.example.data.PatternInsight
import com.example.data.PillarType
import com.example.i18n.ChecklistI18n
import com.example.i18n.LocalAppLanguage
import com.example.i18n.LocalAppStrings
import com.example.i18n.VerseSection
import com.example.ui.AiActionState
import com.example.ui.components.QuietErrorBanner
import com.example.ui.components.QuranicVerseBanner
import com.example.ui.components.pillarColor

@Composable
fun ProgressScreen(
    plans: List<DailyPlan>,
    insights: List<PatternInsight>,
    insightState: AiActionState,
    onGenerateInsight: (Boolean) -> Unit,
    onClearInsightError: () -> Unit
) {
    val lang = LocalAppLanguage.current
    val strings = LocalAppStrings.current
    var isMonthly by remember { mutableStateOf(false) }
    val filteredPlans = remember(plans, isMonthly) {
        val sorted = plans.sortedBy { it.dateKey }
        if (isMonthly) sorted.takeLast(30) else sorted.takeLast(7)
    }

    val averagePct = remember(filteredPlans) {
        if (filteredPlans.isEmpty()) 0
        else filteredPlans.map { it.completionPercent.toInt() }.average().toInt()
    }

    val avgPrayers = remember(filteredPlans) {
        val withPrayers = filteredPlans.filter { it.prayers.isNotEmpty() }
        if (withPrayers.isEmpty()) "—"
        else String.format(java.util.Locale.US, "%.1f/5", withPrayers.map { p -> p.prayers.count { it.done } }.average())
    }

    val cleanBoundaryDays = remember(filteredPlans) {
        filteredPlans.count { p -> p.mustAvoids.isNotEmpty() && p.mustAvoids.none { it.done } }
    }

    val totalSlips = remember(filteredPlans) {
        filteredPlans.sumOf { p -> p.mustAvoids.count { it.done } }
    }

    val pillarStats = remember(filteredPlans) {
        PillarType.entries.map { pillar ->
            val relevantTasks = filteredPlans.flatMap { it.tasks }.filter { PillarType.fromKey(it.pillar) == pillar }
            val relevantMustDos = filteredPlans.flatMap { it.mustDos }.filter { PillarType.fromKey(it.pillar) == pillar }
            val total = relevantTasks.size + relevantMustDos.size
            val done = relevantTasks.count { it.done } + relevantMustDos.count { it.done }
            val pct = if (total == 0) 0f else done.toFloat() / total
            pillar to pct
        }
    }

    val activePeriodKey = if (isMonthly) "MONTHLY" else "WEEKLY"
    val activeInsight = insights.firstOrNull { it.period.equals(activePeriodKey, ignoreCase = true) }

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
                        text = strings.progressTitle,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = strings.progressSubtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
                QuranicVerseBanner(section = VerseSection.PROGRESS)
            }

            item {
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    SegmentedButton(
                        selected = !isMonthly,
                        onClick = { isMonthly = false },
                        shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                        modifier = Modifier.testTag("progress_weekly_tab")
                    ) {
                        Text(strings.weekly)
                    }
                    SegmentedButton(
                        selected = isMonthly,
                        onClick = { isMonthly = true },
                        shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                        modifier = Modifier.testTag("progress_monthly_tab")
                    ) {
                        Text(strings.monthly)
                    }
                }
            }

            // Summary KPI Strip
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        MetricTile(
                            title = "Average",
                            value = "$averagePct%",
                            modifier = Modifier.weight(1f)
                        )
                        MetricTile(
                            title = "Days Logged",
                            value = "${filteredPlans.size}",
                            modifier = Modifier.weight(1f)
                        )
                        MetricTile(
                            title = "Best Day",
                            value = "${filteredPlans.maxOfOrNull { it.completionPercent.toInt() } ?: 0}%",
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        MetricTile(
                            title = "Avg Prayers",
                            value = avgPrayers,
                            modifier = Modifier.weight(1f)
                        )
                        MetricTile(
                            title = "Clean Days",
                            value = "$cleanBoundaryDays",
                            modifier = Modifier.weight(1f)
                        )
                        MetricTile(
                            title = "Total Slips",
                            value = "$totalSlips",
                            isWarning = totalSlips > 0,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Trend Chart Card (Canvas Bar + Trend Line)
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = if (isMonthly) "Daily Completion (30-Day Window)" else "Daily Completion (Last 7 Days)",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(Modifier.height(16.dp))

                        if (filteredPlans.isEmpty()) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(160.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "Complete a task or load demo history in Settings to see trends.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        } else {
                            CompletionTrendChart(
                                plans = filteredPlans,
                                barColor = MaterialTheme.colorScheme.primaryContainer,
                                activeBarColor = MaterialTheme.colorScheme.primary,
                                lineColor = MaterialTheme.colorScheme.tertiary,
                                gridColor = MaterialTheme.colorScheme.outlineVariant
                            )
                            Spacer(Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                filteredPlans.forEachIndexed { idx, p ->
                                    val showLabel = !isMonthly || idx == 0 || idx == filteredPlans.lastIndex || idx % 4 == 0
                                    Text(
                                        text = if (showLabel) {
                                            if (isMonthly) DateKeys.dayNumber(p.dateKey) else DateKeys.shortLabel(p.dateKey)
                                        } else "",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 5-Pillar Horizontal Breakdown
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLowest,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = "5-Pillar Balance",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        pillarStats.forEach { (pillar, fraction) ->
                            val color = pillarColor(pillar)
                            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = ChecklistI18n.pillarShort(pillar.name, lang),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "${(fraction * 100).toInt()}%",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = color,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(10.dp)
                                        .clip(RoundedCornerShape(999.dp))
                                        .background(color.copy(alpha = 0.14f))
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth(fraction.coerceAtLeast(0.02f))
                                            .height(10.dp)
                                            .clip(RoundedCornerShape(999.dp))
                                            .background(color)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // AI Pattern Insight Card
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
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
                                text = "AI Pattern Insight",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        if (activeInsight != null) {
                            Text(
                                text = activeInsight.summary,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            InsightLine("Strengths", activeInsight.strengths)
                            InsightLine("Drop-off pattern", activeInsight.dropOffPattern)
                            InsightLine("Next week's focus", activeInsight.nextFocus)
                        } else {
                            Text(
                                text = "Tap below to analyze your recent logs for strengths, quiet dip patterns, and one clear focus.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        if (insightState is AiActionState.Error) {
                            QuietErrorBanner(
                                message = insightState.message,
                                onDismiss = onClearInsightError
                            )
                        }

                        Button(
                            onClick = { onGenerateInsight(isMonthly) },
                            enabled = insightState !is AiActionState.Loading,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("generate_insight_button")
                        ) {
                            if (insightState is AiActionState.Loading) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(18.dp),
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    strokeWidth = 2.dp
                                )
                                Spacer(Modifier.width(10.dp))
                                Text("Analyzing patterns...")
                            } else {
                                Text(
                                    text = if (activeInsight == null) "Generate ${if (isMonthly) "Monthly" else "Weekly"} Insight"
                                    else "Refresh Insight",
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun MetricTile(
    title: String,
    value: String,
    isWarning: Boolean = false,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = if (isWarning) {
            MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.6f)
        } else {
            MaterialTheme.colorScheme.surfaceContainerLowest
        },
        border = BorderStroke(
            1.dp,
            if (isWarning) MaterialTheme.colorScheme.error.copy(alpha = 0.3f)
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
                text = title,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun InsightLine(label: String, text: String) {
    if (text.isBlank()) return
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun CompletionTrendChart(
    plans: List<DailyPlan>,
    barColor: Color,
    activeBarColor: Color,
    lineColor: Color,
    gridColor: Color
) {
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(170.dp)
    ) {
        val w = size.width
        val h = size.height
        val topPad = 12.dp.toPx()
        val bottomPad = 6.dp.toPx()
        val chartH = h - topPad - bottomPad

        // Subtle horizontal guide lines
        listOf(0f, 0.5f, 1f).forEach { fraction ->
            val y = topPad + chartH * (1f - fraction)
            drawLine(
                color = gridColor.copy(alpha = 0.6f),
                start = Offset(0f, y),
                end = Offset(w, y),
                strokeWidth = 1.dp.toPx()
            )
        }

        val count = plans.size.coerceAtLeast(1)
        val slotW = w / count
        val barW = (slotW * 0.56f).coerceIn(8.dp.toPx(), 28.dp.toPx())
        val points = mutableListOf<Offset>()

        plans.forEachIndexed { idx, plan ->
            val pct = (plan.completionPercent.coerceIn(0L, 100L)) / 100f
            val barH = (chartH * pct).coerceAtLeast(4.dp.toPx())
            val centerX = idx * slotW + slotW / 2f
            val topY = topPad + chartH - barH

            drawRoundRect(
                color = if (pct >= 0.8f) activeBarColor else barColor,
                topLeft = Offset(centerX - barW / 2f, topY),
                size = Size(barW, barH),
                cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
            )
            points.add(Offset(centerX, topY))
        }

        if (points.size >= 2) {
            val path = Path().apply {
                moveTo(points.first().x, points.first().y)
                for (i in 1 until points.size) {
                    lineTo(points[i].x, points[i].y)
                }
            }
            drawPath(
                path = path,
                color = lineColor,
                style = Stroke(width = 2.5.dp.toPx(), cap = StrokeCap.Round)
            )
            points.forEach { pt ->
                drawCircle(color = lineColor, radius = 4.dp.toPx(), center = pt)
            }
        }
    }
}
