package com.example.data

import android.content.Context
import com.example.i18n.AppLanguage
import org.json.JSONArray
import org.json.JSONObject

/**
 * Local persistent cache for translated Learn More guide prose and Quranic verse meanings.
 * Strictly preserves Arabic titles, original Arabic Quranic verses, and Surah:Ayah references.
 * In Arabic mode, suppresses English verse translations so only the Arabic Quranic text is shown.
 */
object LearnMoreTranslator {
    private const val PREFS_NAME = "elwazn_lm_cache_v2"

    private fun key(guideId: String, lang: AppLanguage): String = "${lang.code}_$guideId"

    fun buildCacheJson(translated: ItemGuide, lang: AppLanguage = AppLanguage.EN): JSONObject = JSONObject().apply {
        put("title", translated.title)
        put("subtitle", translated.subtitle)
        put("overview", translated.overview)
        put("resetNote", translated.resetNote)
        put("verseTranslations", JSONArray().apply {
            if (lang != AppLanguage.AR) {
                translated.verses.forEach { put(it.translation) }
            }
        })
        put("verseLessons", JSONArray().apply {
            translated.verses.forEach { put(it.lesson) }
        })
        put("scenarios", JSONArray().apply {
            translated.scenarios.forEach { sc ->
                put(JSONObject().apply {
                    put("context", sc.context)
                    put("title", sc.title)
                    put("detail", sc.detail)
                    put("response", sc.response)
                })
            }
        })
        put("practicalSteps", JSONArray().apply {
            translated.practicalSteps.forEach { put(it) }
        })
    }

    /**
     * Merges translated prose and verse meanings JSON onto the original guide while locking
     * original Arabic Quranic script, Surah:Ayah ref, and arabicTitle untouched.
     */
    fun applyTranslation(
        base: ItemGuide,
        json: JSONObject,
        lang: AppLanguage = AppLanguage.EN
    ): ItemGuide {
        val lessonsArr = json.optJSONArray("verseLessons")
        val translationsArr = json.optJSONArray("verseTranslations")
        val mergedVerses = base.verses.mapIndexed { idx, v ->
            val translatedLesson = lessonsArr?.optString(idx)?.takeIf { it.isNotBlank() } ?: v.lesson
            val translatedMeaning = if (lang == AppLanguage.AR) {
                ""
            } else {
                translationsArr?.optString(idx)?.takeIf { it.isNotBlank() } ?: v.translation
            }
            v.copy(
                arabic = v.arabic,
                translation = translatedMeaning,
                ref = v.ref,
                lesson = translatedLesson
            )
        }

        val scenariosArr = json.optJSONArray("scenarios")
        val mergedScenarios = base.scenarios.mapIndexed { idx, sc ->
            val obj = scenariosArr?.optJSONObject(idx)
            if (obj == null) {
                sc
            } else {
                GuideScenario(
                    context = obj.optString("context").takeIf { it.isNotBlank() } ?: sc.context,
                    title = obj.optString("title").takeIf { it.isNotBlank() } ?: sc.title,
                    detail = obj.optString("detail").takeIf { it.isNotBlank() } ?: sc.detail,
                    response = obj.optString("response").takeIf { it.isNotBlank() } ?: sc.response
                )
            }
        }

        val stepsArr = json.optJSONArray("practicalSteps")
        val mergedSteps = base.practicalSteps.mapIndexed { idx, step ->
            stepsArr?.optString(idx)?.takeIf { it.isNotBlank() } ?: step
        }

        val mergedReset = if (base.resetNote.isBlank()) {
            ""
        } else {
            json.optString("resetNote").takeIf { it.isNotBlank() } ?: base.resetNote
        }

        return base.copy(
            id = base.id,
            category = base.category,
            arabicTitle = base.arabicTitle,
            title = json.optString("title").takeIf { it.isNotBlank() } ?: base.title,
            subtitle = json.optString("subtitle").takeIf { it.isNotBlank() } ?: base.subtitle,
            overview = json.optString("overview").takeIf { it.isNotBlank() } ?: base.overview,
            verses = mergedVerses,
            scenarios = mergedScenarios,
            practicalSteps = mergedSteps,
            resetNote = mergedReset
        )
    }

    private val staticCache = mutableMapOf<String, JSONObject>()
    private val staticMissing = mutableSetOf<String>()

    private fun loadStaticEntry(context: Context, guideId: String, lang: AppLanguage): JSONObject? {
        if (lang.code in staticMissing) return null
        val pack = staticCache[lang.code] ?: run {
            try {
                val text = context.assets.open("learn_more/${lang.code}.json").bufferedReader().use { it.readText() }
                JSONObject(text).also { staticCache[lang.code] = it }
            } catch (_: Exception) {
                staticMissing.add(lang.code)
                return null
            }
        }
        return pack.optJSONObject(guideId)
    }

    private fun matchesShape(base: ItemGuide, json: JSONObject, lang: AppLanguage): Boolean {
        val lessonsArr = json.optJSONArray("verseLessons") ?: return false
        val scenariosArr = json.optJSONArray("scenarios") ?: return false
        val stepsArr = json.optJSONArray("practicalSteps") ?: return false
        if (lang != AppLanguage.AR && lang != AppLanguage.EN) {
            val transArr = json.optJSONArray("verseTranslations") ?: return false
            if (transArr.length() != base.verses.size) return false
        }
        return lessonsArr.length() == base.verses.size &&
            scenariosArr.length() == base.scenarios.size &&
            stepsArr.length() == base.practicalSteps.size
    }

    fun getCached(context: Context, base: ItemGuide, lang: AppLanguage): ItemGuide? {
        if (lang == AppLanguage.EN) return base
        loadStaticEntry(context, base.id, lang)?.let { staticJson ->
            if (matchesShape(base, staticJson, lang)) {
                return applyTranslation(base, staticJson, lang)
            }
        }
        val raw = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(key(base.id, lang), null) ?: return null
        return try {
            val json = JSONObject(raw)
            if (!matchesShape(base, json, lang)) return null
            applyTranslation(base, json, lang)
        } catch (_: Exception) {
            null
        }
    }

    fun saveCached(context: Context, base: ItemGuide, lang: AppLanguage, translated: ItemGuide) {
        if (lang == AppLanguage.EN) return
        val json = buildCacheJson(translated, lang)
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(key(base.id, lang), json.toString())
            .apply()
    }
}
