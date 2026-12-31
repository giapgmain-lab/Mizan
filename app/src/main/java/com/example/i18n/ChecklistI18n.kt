package com.example.i18n

data class LocalizedPrayer(val name: String, val windowLabel: String, val modernTip: String)
data class LocalizedTask(val title: String, val takeaway: String)
data class LocalizedMustDo(val title: String, val modernExample: String)
data class LocalizedMustAvoid(val title: String, val modernExample: String, val resetTip: String)

data class ChecklistUiStrings(
    val resetStep: String = "Reset step:",
    val prayed: String = "Prayed",
    val done: String = "Done",
    val slip: String = "Slip",
    val clear: String = "Clear",
    val each: String = "each",
    val secPrayers: String = "Mandatory Prayers",
    val secAvoid: String = "Did I break any Must-Avoid?",
    val secMustDo: String = "Daily Must-Do Checklist",
    val secFocus: String = "Today's Focus Actions",
    val secRecovery: String = "Recovery Focus Actions",
    val tapBoundary: String = "Tap only if you crossed a boundary today",
    val resetPlanActive: String = "Reset Plan Active",
    val resetSub: String = "Accountability setback applied. Focus on stopping the triggers below.",
    val priorityGuardrails: String = "Priority Guardrails",
    val buildReset: String = "Build Reset Plan",
    val refreshReset: String = "Refresh Reset Plan",
    val exitReset: String = "Exit Reset",
    val buildingReset: String = "Building your focused Quranic Reset Plan...",
    val boundariesClear: String = "Boundaries clear:",
    val adaptFocus: String = "Adapt Focus Actions",
    val adaptTitle: String = "How's your bandwidth today?",
    val adaptSub: String = "Mandatory prayers and Must-Avoid boundaries stay fixed. Elwazn adjusts only your extra focus actions.",
    val keepActions: String = "Keep current actions",
    val lowDesc: String = "Essential reset steps when energy is low.",
    val steadyDesc: String = "Balanced, practical daily commitments.",
    val energizedDesc: String = "Focused sprints for extra momentum.",
    val preparing: String = "Preparing your daily Quranic checklist...",
    val adjusting: String = "Adjusting remaining focus actions...",
    val resetsLabel: String = "Resets",
    val resetAtLabel: String = "reset at",
    val triggersReset: String = "triggers Reset Plan",
    val penAbbr: String = "pen.",
    val dykBadge: String = "Did you know?",
    val dykNext: String = "Next Verse"
)

data class ChecklistLocaleBundle(
    val pillars: Map<String, String>,
    val prayers: Map<String, LocalizedPrayer>,
    val tasks: Map<String, LocalizedTask>,
    val mustDos: Map<String, LocalizedMustDo>,
    val mustAvoids: Map<String, LocalizedMustAvoid>,
    val ui: ChecklistUiStrings
)

object ChecklistI18n {
    private val enPillars = mapOf(
        "MIND" to "Mind",
        "INTEGRITY" to "Integrity",
        "FINANCE" to "Finance",
        "SPEECH" to "Speech",
        "BALANCE" to "Balance"
    )

    private val defaultUi = ChecklistUiStrings()

    private fun bundle(lang: AppLanguage): ChecklistLocaleBundle? =
        MUSLIM_CHECKLIST_I18N[lang] ?: GLOBAL_CHECKLIST_I18N[lang]

    fun ui(lang: AppLanguage): ChecklistUiStrings = bundle(lang)?.ui ?: defaultUi

    fun pillarShort(pillarKey: String, lang: AppLanguage): String {
        val key = pillarKey.uppercase()
        return bundle(lang)?.pillars?.get(key) ?: enPillars[key] ?: pillarKey
    }

    fun prayer(id: String, fallbackName: String, fallbackWindow: String, fallbackTip: String, lang: AppLanguage): LocalizedPrayer =
        bundle(lang)?.prayers?.get(id) ?: LocalizedPrayer(fallbackName, fallbackWindow, fallbackTip)

    fun task(id: String, fallbackTitle: String, fallbackTakeaway: String, lang: AppLanguage): LocalizedTask {
        val normalized = if (id.contains("_")) {
            val idx = id.substringAfterLast("_").toIntOrNull()
            if (idx != null) "t${idx + 1}" else id
        } else id
        val b = bundle(lang)?.tasks
        return b?.get(id) ?: b?.get(normalized) ?: LocalizedTask(fallbackTitle, fallbackTakeaway)
    }

    fun mustDo(id: String, fallbackTitle: String, fallbackExample: String, lang: AppLanguage): LocalizedMustDo =
        bundle(lang)?.mustDos?.get(id) ?: LocalizedMustDo(fallbackTitle, fallbackExample)

    fun mustAvoid(id: String, fallbackTitle: String, fallbackExample: String, fallbackReset: String, lang: AppLanguage): LocalizedMustAvoid =
        bundle(lang)?.mustAvoids?.get(id) ?: LocalizedMustAvoid(fallbackTitle, fallbackExample, fallbackReset)
}
