package com.example.i18n

data class LocalizedVerse(
    val arabic: String,
    val translation: String,
    val ref: String,
    val note: String
)

enum class VerseSection { TODAY, AUDIT, PROGRESS, REWARDS, ADVISOR }

private data class BaseVerse(
    val arabic: String,
    val translation: String,
    val ref: String,
    val note: String
)

object VersesCatalog {
    private val sectionBase = mapOf(
        VerseSection.TODAY to BaseVerse(
            "فَإِنَّ مَعَ الْعُسْرِ يُسْرًا ۝ إِنَّ مَعَ الْعُسْرِ يُسْرًا",
            "For indeed, with hardship comes ease. Indeed, with hardship comes ease.",
            "Surah Ash-Sharh 94:5–6",
            "Small, steady acts of balance turn heavy days into calm momentum."
        ),
        VerseSection.AUDIT to BaseVerse(
            "وَلْتَنظُرْ نَفْسٌ مَّا قَدَّمَتْ لِغَدٍ",
            "And let every soul look to what it has put forth for tomorrow.",
            "Surah Al-Hashr 59:18",
            "Honest evening reflection protects tomorrow's clarity and purpose."
        ),
        VerseSection.PROGRESS to BaseVerse(
            "وَأَن لَّيْسَ لِلْإِنسَانِ إِلَّا مَا سَعَىٰ",
            "And that there is not for a person except that for which they strive.",
            "Surah An-Najm 53:39",
            "Consistent effort counts more than flawless days."
        ),
        VerseSection.REWARDS to BaseVerse(
            "إِنَّا لَا نُضِيعُ أَجْرَ مَنْ أَحْسَنَ عَمَلًا",
            "Indeed, We do not allow the reward of those who do good to be lost.",
            "Surah Al-Kahf 18:30",
            "Every quiet kept promise and sincere prayer carries lasting weight."
        ),
        VerseSection.ADVISOR to BaseVerse(
            "وَقُل رَّبِّ زِدْنِي عِلْمًا",
            "And say: My Lord, increase me in knowledge.",
            "Surah Ta-Ha 20:114",
            "Seek clarity with humility when modern life feels complex."
        )
    )

    private val dykBase = listOf(
        BaseVerse("أَلَا بِذِكْرِ اللَّهِ تَطْمَئِنُّ الْقُلُوبُ", "Unquestionably, by the remembrance of God hearts find rest.", "Surah Ar-Ra'd 13:28", "Pause for three calm breaths and remember God before checking the next notification."),
        BaseVerse("إِنَّ الصَّلَاةَ تَنْهَىٰ عَنِ الْفَحْشَاءِ وَالْمُنكَرِ", "Indeed, prayer restrains from immorality and wrongdoing.", "Surah Al-Ankabut 29:45", "Each daily prayer resets your moral compass mid-schedule before drift compounds."),
        BaseVerse("لَا يُكَلِّفُ اللَّهُ نَفْسًا إِلَّا وُسْعَهَا", "God does not burden a soul beyond what it can bear.", "Surah Al-Baqarah 2:286", "On low-energy days, protect the essentials honestly instead of quitting altogether."),
        BaseVerse("وَأَوْفُوا بِالْعَهْدِ إِنَّ الْعَهْدَ كَانَ مَسْئُولًا", "And fulfill every commitment; indeed, commitment will be questioned.", "Surah Al-Isra 17:34", "Replying on time, honoring deadlines, and keeping family promises are daily acts of faith."),
        BaseVerse("ادْفَعْ بِالَّتِي هِيَ أَحْسَنُ", "Repel what is harmful with that which is better.", "Surah Fussilat 41:34", "A calm, dignified reply defuses conflict far better than matching someone's anger."),
        BaseVerse("إِنَّ اللَّهَ يَأْمُرُ بِالْعَدْلِ وَالْإِحْسَانِ", "Indeed, God commands justice and excellence.", "Surah An-Nahl 16:90", "Even small anonymous tasks deserve honesty and thoughtful craftsmanship."),
        BaseVerse("فَمَن يَعْمَلْ مِثْقَالَ ذَرَّةٍ خَيْرًا يَرَهُ", "So whoever does an atom's weight of good will see it.", "Surah Az-Zalzalah 99:7", "No quiet kindness, fair deal, or sincere apology ever goes unnoticed."),
        BaseVerse("يُرِيدُ اللَّهُ بِكُمُ الْيُسْرَ وَلَا يُرِيدُ بِكُمُ الْعُسْرَ", "God intends ease for you and does not intend hardship for you.", "Surah Al-Baqarah 2:185", "Simple, sustainable daily habits outlast guilt-driven extremes.")
    )

    val dykCount: Int get() = dykBase.size

    fun sectionVerse(section: VerseSection, lang: AppLanguage): LocalizedVerse {
        val base = sectionBase.getValue(section)
        val tr = MUSLIM_VERSE_SECTIONS[lang]?.get(section)
            ?: GLOBAL_VERSE_SECTIONS[lang]?.get(section)
        return LocalizedVerse(
            arabic = base.arabic,
            translation = tr?.first ?: base.translation,
            ref = base.ref,
            note = tr?.second ?: base.note
        )
    }

    fun dykVerse(index: Int, lang: AppLanguage): LocalizedVerse {
        val safeIdx = index.coerceIn(0, dykBase.lastIndex)
        val base = dykBase[safeIdx]
        val tr = MUSLIM_DYK_VERSES[lang]?.getOrNull(safeIdx)
            ?: GLOBAL_DYK_VERSES[lang]?.getOrNull(safeIdx)
        return LocalizedVerse(
            arabic = base.arabic,
            translation = tr?.first ?: base.translation,
            ref = base.ref,
            note = tr?.second ?: base.note
        )
    }
}
