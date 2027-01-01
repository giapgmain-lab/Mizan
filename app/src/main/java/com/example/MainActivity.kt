package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.WorkspacePremium
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.auth.signOutUser
import com.example.core.configureAppCheck
import com.example.data.DateKeys
import com.example.data.MizanAiService
import com.example.data.MizanRepository
import com.example.data.ResourceState
import com.example.data.UserProfile
import com.example.i18n.AppLanguage
import com.example.i18n.AppStrings
import com.example.i18n.AppTranslations
import com.example.i18n.LanguagePrefs
import com.example.i18n.LocalAppLanguage
import com.example.i18n.LocalAppStrings
import com.example.notifications.DailySummaryReport
import com.example.notifications.NotificationPrefs
import com.example.notifications.PrayerNotificationManager
import com.example.ui.MizanViewModel
import com.example.ui.components.CalmingLoadingCard
import com.example.ui.components.QuietErrorBanner
import com.example.data.ItemGuide
import com.example.ui.screens.AdvisorScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.EodAuditScreen
import com.example.ui.screens.LearnMoreScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.RewardsScreen
import com.example.ui.screens.SettingsBottomSheet
import com.example.ui.screens.TodayScreen
import com.example.ui.theme.MizanTheme
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore

private enum class MizanTab(
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
) {
    TODAY(Icons.Filled.Home, Icons.Outlined.Home, "tab_today"),
    AUDIT(Icons.Filled.CheckCircle, Icons.Outlined.CheckCircle, "tab_audit"),
    PROGRESS(Icons.Filled.BarChart, Icons.Outlined.BarChart, "tab_progress"),
    REWARDS(Icons.Filled.WorkspacePremium, Icons.Outlined.WorkspacePremium, "tab_rewards"),
    ADVISOR(Icons.Filled.Forum, Icons.Outlined.Forum, "tab_advisor");

    fun label(strings: AppStrings): String = when (this) {
        TODAY -> strings.tabToday
        AUDIT -> strings.tabAudit
        PROGRESS -> strings.tabProgress
        REWARDS -> strings.tabRewards
        ADVISOR -> strings.tabAdvisor
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Configure App Check with launch intent before UI, ViewModels, or Firebase calls
        configureAppCheck(this, intent)
        PrayerNotificationManager.ensureChannels(this)
        enableEdgeToEdge()
        setContent {
            MizanRootApp()
        }
    }
}

@Composable
private fun MizanRootApp() {
    val context = LocalContext.current
    var selectedLanguage by remember { mutableStateOf(LanguagePrefs.load(context)) }
    val strings = remember(selectedLanguage) { AppTranslations.forLanguage(selectedLanguage) }
    val layoutDirection = if (selectedLanguage.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
    val onLanguageSelected: (AppLanguage) -> Unit = { lang ->
        selectedLanguage = lang
        LanguagePrefs.save(context, lang)
    }

    var currentUser by remember { mutableStateOf(Firebase.auth.currentUser) }
    DisposableEffect(Unit) {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            currentUser = auth.currentUser
        }
        Firebase.auth.addAuthStateListener(listener)
        onDispose { Firebase.auth.removeAuthStateListener(listener) }
    }

    CompositionLocalProvider(
        LocalAppLanguage provides selectedLanguage,
        LocalAppStrings provides strings,
        LocalLayoutDirection provides layoutDirection
    ) {
        val user = currentUser
        if (user == null) {
            MizanTheme(themeId = "sage") {
                AuthScreen(
                    currentLanguage = selectedLanguage,
                    onLanguageSelected = onLanguageSelected,
                    onAuthSuccess = { currentUser = Firebase.auth.currentUser }
                )
            }
        } else {
            key(user.uid) {
                val viewModel: MizanViewModel = viewModel(
                    key = user.uid,
                    factory = viewModelFactory {
                        initializer {
                            val app = checkNotNull(this[APPLICATION_KEY]) {
                                "APPLICATION_KEY missing from CreationExtras"
                            }
                            val databaseId = app.getString(R.string.firestore_database_id)
                            val db = FirebaseFirestore.getInstance(databaseId)
                            val safeDisplayName = user.displayName?.takeIf { it.isNotBlank() }
                                ?: user.email?.substringBefore("@")?.takeIf { it.isNotBlank() }
                                ?: user.phoneNumber?.takeIf { it.isNotBlank() }
                                ?: "Friend"
                            MizanViewModel(
                                repository = MizanRepository(db),
                                aiService = MizanAiService(),
                                currentUserId = user.uid,
                                initialDisplayName = safeDisplayName
                            )
                        }
                    }
                )
                val safeFallback = user.displayName?.takeIf { it.isNotBlank() }
                    ?: user.email?.substringBefore("@")?.takeIf { it.isNotBlank() }
                    ?: user.phoneNumber?.takeIf { it.isNotBlank() }
                    ?: "Friend"
                MizanAuthenticatedApp(
                    viewModel = viewModel,
                    fallbackName = safeFallback,
                    currentLanguage = selectedLanguage,
                    onLanguageSelected = onLanguageSelected
                )
            }
        }
    }
}

@Composable
private fun MizanAuthenticatedApp(
    viewModel: MizanViewModel,
    fallbackName: String,
    currentLanguage: AppLanguage,
    onLanguageSelected: (AppLanguage) -> Unit
) {
    val strings = LocalAppStrings.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    val snackbarHostState = remember { SnackbarHostState() }

    val profileState by viewModel.profileState.collectAsStateWithLifecycle()
    val plansState by viewModel.plansState.collectAsStateWithLifecycle()
    val auditsState by viewModel.auditsState.collectAsStateWithLifecycle()
    val messagesState by viewModel.messagesState.collectAsStateWithLifecycle()
    val insightsState by viewModel.insightsState.collectAsStateWithLifecycle()

    val onboardingAiState by viewModel.onboardingAiState.collectAsStateWithLifecycle()
    val adaptPlanState by viewModel.adaptPlanState.collectAsStateWithLifecycle()
    val resetPlanState by viewModel.resetPlanState.collectAsStateWithLifecycle()
    val eodAiState by viewModel.eodAiState.collectAsStateWithLifecycle()
    val pendingEodBreakdown by viewModel.pendingEodBreakdown.collectAsStateWithLifecycle()
    val insightAiState by viewModel.insightAiState.collectAsStateWithLifecycle()
    val advisorAiState by viewModel.advisorAiState.collectAsStateWithLifecycle()
    val snackbarMessage by viewModel.snackbarMessage.collectAsStateWithLifecycle()
    val isSettingsBusy by viewModel.isSettingsBusy.collectAsStateWithLifecycle()

    var currentTab by remember { mutableStateOf(MizanTab.TODAY) }
    var showSettings by remember { mutableStateOf(false) }
    var forceOnboarding by remember { mutableStateOf(false) }
    var activeGuide by remember { mutableStateOf<ItemGuide?>(null) }

    LaunchedEffect(snackbarMessage) {
        val msg = snackbarMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.consumeSnackbar()
        }
    }

    val profile = (profileState as? ResourceState.Success)?.data
    val themeId = profile?.selectedThemeId ?: "sage"

    MizanTheme(themeId = themeId) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            when (val pState = profileState) {
                is ResourceState.Loading -> {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CalmingLoadingCard(strings.loadingSpace)
                    }
                }

                is ResourceState.Error -> {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        QuietErrorBanner(
                            message = pState.message,
                            onRetry = {
                                signOutUser(credentialManager, scope)
                            }
                        )
                    }
                }

                is ResourceState.Success -> {
                    val activeProfile = pState.data ?: UserProfile(
                        userId = viewModel.currentUserId,
                        displayName = fallbackName,
                        onboardingCompleted = false
                    )

                    if (!activeProfile.onboardingCompleted || forceOnboarding) {
                        if (forceOnboarding) {
                            BackHandler { forceOnboarding = false }
                        }
                        OnboardingScreen(
                            displayName = activeProfile.displayName,
                            aiState = onboardingAiState,
                            onClearError = { viewModel.clearOnboardingError() },
                            onComplete = { pillars, useAi ->
                                forceOnboarding = false
                                viewModel.completeOnboarding(pillars, useAi)
                            }
                        )
                    } else {
                        val todayKey = remember { DateKeys.todayKey() }
                        val allPlans = (plansState as? ResourceState.Success)?.data.orEmpty()
                        val allAudits = (auditsState as? ResourceState.Success)?.data.orEmpty()
                        val allMessages = (messagesState as? ResourceState.Success)?.data.orEmpty()
                        val allInsights = (insightsState as? ResourceState.Success)?.data.orEmpty()
                        val todayPlan = allPlans.firstOrNull { it.dateKey == todayKey }
                        val todayAudit = allAudits.firstOrNull { it.dateKey == todayKey }
                        val currentUserEmail = Firebase.auth.currentUser?.email.orEmpty()

                        LaunchedEffect(activeProfile.journeyPercent, todayPlan, todayAudit) {
                            val prefs = NotificationPrefs.load(context)
                            val preview = DailySummaryReport.build(
                                profile = activeProfile,
                                plan = todayPlan,
                                audit = todayAudit,
                                dateKey = todayKey,
                                locationLabel = prefs.locationLabel
                            ).shortPreview
                            NotificationPrefs.saveLastSummaryPreview(context, preview)
                        }

                        if (currentTab != MizanTab.TODAY) {
                            BackHandler { currentTab = MizanTab.TODAY }
                        }

                        val openGuide = activeGuide
                        if (openGuide != null) {
                            LearnMoreScreen(
                                guide = openGuide,
                                onBack = { activeGuide = null }
                            )
                        } else {
                        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                            val useRail = maxWidth >= 600.dp

                            Scaffold(
                                containerColor = MaterialTheme.colorScheme.background,
                                snackbarHost = { SnackbarHost(snackbarHostState) },
                                bottomBar = {
                                    if (!useRail) {
                                        NavigationBar(
                                            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                                            tonalElevation = 2.dp
                                        ) {
                                            MizanTab.entries.forEach { tab ->
                                                val selected = currentTab == tab
                                                val tabLabel = tab.label(strings)
                                                NavigationBarItem(
                                                    selected = selected,
                                                    onClick = { currentTab = tab },
                                                    icon = {
                                                        Icon(
                                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                                            contentDescription = tabLabel
                                                        )
                                                    },
                                                    label = {
                                                        Text(
                                                            text = tabLabel,
                                                            style = MaterialTheme.typography.labelSmall,
                                                            maxLines = 1
                                                        )
                                                    },
                                                    colors = NavigationBarItemDefaults.colors(
                                                        selectedIconColor = MaterialTheme.colorScheme.primary,
                                                        selectedTextColor = MaterialTheme.colorScheme.primary,
                                                        indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                                    ),
                                                    modifier = Modifier.testTag(tab.testTag)
                                                )
                                            }
                                        }
                                    }
                                }
                            ) { innerPadding ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(innerPadding)
                                ) {
                                    if (useRail) {
                                        NavigationRail(
                                            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                                            modifier = Modifier.navigationBarsPadding()
                                        ) {
                                            MizanTab.entries.forEach { tab ->
                                                val selected = currentTab == tab
                                                val tabLabel = tab.label(strings)
                                                NavigationRailItem(
                                                    selected = selected,
                                                    onClick = { currentTab = tab },
                                                    icon = {
                                                        Icon(
                                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                                            contentDescription = tabLabel
                                                        )
                                                    },
                                                    label = { Text(tabLabel) },
                                                    modifier = Modifier.testTag(tab.testTag)
                                                )
                                            }
                                        }
                                    }

                                    Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                                        when (currentTab) {
                                            MizanTab.TODAY -> TodayScreen(
                                                profile = activeProfile,
                                                todayPlan = todayPlan,
                                                plansLoaded = plansState is ResourceState.Success,
                                                adaptState = adaptPlanState,
                                                resetState = resetPlanState,
                                                onEnsureTodayPlan = { viewModel.ensureTodayPlanExists(activeProfile.pillars) },
                                                onTogglePrayer = { plan, prayerId -> viewModel.togglePrayer(plan, prayerId) },
                                                onToggleMustDo = { plan, itemId -> viewModel.toggleMustDo(plan, itemId) },
                                                onToggleMustAvoid = { plan, itemId -> viewModel.toggleMustAvoid(plan, itemId) },
                                                onToggleRamadanMode = { enable -> viewModel.toggleRamadanMode(enable) },
                                                onToggleRamadanItem = { plan, itemId -> viewModel.toggleRamadanItem(plan, itemId) },
                                                onGenerateResetPlan = { plan -> viewModel.generateResetPlan(plan) },
                                                onClearResetError = { viewModel.clearResetError() },
                                                onExitResetMode = { plan -> viewModel.exitResetMode(plan) },
                                                onToggleTask = { plan, taskId -> viewModel.toggleTask(plan, taskId) },
                                                onAdaptPlan = { plan, energy -> viewModel.adaptTodayPlan(plan, energy) },
                                                onClearAdaptError = { viewModel.clearAdaptError() },
                                                onOpenSettings = { showSettings = true },
                                                onLearnMore = { guide -> activeGuide = guide }
                                            )

                                            MizanTab.AUDIT -> EodAuditScreen(
                                                todayPlan = todayPlan,
                                                todayAudit = todayAudit,
                                                aiState = eodAiState,
                                                pendingBreakdown = pendingEodBreakdown,
                                                onAnalyze = { mood, ref -> viewModel.analyzeTodayEod(todayPlan, mood, ref) },
                                                onSaveAudit = { mood, ref, breakdown ->
                                                    viewModel.saveEodAudit(
                                                        plan = todayPlan,
                                                        mood = mood,
                                                        reflection = ref,
                                                        breakdown = breakdown,
                                                        alreadyAuditedToday = todayAudit != null
                                                    )
                                                },
                                                onClearError = { viewModel.clearEodError() },
                                                onEmailSummary = {
                                                    val prefs = NotificationPrefs.load(context)
                                                    val report = DailySummaryReport.build(
                                                        profile = activeProfile,
                                                        plan = todayPlan,
                                                        audit = todayAudit,
                                                        dateKey = todayKey,
                                                        locationLabel = prefs.locationLabel
                                                    )
                                                    DailySummaryReport.openEmailComposer(
                                                        context = context,
                                                        recipientEmail = prefs.summaryEmail.ifBlank { currentUserEmail },
                                                        content = report
                                                    )
                                                }
                                            )

                                            MizanTab.PROGRESS -> ProgressScreen(
                                                plans = allPlans,
                                                insights = allInsights,
                                                insightState = insightAiState,
                                                onGenerateInsight = { isMonthly -> viewModel.generatePatternInsight(isMonthly) },
                                                onClearInsightError = { viewModel.clearInsightError() }
                                            )

                                            MizanTab.REWARDS -> RewardsScreen(
                                                profile = activeProfile,
                                                onSelectTheme = { theme -> viewModel.selectTheme(theme) }
                                            )

                                            MizanTab.ADVISOR -> AdvisorScreen(
                                                messages = allMessages,
                                                advisorState = advisorAiState,
                                                onSendQuestion = { q ->
                                                    viewModel.sendAdvisorQuestion(q, currentLanguage.englishName)
                                                },
                                                onClearHistory = { viewModel.clearAdvisorChat() },
                                                onClearError = { viewModel.clearAdvisorError() }
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        if (showSettings) {
                            SettingsBottomSheet(
                                profile = activeProfile,
                                todayPlan = todayPlan,
                                todayAudit = todayAudit,
                                userEmail = currentUserEmail,
                                currentLanguage = currentLanguage,
                                onLanguageSelected = onLanguageSelected,
                                isBusy = isSettingsBusy,
                                onDismiss = { showSettings = false },
                                onToggleRamadanMode = { enable -> viewModel.toggleRamadanMode(enable) },
                                onToggleDemoData = { enable -> viewModel.toggleDemoData(enable) },
                                onRetakeBaseline = { forceOnboarding = true },
                                onSignOut = { signOutUser(credentialManager, scope) }
                            )
                        }
                        }
                    }
                }
            }
        }
    }
}
