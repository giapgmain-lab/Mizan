package com.example.i18n

data class AppStrings(
    val languageLabel: String = "Language",
    val languageDesc: String = "Translate every screen and option into your language.",
    val loadingSpace: String = "Preparing your calm space...",
    // Navigation tabs
    val tabToday: String = "Today",
    val tabAudit: String = "EOD Audit",
    val tabProgress: String = "Progress",
    val tabRewards: String = "Rewards",
    val tabAdvisor: String = "Advisor",
    // Auth / Landing
    val authHeadline: String = "Your complete daily\nQuranic checklist.",
    val authSubtitle: String = "Track all 5 mandatory prayers, Must-Do obligations, and Must-Avoid boundaries synced across Android & web.",
    val authGoogleTab: String = "Google",
    val authEmailTab: String = "Email",
    val authFeat1Title: String = "5 Prayers & Must-Do Checklist",
    val authFeat1Sub: String = "Daily obligations with modern-life context.",
    val authFeat2Title: String = "Must-Avoids & Reset Plans",
    val authFeat2Sub: String = "Honest boundary tracking and calm recovery.",
    val authFeat3Title: String = "Real-time Android & Web sync",
    val authFeat3Sub: String = "One account keeps every check-in aligned.",
    val authGoogleBtn: String = "Sign in with Google",
    val authConnecting: String = "Connecting...",
    val authNameLabel: String = "Display name (optional)",
    val authEmailLabel: String = "Email address",
    val authPasswordLabel: String = "Password",
    val authSignIn: String = "Sign In",
    val authCreateAccount: String = "Create Account",
    val authHaveAccount: String = "Have an account?",
    val authForgotPassword: String = "Forgot password?",
    val authPleaseWait: String = "Please wait...",
    // Today
    val greetMorning: String = "Good morning",
    val greetAfternoon: String = "Good afternoon",
    val greetEvening: String = "Good evening",
    val salamPrefix: String = "Salam,",
    val streakSuffix: String = "day streak",
    val graceSuffix: String = "Grace",
    val resetActive: String = "Reset Active",
    val masterJourney: String = "Master Journey",
    val toMastery: String = "to Mastery",
    val todayWord: String = "Today",
    val dailyAccountability: String = "Daily Accountability",
    val prayersWord: String = "Prayers",
    val mustDoWord: String = "Must-Do",
    val slipsWord: String = "Slips",
    val energyLow: String = "Low",
    val energySteady: String = "Steady",
    val energyEnergized: String = "Energized",
    val filterAll: String = "All",
    val filterPrayers: String = "Prayers",
    val filterAvoid: String = "Must-Avoid",
    val filterMustDo: String = "Must-Do",
    // EOD Audit
    val auditTitle: String = "60-Second EOD Audit",
    val auditSubtitle: String = "Honest daily review—prayers, obligations, and boundaries.",
    val auditResetTriggered: String = "Reset Penalty Triggered",
    val auditSlipsLogged: String = "Must-Avoid Slips Logged Today",
    // Progress
    val progressTitle: String = "Progress Analytics",
    val progressSubtitle: String = "Calm trends over perfection.",
    val weekly: String = "Weekly",
    val monthly: String = "Monthly",
    // Rewards
    val rewardsTitle: String = "Rewards & Mastery",
    val rewardsSubtitle: String = "Every quiet check-in builds lasting alignment.",
    val rewardsPath: String = "Path to Elwazn Mastery",
    val rewardsLadder: String = "Milestone Ladder",
    // Advisor
    val advisorTitle: String = "Ask Elwazn",
    val advisorSubtitle: String = "Calm, practical guidance for modern life.",
    val advisorHint: String = "Ask anything on your mind...",
    val advisorThinking: String = "Elwazn is thinking...",
    val advisorStarter1: String = "How do I handle a toxic coworker?",
    val advisorStarter2: String = "How should I approach a mortgage or modern banking?",
    val advisorStarter3: String = "I feel burned out and distracted",
    // Settings
    val settingsTitle: String = "Settings",
    val settingsDemoTitle: String = "14-Day Demo History",
    val settingsDemoDesc: String = "Seed sample check-ins so Weekly and Monthly charts are immediately testable.",
    val settingsRetake: String = "Retake 5-Pillar Baseline Quiz",
    val settingsSignOut: String = "Sign out"
)

object AppTranslations {
    fun forLanguage(lang: AppLanguage): AppStrings =
        MUSLIM_ANDROID_STRINGS[lang]
            ?: GLOBAL_ANDROID_STRINGS[lang]
            ?: AppStrings()
}
