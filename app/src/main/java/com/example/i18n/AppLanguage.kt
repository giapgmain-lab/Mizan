package com.example.i18n

import android.content.Context
import androidx.compose.runtime.staticCompositionLocalOf
import java.util.Locale

enum class AppLanguage(
    val code: String,
    val nativeName: String,
    val englishName: String,
    val isRtl: Boolean = false
) {
    EN("en", "English", "English", false),
    AR("ar", "العربية", "Arabic", true),
    UR("ur", "اردو", "Urdu", true),
    FA("fa", "فارسی", "Persian", true),
    BN("bn", "বাংলা", "Bengali", false),
    ID("id", "Bahasa Indonesia", "Indonesian", false),
    MS("ms", "Bahasa Melayu", "Malay", false),
    TR("tr", "Türkçe", "Turkish", false),
    FR("fr", "Français", "French", false),
    ES("es", "Español", "Spanish", false),
    HI("hi", "हिन्दी", "Hindi", false),
    ZH("zh", "中文", "Chinese", false),
    RU("ru", "Русский", "Russian", false),
    PT("pt", "Português", "Portuguese", false),
    DE("de", "Deutsch", "German", false),
    SW("sw", "Kiswahili", "Swahili", false),
    HA("ha", "Hausa", "Hausa", false),
    PS("ps", "پښتو", "Pashto", true),
    UZ("uz", "Oʻzbekcha", "Uzbek", false),
    TA("ta", "தமிழ்", "Tamil", false);

    companion object {
        fun fromCode(code: String?): AppLanguage {
            val clean = code?.trim()?.lowercase(Locale.ROOT).orEmpty()
            return entries.firstOrNull { it.code == clean } ?: EN
        }
    }
}

object LanguagePrefs {
    private const val PREFS_NAME = "elwazn_prefs"
    private const val KEY_LANG = "app_language"

    fun load(context: Context): AppLanguage {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val saved = prefs.getString(KEY_LANG, null)
        if (!saved.isNullOrBlank()) {
            return AppLanguage.fromCode(saved)
        }
        val sys = Locale.getDefault().language
        return AppLanguage.entries.firstOrNull { it.code == sys } ?: AppLanguage.EN
    }

    fun save(context: Context, language: AppLanguage) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_LANG, language.code)
            .apply()
    }
}

val LocalAppLanguage = staticCompositionLocalOf { AppLanguage.EN }
val LocalAppStrings = staticCompositionLocalOf { AppStrings() }
