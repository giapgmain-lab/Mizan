package com.example.data

import android.content.Context
import com.example.i18n.AppLanguage
import org.json.JSONArray
import org.json.JSONObject

/**
 * Local persistent cache for translated Learn More guide prose.
 * Strictly preserves Arabic titles, Arabic Quranic verses, English verse translations,
 * and Surah:Ayah references verbatim from the original guide.
 */
object LearnMoreTranslator {
    private const val PREFS_NAME = "elwazn_lm_cache_v1"

    private fun key(guideId: String, lang: AppLanguage): String = "${lang.code}_$guideId"

    fun buildCacheJson(translated: ItemGuide): JSONObject = JSONObject().apply {
        put("title", translated.title)
        put("subtitle", translated.subtitle)
        put("overview", translated.overview)
        put("resetNote", translated.resetNote)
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
     * Merges translated prose JSON onto the original guide while locking
     * Quranic verses (arabic, English translation, ref) and arabicTitle untouched.
     */
    fun applyTranslation(base: ItemGuide, json: JSONObject): ItemGuide {
        val lessonsArr = json.optJSONArray("verseLessons")
        val mergedVerses = base.verses.mapIndexed { idx, v ->
            val translatedLesson = lessonsArr?.optString(idx)?.takeIf { it.isNotBlank() } ?: v.lesson
            v.copy(
                arabic = v.arabic,
                translation = v.translation,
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

    fun getCached(context: Context, base: ItemGuide, lang: AppLanguage): ItemGuide? {
        if (lang == AppLanguage.EN) return base
        val raw = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(key(base.id, lang), null) ?: return null
        return try {
            val json = JSONObject(raw)
            val lessonsArr = json.optJSONArray("verseLessons")
            val scenariosArr = json.optJSONArray("scenarios")
            val stepsArr = json.optJSONArray("practicalSteps")
            if (lessonsArr == null || lessonsArr.length() != base.verses.size) return null
            if (scenariosArr == null || scenariosArr.length() != base.scenarios.size) return null
            if (stepsArr == null || stepsArr.length() != base.practicalSteps.size) return null
            applyTranslation(base, json)
        } catch (_: Exception) {
            null
        }
    }

    fun saveCached(context: Context, base: ItemGuide, lang: AppLanguage, translated: ItemGuide) {
        if (lang == AppLanguage.EN) return
        val json = buildCacheJson(translated)
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(key(base.id, lang), json.toString())
            .apply()
    }
}
