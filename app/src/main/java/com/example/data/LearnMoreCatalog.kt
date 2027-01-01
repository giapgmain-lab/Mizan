package com.example.data

enum class GuideCategory(val label: String, val badgeKey: String) {
    PRAYER("Daily Prayer", "prayer"),
    MUST_DO("Must-Do Obligation", "must_do"),
    MUST_AVOID("Must-Avoid Boundary", "must_avoid"),
    RAMADAN_SIYAM("Ramadan • Siyam", "siyam"),
    RAMADAN_QURAN("Ramadan • Quran", "quran"),
    RAMADAN_ZAKAT("Ramadan • Zakat & Charity", "zakat"),
    FOCUS("Daily Focus Action", "focus")
}

data class GuideVerse(
    val arabic: String,
    val translation: String,
    val ref: String,
    val lesson: String
)

data class GuideScenario(
    val context: String,
    val title: String,
    val detail: String,
    val response: String
)

data class ItemGuide(
    val id: String,
    val category: GuideCategory,
    val arabicTitle: String,
    val title: String,
    val subtitle: String,
    val overview: String,
    val verses: List<GuideVerse>,
    val scenarios: List<GuideScenario>,
    val practicalSteps: List<String>,
    val resetNote: String = ""
)

object LearnMoreCatalog {
    private val allGuides: Map<String, ItemGuide> by lazy {
        buildMap {
            LEARN_MORE_PRAYERS_AND_FOCUS.forEach { put(it.id, it) }
            LEARN_MORE_MUST_DOS.forEach { put(it.id, it) }
            LEARN_MORE_MUST_AVOIDS.forEach { put(it.id, it) }
            LEARN_MORE_RAMADAN.forEach { put(it.id, it) }
        }
    }

    fun getGuide(
        id: String,
        fallbackTitle: String = "",
        fallbackSummary: String = "",
        fallbackVerseRef: String = "",
        fallbackCategory: GuideCategory = GuideCategory.FOCUS
    ): ItemGuide {
        allGuides[id]?.let { return it }
        return ItemGuide(
            id = id,
            category = fallbackCategory,
            arabicTitle = "الْمِيزَان",
            title = fallbackTitle.ifBlank { "Daily Quranic Reflection" },
            subtitle = "A focused daily step toward balance, sincerity, and steady character.",
            overview = fallbackSummary.ifBlank {
                "Small, intentional actions practiced consistently reshape our attention, speech, and habits over time. Rather than waiting for perfection, the Quran calls us toward truthful awareness, steady effort, and immediate renewal whenever we fall short."
            },
            verses = listOf(
                GuideVerse(
                    arabic = "إِنَّ اللَّهَ يَأْمُرُ بِالْعَدْلِ وَالْإِحْسَانِ",
                    translation = "Indeed, God commands justice and excellence.",
                    ref = fallbackVerseRef.ifBlank { "Surah An-Nahl 16:90" },
                    lesson = "Even a small daily commitment carries dignity when done with sincerity and fairness."
                ),
                GuideVerse(
                    arabic = "إِنَّ الْحَسَنَاتِ يُذْهِبْنَ السَّيِّئَاتِ",
                    translation = "Indeed, good deeds wipe away bad deeds.",
                    ref = "Surah Hud 11:114",
                    lesson = "Consistent positive action repairs drift and restores forward momentum."
                )
            ),
            scenarios = listOf(
                GuideScenario(
                    context = "Work & Study",
                    title = "During a crowded schedule",
                    detail = "When deadlines compete for your attention, meaningful habits are the first thing pushed aside.",
                    response = "Shrink the step down to two calm minutes and tie it to an existing routine or prayer window."
                ),
                GuideScenario(
                    context = "Digital Life",
                    title = "When notifications pull you off course",
                    detail = "Phone alerts and feeds break intention before you even realize you switched tasks.",
                    response = "Place your phone face down for 10 minutes and finish this single intentional step first."
                )
            ),
            practicalSteps = listOf(
                "Pause for one quiet breath and state a simple, sincere intention.",
                "Complete this step without seeking praise, screenshots, or validation.",
                "If today felt messy, take the smallest honest version now and reset calmly for tomorrow."
            )
        )
    }
}
