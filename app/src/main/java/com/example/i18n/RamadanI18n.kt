package com.example.i18n

data class RamadanUiStrings(
    val toggleTitle: String = "Ramadan Mode",
    val toggleDesc: String = "Enable the Siyam (fasting), Zakat & Quranic Ramadan checklist.",
    val badge: String = "Ramadan Mode",
    val onLabel: String = "Active",
    val offLabel: String = "Turn On",
    val sectionTitle: String = "Ramadan Checklist",
    val sectionSub: String = "Siyam, Quranic reflection & Zakat — grounded in the Quran.",
    val filterRamadan: String = "Ramadan",
    val catSiyam: String = "Siyam",
    val catQuran: String = "Quran",
    val catZakat: String = "Zakat",
    val quickCtaOn: String = "Ramadan Mode On — tap to switch off",
    val quickCtaOff: String = "Preparing for Ramadan? Turn on Siyam, Zakat & Quranic checklists",
    val verseAr: String = "شَهْرُ رَمَضَانَ الَّذِي أُنزِلَ فِيهِ الْقُرْآنُ هُدًى لِّلنَّاسِ",
    val verseTr: String = "The month of Ramadan in which was revealed the Quran, a guidance for mankind.",
    val verseRef: String = "Surah Al-Baqarah 2:185"
)

data class RamadanLocaleBundle(
    val ui: RamadanUiStrings,
    val items: Map<String, Pair<String, String>>
)

object RamadanI18n {
    private val enBundle = RamadanLocaleBundle(
        ui = RamadanUiStrings(),
        items = mapOf(
            "rm_suhoor" to ("Pre-dawn meal (Suhoor) & clear intention" to "Wake before dawn, hydrate calmly, and eat enough to stay steady during work or study."),
            "rm_fast" to ("Observe today's fast (Siyam) with patience" to "Abstain from food and drink from dawn to sunset while keeping your energy composed."),
            "rm_iftar" to ("Break fast at sunset with gratitude & moderation" to "End the fast at nightfall without excess or food waste—begin simply with water and thanks."),
            "rm_exemption" to ("Honor Quranic mercy exemptions honestly" to "If ill, traveling, or unable to fast, accept the mercy granted—make up days or feed someone in need."),
            "rm_quran" to ("Read & reflect on the Quran (Tadabbur)" to "Read even one page slowly with meaning and note one clear guidance point to apply today."),
            "rm_night_prayer" to ("Stand in quiet night prayer & remembrance" to "Trade 15 minutes of late scrolling for calm recitation, prayer, and sincere supplication."),
            "rm_guard_speech" to ("Guard tongue, temper & feeds while fasting" to "Fast from arguments, gossip, and outrage clips—let hunger soften your patience everywhere."),
            "rm_qadr" to ("Seek Laylatul Qadr with focused sincerity" to "Especially in the final nights, clear distractions, seek forgiveness, and focus on the Quran."),
            "rm_zakat_review" to ("Review wealth & calculate Zakat obligation" to "Check savings and surplus income transparently so your purifying charity (Zakat) is accurate."),
            "rm_zakat_give" to ("Pay Zakat or give charity quietly" to "Direct purifying charity to those who truly need it without posting or seeking praise."),
            "rm_feed_needy" to ("Feed someone in need or share iftar" to "Sponsor a meal, share groceries, or invite someone to iftar purely for the sake of God."),
            "rm_kinship" to ("Support relatives, orphans & struggling neighbors" to "Check on family, orphans, or quiet neighbors and offer practical help with dignity.")
        )
    )

    private fun bundle(lang: AppLanguage): RamadanLocaleBundle =
        MUSLIM_RAMADAN_I18N[lang] ?: GLOBAL_RAMADAN_I18N[lang] ?: enBundle

    fun ui(lang: AppLanguage): RamadanUiStrings = bundle(lang).ui

    fun categoryKey(itemId: String): String = when (itemId) {
        "rm_suhoor", "rm_fast", "rm_iftar", "rm_exemption" -> "SIYAM"
        "rm_zakat_review", "rm_zakat_give", "rm_feed_needy", "rm_kinship" -> "ZAKAT"
        else -> "QURAN"
    }

    fun categoryLabel(itemId: String, lang: AppLanguage): String {
        val u = ui(lang)
        return when (categoryKey(itemId)) {
            "SIYAM" -> u.catSiyam
            "ZAKAT" -> u.catZakat
            else -> u.catQuran
        }
    }

    fun item(id: String, fallbackTitle: String, fallbackExample: String, lang: AppLanguage): Pair<String, String> {
        return bundle(lang).items[id] ?: enBundle.items[id] ?: (fallbackTitle to fallbackExample)
    }
}
