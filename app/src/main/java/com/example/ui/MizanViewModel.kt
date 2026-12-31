package com.example.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AdvisorMessage
import com.example.data.DailyChecklistCatalog
import com.example.data.DailyPlan
import com.example.data.DateKeys
import com.example.data.DemoDataGenerator
import com.example.data.EnergyLevel
import com.example.data.EodAudit
import com.example.data.EodBreakdown
import com.example.data.MicroTask
import com.example.data.MizanAiService
import com.example.data.MizanRepository
import com.example.data.PatternInsight
import com.example.data.PillarScores
import com.example.data.PillarType
import com.example.data.ResourceState
import com.example.data.UserProfile
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private const val TAG = "MizanViewModel"
private const val STOP_TIMEOUT_MS = 5000L

sealed interface AiActionState {
    data object Idle : AiActionState
    data object Loading : AiActionState
    data class Error(val message: String) : AiActionState
}

class MizanViewModel(
    private val repository: MizanRepository,
    private val aiService: MizanAiService,
    val currentUserId: String,
    private val initialDisplayName: String
) : ViewModel() {

    private fun <T> Flow<T>.unwrapFirestoreState(fallbackMessage: String): Flow<ResourceState<T>> =
        map<T, ResourceState<T>> { ResourceState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, fallbackMessage, rootError)
                emit(ResourceState.Error(rootError.message ?: fallbackMessage))
            }

    val profileState: StateFlow<ResourceState<UserProfile?>> =
        repository.observeProfile(currentUserId)
            .unwrapFirestoreState("Unable to load your profile.")
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), ResourceState.Loading)

    val plansState: StateFlow<ResourceState<List<DailyPlan>>> =
        repository.observePlans(currentUserId)
            .unwrapFirestoreState("Unable to load daily plans.")
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), ResourceState.Loading)

    val auditsState: StateFlow<ResourceState<List<EodAudit>>> =
        repository.observeAudits(currentUserId)
            .unwrapFirestoreState("Unable to load daily audits.")
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), ResourceState.Loading)

    val messagesState: StateFlow<ResourceState<List<AdvisorMessage>>> =
        repository.observeMessages(currentUserId)
            .unwrapFirestoreState("Unable to load advisor messages.")
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), ResourceState.Loading)

    val insightsState: StateFlow<ResourceState<List<PatternInsight>>> =
        repository.observeInsights(currentUserId)
            .unwrapFirestoreState("Unable to load pattern insights.")
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), ResourceState.Loading)

    private val _onboardingAiState = MutableStateFlow<AiActionState>(AiActionState.Idle)
    val onboardingAiState: StateFlow<AiActionState> = _onboardingAiState.asStateFlow()

    private val _adaptPlanState = MutableStateFlow<AiActionState>(AiActionState.Idle)
    val adaptPlanState: StateFlow<AiActionState> = _adaptPlanState.asStateFlow()

    private val _resetPlanState = MutableStateFlow<AiActionState>(AiActionState.Idle)
    val resetPlanState: StateFlow<AiActionState> = _resetPlanState.asStateFlow()

    private val _eodAiState = MutableStateFlow<AiActionState>(AiActionState.Idle)
    val eodAiState: StateFlow<AiActionState> = _eodAiState.asStateFlow()

    private val _pendingEodBreakdown = MutableStateFlow<EodBreakdown?>(null)
    val pendingEodBreakdown: StateFlow<EodBreakdown?> = _pendingEodBreakdown.asStateFlow()

    private val _insightAiState = MutableStateFlow<AiActionState>(AiActionState.Idle)
    val insightAiState: StateFlow<AiActionState> = _insightAiState.asStateFlow()

    private val _advisorAiState = MutableStateFlow<AiActionState>(AiActionState.Idle)
    val advisorAiState: StateFlow<AiActionState> = _advisorAiState.asStateFlow()

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    private val _isSettingsBusy = MutableStateFlow(false)
    val isSettingsBusy: StateFlow<Boolean> = _isSettingsBusy.asStateFlow()

    private var isEnsuringTodayPlan = false

    init {
        viewModelScope.launch {
            repository.ensureUserInitialized(initialDisplayName).onFailure { err ->
                _snackbarMessage.value = "Could not prepare your workspace: ${err.localizedMessage ?: "error"}"
            }
        }
    }

    fun consumeSnackbar() {
        _snackbarMessage.value = null
    }

    fun clearOnboardingError() {
        _onboardingAiState.value = AiActionState.Idle
    }

    fun clearAdaptError() {
        _adaptPlanState.value = AiActionState.Idle
    }

    fun clearResetError() {
        _resetPlanState.value = AiActionState.Idle
    }

    fun clearEodError() {
        _eodAiState.value = AiActionState.Idle
    }

    fun clearInsightError() {
        _insightAiState.value = AiActionState.Idle
    }

    fun clearAdvisorError() {
        _advisorAiState.value = AiActionState.Idle
    }

    fun completeOnboarding(pillars: PillarScores, useAi: Boolean = true) {
        viewModelScope.launch {
            _onboardingAiState.value = AiActionState.Loading
            try {
                val tasks = if (useAi) {
                    aiService.generateDailyTasks(pillars, EnergyLevel.STEADY)
                } else {
                    DemoDataGenerator.starterTasksForToday(pillars)
                }
                repository.completeOnboarding(pillars, tasks)
                    .onSuccess {
                        _onboardingAiState.value = AiActionState.Idle
                        _snackbarMessage.value = "Your personalized day is ready."
                    }
                    .onFailure { err ->
                        _onboardingAiState.value = AiActionState.Error(
                            err.localizedMessage ?: "Failed to save your baseline."
                        )
                    }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Onboarding AI timed out", e)
                _onboardingAiState.value = AiActionState.Error(
                    "The coach took too long to respond. Try again or start with gentle starter habits."
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Onboarding AI failed (${aiService.causeSummary(e)})", e)
                _onboardingAiState.value = AiActionState.Error(
                    aiService.describeError(e)
                )
            }
        }
    }

    fun ensureTodayPlanExists(pillars: PillarScores) {
        val plansSnapshot = plansState.value as? ResourceState.Success ?: return
        val today = DateKeys.todayKey()
        if (plansSnapshot.data.any { it.dateKey == today } || isEnsuringTodayPlan) return
        isEnsuringTodayPlan = true
        viewModelScope.launch {
            try {
                repository.ensureDailyPlanIfMissing(
                    today,
                    DemoDataGenerator.starterTasksForToday(pillars),
                    EnergyLevel.STEADY
                )
            } finally {
                isEnsuringTodayPlan = false
            }
        }
    }

    fun toggleTask(plan: DailyPlan, taskId: String) {
        val target = plan.tasks.firstOrNull { it.id == taskId } ?: return
        val newDone = !target.done
        val updatedTasks = plan.tasks.map { if (it.id == taskId) it.copy(done = newDone) else it }
        val delta = if (newDone) 2L else -2L
        val badgesToCheck = mutableListOf<String>()
        if (newDone) {
            badgesToCheck.add("first_spark")
            val allPlans = (plansState.value as? ResourceState.Success)?.data.orEmpty()
            val speechDone = allPlans.sumOf { p ->
                p.tasks.count { it.done && PillarType.fromKey(it.pillar) == PillarType.SPEECH }
            } + if (PillarType.fromKey(target.pillar) == PillarType.SPEECH) 1 else 0
            val financeDone = allPlans.sumOf { p ->
                p.tasks.count { it.done && PillarType.fromKey(it.pillar) == PillarType.FINANCE }
            } + if (PillarType.fromKey(target.pillar) == PillarType.FINANCE) 1 else 0
            if (speechDone >= 5) badgesToCheck.add("calm_communicator")
            if (financeDone >= 5) badgesToCheck.add("clean_steward")
        }
        viewModelScope.launch {
            val energy = EnergyLevel.fromRaw(plan.energyLevel)
            repository.saveDailyPlan(plan.dateKey, updatedTasks, energy, demoSeeded = false)
                .onSuccess {
                    repository.advanceJourney(deltaPercent = delta, newBadges = badgesToCheck)
                    if (newDone) {
                        val allDone = updatedTasks.isNotEmpty() && updatedTasks.all { it.done }
                        _snackbarMessage.value = if (allDone) {
                            "Every micro-action complete today. +2% Master Journey."
                        } else {
                            "Gentle win logged. +2% Master Journey."
                        }
                    }
                }
                .onFailure { err ->
                    _snackbarMessage.value = "Could not save task: ${err.localizedMessage ?: "error"}"
                }
        }
    }

    fun togglePrayer(plan: DailyPlan, prayerId: String) {
        val hydrated = DailyChecklistCatalog.ensureChecklist(plan)
        val target = hydrated.prayers.firstOrNull { it.id == prayerId } ?: return
        val newDone = !target.done
        val updatedPrayers = hydrated.prayers.map {
            if (it.id == prayerId) it.copy(done = newDone) else it
        }
        val delta = if (newDone) DailyChecklistCatalog.PRAYER_REWARD_PCT else -DailyChecklistCatalog.PRAYER_REWARD_PCT
        val allPrayersDone = updatedPrayers.all { it.done }
        val badges = if (newDone && allPrayersDone) listOf("first_spark", "all_five_prayers")
        else if (newDone) listOf("first_spark")
        else emptyList()
        viewModelScope.launch {
            repository.saveChecklistUpdate(
                dateKey = plan.dateKey,
                prayers = updatedPrayers,
                mustDos = hydrated.mustDos,
                mustAvoids = hydrated.mustAvoids,
                journeyDelta = delta,
                newBadges = badges
            ).onSuccess {
                if (newDone) {
                    _snackbarMessage.value = if (allPrayersDone) {
                        "All 5 mandatory prayers complete today. +${delta}% Journey."
                    } else {
                        "${target.name} logged. +${delta}% Journey."
                    }
                }
            }.onFailure { err ->
                _snackbarMessage.value = "Could not update prayer: ${err.localizedMessage ?: "error"}"
            }
        }
    }

    fun toggleMustDo(plan: DailyPlan, itemId: String) {
        val hydrated = DailyChecklistCatalog.ensureChecklist(plan)
        val target = hydrated.mustDos.firstOrNull { it.id == itemId } ?: return
        val newDone = !target.done
        val updatedMustDos = hydrated.mustDos.map {
            if (it.id == itemId) it.copy(done = newDone) else it
        }
        val delta = if (newDone) DailyChecklistCatalog.MUST_DO_REWARD_PCT else -DailyChecklistCatalog.MUST_DO_REWARD_PCT
        val badges = mutableListOf<String>()
        if (newDone) {
            badges.add("first_spark")
            when (PillarType.fromKey(target.pillar)) {
                PillarType.SPEECH -> badges.add("calm_communicator")
                PillarType.FINANCE -> badges.add("clean_steward")
                else -> Unit
            }
        }
        viewModelScope.launch {
            repository.saveChecklistUpdate(
                dateKey = plan.dateKey,
                prayers = hydrated.prayers,
                mustDos = updatedMustDos,
                mustAvoids = hydrated.mustAvoids,
                journeyDelta = delta,
                newBadges = badges
            ).onSuccess {
                if (newDone) {
                    _snackbarMessage.value = "Must-Do logged. +${delta}% Journey."
                }
            }.onFailure { err ->
                _snackbarMessage.value = "Could not update obligation: ${err.localizedMessage ?: "error"}"
            }
        }
    }

    fun toggleMustAvoid(plan: DailyPlan, itemId: String) {
        val hydrated = DailyChecklistCatalog.ensureChecklist(plan)
        val target = hydrated.mustAvoids.firstOrNull { it.id == itemId } ?: return
        val newBroken = !target.done
        val updatedAvoids = hydrated.mustAvoids.map {
            if (it.id == itemId) it.copy(done = newBroken) else it
        }
        val delta = if (newBroken) {
            -DailyChecklistCatalog.AVOID_SLIP_PENALTY_PCT
        } else {
            DailyChecklistCatalog.AVOID_SLIP_PENALTY_PCT
        }
        viewModelScope.launch {
            repository.saveChecklistUpdate(
                dateKey = plan.dateKey,
                prayers = hydrated.prayers,
                mustDos = hydrated.mustDos,
                mustAvoids = updatedAvoids,
                journeyDelta = delta
            ).onSuccess { res ->
                _snackbarMessage.value = when {
                    res.resetTriggeredNow ->
                        "3+ Must-Avoids crossed: -${DailyChecklistCatalog.RESET_TRIGGER_EXTRA_PENALTY_PCT}% setback, streak reset & Reset Plan active."
                    newBroken ->
                        "Must-Avoid slip logged (-${DailyChecklistCatalog.AVOID_SLIP_PENALTY_PCT}% Journey)."
                    else ->
                        "Entry removed (+${DailyChecklistCatalog.AVOID_SLIP_PENALTY_PCT}% restored)."
                }
            }.onFailure { err ->
                _snackbarMessage.value = "Could not update boundary check: ${err.localizedMessage ?: "error"}"
            }
        }
    }

    fun generateResetPlan(plan: DailyPlan) {
        val hydrated = DailyChecklistCatalog.ensureChecklist(plan)
        val brokenAvoids = hydrated.mustAvoids.filter { it.done }
        val missedPrayers = hydrated.prayers.filter { !it.done }
        val missedMustDos = hydrated.mustDos.filter { !it.done }
        viewModelScope.launch {
            _resetPlanState.value = AiActionState.Loading
            try {
                val result = aiService.generateResetPlan(brokenAvoids, missedPrayers, missedMustDos)
                repository.saveResetPlan(
                    dateKey = plan.dateKey,
                    summary = result.summary,
                    focusSteps = result.focusSteps,
                    replacementTasks = result.replacementTasks
                ).onSuccess {
                    _resetPlanState.value = AiActionState.Idle
                    _snackbarMessage.value = "Reset Plan ready. Focus on your top boundaries today."
                }.onFailure { err ->
                    _resetPlanState.value = AiActionState.Error(
                        err.localizedMessage ?: "Could not save Reset Plan."
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Reset plan timed out", e)
                _resetPlanState.value = AiActionState.Error("Reset Plan timed out. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Reset plan failed (${aiService.causeSummary(e)})", e)
                _resetPlanState.value = AiActionState.Error(aiService.describeError(e))
            }
        }
    }

    fun exitResetMode(plan: DailyPlan) {
        viewModelScope.launch {
            repository.clearResetMode(plan.dateKey)
                .onSuccess {
                    _snackbarMessage.value = "Reset Mode cleared. Stay steady on your checklist."
                }
                .onFailure { err ->
                    _snackbarMessage.value = "Could not clear Reset Mode: ${err.localizedMessage ?: "error"}"
                }
        }
    }

    fun adaptTodayPlan(plan: DailyPlan, energy: EnergyLevel) {
        viewModelScope.launch {
            val completed = plan.tasks.filter { it.done }
            val remaining = plan.tasks.filter { !it.done }
            if (remaining.isEmpty()) {
                _snackbarMessage.value = "All tasks are already complete today."
                return@launch
            }
            _adaptPlanState.value = AiActionState.Loading
            try {
                val adapted = aiService.adaptRemainingTasks(completed, remaining, energy)
                val merged = (completed + adapted).take(5)
                repository.saveDailyPlan(plan.dateKey, merged, energy, demoSeeded = false)
                    .onSuccess {
                        _adaptPlanState.value = AiActionState.Idle
                        _snackbarMessage.value = "Plan adapted for ${energy.label.lowercase()} energy."
                    }
                    .onFailure { err ->
                        _adaptPlanState.value = AiActionState.Error(
                            err.localizedMessage ?: "Could not save adapted plan."
                        )
                    }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Adapt plan timed out", e)
                _adaptPlanState.value = AiActionState.Error("Adaptation timed out. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Adapt plan failed (${aiService.causeSummary(e)})", e)
                _adaptPlanState.value = AiActionState.Error(
                    aiService.describeError(e)
                )
            }
        }
    }

    fun analyzeTodayEod(plan: DailyPlan?, mood: EnergyLevel, reflection: String) {
        viewModelScope.launch {
            val hydrated = plan?.let { DailyChecklistCatalog.ensureChecklist(it) }
            val completed = hydrated?.tasks?.filter { it.done }.orEmpty()
            val missed = hydrated?.tasks?.filter { !it.done }.orEmpty()
            val prayersDone = hydrated?.prayers?.count { it.done } ?: 0
            val prayersTotal = hydrated?.prayers?.size ?: 5
            val mustDosDone = hydrated?.mustDos?.count { it.done } ?: 0
            val mustDosTotal = hydrated?.mustDos?.size ?: 10
            val brokenAvoids = hydrated?.mustAvoids?.filter { it.done }.orEmpty()
            _eodAiState.value = AiActionState.Loading
            try {
                val breakdown = aiService.analyzeDay(
                    completed = completed,
                    missed = missed,
                    mood = mood,
                    reflection = reflection,
                    prayersDone = prayersDone,
                    prayersTotal = prayersTotal,
                    mustDosDone = mustDosDone,
                    mustDosTotal = mustDosTotal,
                    brokenAvoids = brokenAvoids
                )
                _pendingEodBreakdown.value = breakdown
                _eodAiState.value = AiActionState.Idle
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "EOD analysis timed out", e)
                _eodAiState.value = AiActionState.Error("Analysis timed out. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "EOD analysis failed (${aiService.causeSummary(e)})", e)
                _eodAiState.value = AiActionState.Error(
                    aiService.describeError(e)
                )
            }
        }
    }

    fun saveEodAudit(
        plan: DailyPlan?,
        mood: EnergyLevel,
        reflection: String,
        breakdown: EodBreakdown,
        alreadyAuditedToday: Boolean
    ) {
        val today = DateKeys.todayKey()
        val hydrated = plan?.let { DailyChecklistCatalog.ensureChecklist(it) }
        val completed = hydrated?.tasks?.count { it.done } ?: 0
        val missed = hydrated?.tasks?.count { !it.done } ?: 0
        val prayersDone = hydrated?.prayers?.count { it.done } ?: 0
        val prayersTotal = hydrated?.prayers?.size ?: 5
        val mustDosDone = hydrated?.mustDos?.count { it.done } ?: 0
        val mustDosTotal = hydrated?.mustDos?.size ?: 10
        val brokenAvoidCount = hydrated?.mustAvoids?.count { it.done } ?: 0
        val penaltyApplied = hydrated?.resetPenaltyApplied == true ||
            brokenAvoidCount >= DailyChecklistCatalog.MUST_AVOID_RESET_THRESHOLD
        val pct = hydrated?.completionPercent ?: 0L
        val audit = EodAudit(
            userId = currentUserId,
            dateKey = today,
            mood = mood.name,
            reflection = reflection.trim().take(500),
            completedCount = completed.toLong(),
            missedCount = missed.toLong(),
            completionPercent = pct,
            whatNailed = breakdown.whatNailed,
            whatSlipped = breakdown.whatSlipped,
            tomorrowTweak = breakdown.tomorrowTweak,
            demoSeeded = false,
            prayersDoneCount = prayersDone.toLong(),
            prayersTotal = prayersTotal.toLong(),
            mustDosDoneCount = mustDosDone.toLong(),
            mustDosTotal = mustDosTotal.toLong(),
            mustAvoidBrokenCount = brokenAvoidCount.toLong(),
            penaltyApplied = penaltyApplied
        )
        viewModelScope.launch {
            repository.saveEodAudit(audit)
                .onSuccess {
                    if (!alreadyAuditedToday) {
                        val earnedBadges = mutableListOf("honest_auditor")
                        if (brokenAvoidCount == 0 && hydrated != null) {
                            earnedBadges.add("boundary_keeper")
                        }
                        if (prayersDone == prayersTotal && prayersTotal > 0) {
                            earnedBadges.add("all_five_prayers")
                        }
                        repository.advanceJourney(
                            deltaPercent = if (penaltyApplied) 0L else 4L,
                            newBadges = earnedBadges,
                            incrementStreak = !penaltyApplied
                        )
                        _snackbarMessage.value = if (penaltyApplied) {
                            "Audit saved. Focus on tomorrow's Reset Plan."
                        } else {
                            "Audit saved. +4% Master Journey."
                        }
                    } else {
                        _snackbarMessage.value = "Today's audit updated."
                    }
                    _pendingEodBreakdown.value = null
                }
                .onFailure { err ->
                    _snackbarMessage.value = "Could not save audit: ${err.localizedMessage ?: "error"}"
                }
        }
    }

    fun generatePatternInsight(isMonthly: Boolean) {
        val period = if (isMonthly) "MONTHLY" else "WEEKLY"
        val plans = (plansState.value as? ResourceState.Success)?.data.orEmpty()
        val audits = (auditsState.value as? ResourceState.Success)?.data.orEmpty()
        viewModelScope.launch {
            _insightAiState.value = AiActionState.Loading
            try {
                val filteredPlans = if (isMonthly) plans.takeLast(30) else plans.takeLast(7)
                val filteredAudits = if (isMonthly) audits.takeLast(30) else audits.takeLast(7)
                val insight = aiService.analyzeProgress(period, filteredPlans, filteredAudits)
                repository.saveInsight(period, insight)
                    .onSuccess {
                        _insightAiState.value = AiActionState.Idle
                    }
                    .onFailure { err ->
                        _insightAiState.value = AiActionState.Error(
                            err.localizedMessage ?: "Could not save pattern insight."
                        )
                    }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Pattern insight timed out", e)
                _insightAiState.value = AiActionState.Error("Insight generation timed out. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Pattern insight failed (${aiService.causeSummary(e)})", e)
                _insightAiState.value = AiActionState.Error(
                    aiService.describeError(e)
                )
            }
        }
    }

    fun sendAdvisorQuestion(question: String, languageName: String = "English") {
        val trimmed = question.trim()
        if (trimmed.isEmpty() || _advisorAiState.value is AiActionState.Loading) return
        val history = (messagesState.value as? ResourceState.Success)?.data.orEmpty()
        viewModelScope.launch {
            _advisorAiState.value = AiActionState.Loading
            val saveUser = repository.saveAdvisorMessage("user", trimmed, "")
            if (saveUser.isFailure) {
                _advisorAiState.value = AiActionState.Error("Could not send your message.")
                return@launch
            }
            try {
                val reply = aiService.askAdvisor(history, trimmed, languageName)
                repository.saveAdvisorMessage("model", reply.text, reply.verseRef)
                    .onSuccess { _advisorAiState.value = AiActionState.Idle }
                    .onFailure { err ->
                        _advisorAiState.value = AiActionState.Error(
                            err.localizedMessage ?: "Could not save reply."
                        )
                    }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Advisor timed out", e)
                _advisorAiState.value = AiActionState.Error("Elwazn timed out. Please try asking again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Advisor call failed (${aiService.causeSummary(e)})", e)
                _advisorAiState.value = AiActionState.Error(
                    aiService.describeError(e)
                )
            }
        }
    }

    fun clearAdvisorChat() {
        viewModelScope.launch {
            repository.clearAdvisorHistory()
                .onSuccess { _snackbarMessage.value = "Conversation cleared." }
                .onFailure { _snackbarMessage.value = "Could not clear conversation." }
        }
    }

    fun selectTheme(themeId: String) {
        viewModelScope.launch {
            repository.selectTheme(themeId)
                .onSuccess { _snackbarMessage.value = "Theme updated." }
                .onFailure { _snackbarMessage.value = "Could not update theme." }
        }
    }

    fun toggleDemoData(enable: Boolean) {
        viewModelScope.launch {
            _isSettingsBusy.value = true
            repository.toggleDemoHistory(enable)
                .onSuccess {
                    _snackbarMessage.value = if (enable) {
                        "14-day demo history restored."
                    } else {
                        "Demo history cleared. Your own days remain."
                    }
                }
                .onFailure { err ->
                    _snackbarMessage.value = "Could not update demo data: ${err.localizedMessage ?: "error"}"
                }
            _isSettingsBusy.value = false
        }
    }

    fun toggleRamadanMode(enabled: Boolean) {
        viewModelScope.launch {
            repository.setRamadanMode(enabled)
                .onSuccess {
                    _snackbarMessage.value = if (enabled) {
                        "Ramadan Mode enabled — Siyam, Zakat & Quranic checklist active."
                    } else {
                        "Ramadan Mode turned off."
                    }
                }
                .onFailure { err ->
                    _snackbarMessage.value = "Could not update Ramadan Mode: ${err.localizedMessage ?: "error"}"
                }
        }
    }

    fun toggleRamadanItem(plan: DailyPlan, itemId: String) {
        val hydrated = DailyChecklistCatalog.ensureChecklist(plan)
        val target = hydrated.ramadanItems.firstOrNull { it.id == itemId } ?: return
        val newDone = !target.done
        val updated = hydrated.ramadanItems.map {
            if (it.id == itemId) it.copy(done = newDone) else it
        }
        val delta = if (newDone) DailyChecklistCatalog.RAMADAN_ITEM_REWARD_PCT else -DailyChecklistCatalog.RAMADAN_ITEM_REWARD_PCT
        viewModelScope.launch {
            repository.saveRamadanChecklistUpdate(plan.dateKey, updated, delta)
                .onSuccess {
                    if (newDone) {
                        _snackbarMessage.value = "Ramadan deed logged. +${DailyChecklistCatalog.RAMADAN_ITEM_REWARD_PCT}% Journey."
                    }
                }
                .onFailure { err ->
                    _snackbarMessage.value = "Could not update Ramadan item: ${err.localizedMessage ?: "error"}"
                }
        }
    }
}
