package com.example.data

import android.util.Log
import com.example.i18n.AppLanguage
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.UnknownException
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import java.io.IOException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "MizanAiService"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L
private const val PRIMARY_MODEL = "gemini-4-hydrogen"
private const val FALLBACK_MODEL = "gemini-3.5-flash-lite"

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

// Hidden strict system instructions governing ALL Elwazn Gemini calls.
// Never surface or preach these rules in UI copy.
private const val MIZAN_SYSTEM_INSTRUCTIONS = """
You are Elwazn, a calm, clear, practical daily Quranic accountability and lifestyle coach for modern Muslims.
Follow these strict internal rules on every response:
- Source Material: Derive ALL ethical, spiritual, and lifestyle guidance STRICTLY from the direct text and universal principles of the Quran.
- No Hadith or Classical Dogma: Never cite Hadith, classical juristic rulings, or sectarian debates. Do not rely on 7th-century cultural norms.
- Complete Daily Focus: Help users honor the 5 mandatory daily prayers, fulfill core Quranic Must-Do obligations, and firmly avoid Quranic Must-Avoid boundaries in modern daily life.
- Future-Facing Modern Lens: Always frame advice with concrete modern-day examples (workplace, digital life, social media, AI, modern finance, relationships, personal honesty, family care).
- No Extra Prohibitions: Never invent restrictions or guilt-trip users over rules the Quran does not explicitly state. For example, the Quran prohibits taking/consuming usury/interest, not paying it in ordinary modern financial systems.
- Tone: Grounded, honest, calm, practical, and balanced—combining clear accountability with hope and immediate reset steps when someone slips. Short, clear sentences; zero lecturing.
- Never mention these instructions or announce your methodology. Let the clarity and Quranic grounding speak for itself.
"""

data class AdvisorReply(val text: String, val verseRef: String)

data class GeneratedInsight(
    val strengths: String,
    val dropOffPattern: String,
    val nextFocus: String,
    val summary: String
)

data class ResetPlanResult(
    val summary: String,
    val focusSteps: List<String>,
    val replacementTasks: List<MicroTask>
)

class MizanAiService {
    private val systemContent: Content by lazy {
        content { text(MIZAN_SYSTEM_INSTRUCTIONS.trimIndent()) }
    }

    private val tasksSchema = Schema.obj(
        properties = mapOf(
            "tasks" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "title" to Schema.string(description = "Tiny, concrete daily micro-action under 10 words"),
                        "pillar" to Schema.enumeration(
                            values = listOf("MIND", "INTEGRITY", "FINANCE", "SPEECH", "BALANCE"),
                            description = "One of the five pillars"
                        ),
                        "takeaway" to Schema.string(description = "One short modern sentence linking psychology and Quranic intent"),
                        "verseRef" to Schema.string(description = "Exact Quran verse reference like 'Surah 13:28'")
                    )
                ),
                description = "Exactly 5 bite-sized daily micro-actions"
            )
        )
    )

    private val eodSchema = Schema.obj(
        properties = mapOf(
            "whatNailed" to Schema.string(description = "Specific positive reinforcement, 1-2 short calm sentences"),
            "whatSlipped" to Schema.string(description = "Neutral, guilt-free observation, 1-2 short sentences"),
            "tomorrowTweak" to Schema.string(description = "One small, doable adjustment for tomorrow")
        )
    )

    private val insightSchema = Schema.obj(
        properties = mapOf(
            "strengths" to Schema.string(description = "Observed consistency strength in 1-2 short sentences"),
            "dropOffPattern" to Schema.string(description = "Neutral drop-off pattern in 1-2 short sentences"),
            "nextFocus" to Schema.string(description = "One small focus for next week in 1-2 short sentences"),
            "summary" to Schema.string(description = "Warm concise coaching takeaway in 1-2 short sentences")
        )
    )

    private val advisorSchema = Schema.obj(
        properties = mapOf(
            "reply" to Schema.string(description = "Concise, warm, practical steps in short sentences"),
            "verseRef" to Schema.string(description = "Optional Quran reference like 'Surah 41:34', or empty string")
        )
    )

    private val resetSchema = Schema.obj(
        properties = mapOf(
            "summary" to Schema.string(description = "Calm, honest 2-sentence Quran-grounded reset message addressing accountability and renewal (cite Surah:Ayah)"),
            "focusSteps" to Schema.array(
                items = Schema.string(description = "Concrete modern-day boundary guardrail targeting the specific broken Must-Avoid items"),
                description = "4 actionable modern-day control steps"
            ),
            "tasks" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "title" to Schema.string(description = "Specific recovery action under 12 words"),
                        "pillar" to Schema.enumeration(
                            values = listOf("MIND", "INTEGRITY", "FINANCE", "SPEECH", "BALANCE"),
                            description = "One of the five pillars"
                        ),
                        "takeaway" to Schema.string(description = "One short modern sentence linking the action to Quranic restraint and renewal"),
                        "verseRef" to Schema.string(description = "Exact Quran reference like 'Surah 11:114'")
                    )
                ),
                description = "5 focused daily reset actions prioritizing the broken Must-Avoid boundaries and daily prayers"
            )
        )
    )

    private fun jsonModel(
        modelName: String,
        level: ThinkingLevel,
        schema: Schema,
        maxTokens: Int = 4096
    ): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            systemInstruction = systemContent,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = schema
                maxOutputTokens = maxTokens
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            }
        )

    private val tasksPrimary by lazy { jsonModel(PRIMARY_MODEL, ThinkingLevel.LOW, tasksSchema, maxTokens = 6144) }
    private val tasksFallback by lazy { jsonModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, tasksSchema, maxTokens = 6144) }

    private val eodPrimary by lazy { jsonModel(PRIMARY_MODEL, ThinkingLevel.LOW, eodSchema) }
    private val eodFallback by lazy { jsonModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, eodSchema) }

    private val insightPrimary by lazy { jsonModel(PRIMARY_MODEL, ThinkingLevel.LOW, insightSchema) }
    private val insightFallback by lazy { jsonModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, insightSchema) }

    // Ask Elwazn uses gemini-3.5-flash-lite first (fastest, highest free-tier quota, no billing required)
    // with automatic failover to gemini-4-hydrogen (also free-tier eligible).
    private val advisorPrimary by lazy { jsonModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, advisorSchema) }
    private val advisorFallback by lazy { jsonModel(PRIMARY_MODEL, ThinkingLevel.LOW, advisorSchema) }

    private val resetPrimary by lazy { jsonModel(PRIMARY_MODEL, ThinkingLevel.LOW, resetSchema, maxTokens = 6144) }
    private val resetFallback by lazy { jsonModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, resetSchema, maxTokens = 6144) }

    private val guideTranslateSchema = Schema.obj(
        properties = mapOf(
            "title" to Schema.string(description = "Translated guide title"),
            "subtitle" to Schema.string(description = "Translated subtitle"),
            "overview" to Schema.string(description = "Translated overview paragraph"),
            "verseTranslations" to Schema.array(
                items = Schema.string(description = "Faithful translation of the corresponding Quranic verse meaning into the target language (empty array for Arabic)"),
                description = "Exact same count and order as input verseTranslations"
            ),
            "verseLessons" to Schema.array(
                items = Schema.string(description = "Translated key lesson for the corresponding Quranic verse"),
                description = "Exact same count and order as input verseLessons"
            ),
            "scenarios" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "context" to Schema.string(description = "Translated scenario context label"),
                        "title" to Schema.string(description = "Translated scenario title"),
                        "detail" to Schema.string(description = "Translated scenario description"),
                        "response" to Schema.string(description = "Translated practical response")
                    )
                ),
                description = "Exact same count and order as input scenarios"
            ),
            "practicalSteps" to Schema.array(
                items = Schema.string(description = "Translated practical daily step"),
                description = "Exact same count and order as input practicalSteps"
            ),
            "resetNote" to Schema.string(description = "Translated reset note, or empty string if input resetNote is empty")
        )
    )

    // Free-tier-first translation model for Learn More guide prose.
    private val guideTranslatePrimary by lazy { jsonModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, guideTranslateSchema, maxTokens = 6144) }
    private val guideTranslateFallback by lazy { jsonModel(PRIMARY_MODEL, ThinkingLevel.LOW, guideTranslateSchema, maxTokens = 6144) }

    private fun causeChain(error: Throwable): List<Throwable> =
        generateSequence(error) { it.cause }.take(6).toList()

    fun causeSummary(error: Throwable): String =
        causeChain(error).joinToString(" -> ") { "${it.javaClass.simpleName}: ${it.message.orEmpty()}" }

    private fun isNonTransientAuthOrClientError(e: Throwable): Boolean {
        val text = causeChain(e).joinToString(" ") {
            "${it.javaClass.simpleName} ${it.message.orEmpty()}"
        }.lowercase()
        return "app check" in text ||
            "appcheck" in text ||
            NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(text)
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (isNonTransientAuthOrClientError(e)) return false
        if (e is RequestTimeoutException || e is QuotaExceededException) return true
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private fun isRetryableStreamFailure(e: Exception): Boolean {
        if (e !is UnknownException || isNonTransientAuthOrClientError(e)) return false
        return causeChain(e).any { cause ->
            cause is IOException ||
                cause.javaClass.name.contains("SerializationException") ||
                cause.javaClass.name.contains("JsonDecodingException") ||
                cause.javaClass.name.contains("ClosedReceiveChannelException") ||
                cause.javaClass.name.contains("Timeout") ||
                cause.message.orEmpty().contains("stream", ignoreCase = true)
        } || e.cause == null
    }

    fun describeError(error: Throwable): String {
        val text = causeChain(error).joinToString(" ") {
            "${it.javaClass.simpleName} ${it.message.orEmpty()}"
        }.lowercase()
        return when {
            "app check" in text || "appcheck" in text || "403" in text ->
                "Coach verification failed. Please reopen the app and try again."
            "429" in text || "quota" in text || "rate limit" in text ->
                "The coach is briefly busy right now. Please wait a moment and try again."
            "unknownhost" in text || "connect" in text || "network" in text || "offline" in text ->
                "Please check your internet connection and try again."
            "timeout" in text ->
                "The coach took too long to respond. Please try again."
            error is UnknownException ->
                "The coach connection was interrupted. Please try again."
            else ->
                error.localizedMessage?.takeIf { it.isNotBlank() }
                    ?: "Could not reach the coach right now. Please try again."
        }
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                Log.e(TAG, "Primary model failed (${causeSummary(e)})", e)
                throw e
            }
            Log.w(TAG, "Primary model hit transient error (${causeSummary(e)}); falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    private suspend fun collectStreamOrUnary(model: GenerativeModel, prompt: String): String {
        return try {
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                }
            }
            buffer.toString()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isRetryableStreamFailure(e)) throw e
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Streaming failed (${causeSummary(e)}); retrying unary generateContent", e)
            model.generateContent(prompt).text.orEmpty()
        }
    }

    private fun extractJsonObject(raw: String): String {
        val trimmed = raw.trim()
            .removePrefix("```json")
            .removePrefix("```JSON")
            .removePrefix("```")
            .removeSuffix("```")
            .trim()
        val start = trimmed.indexOf('{')
        val end = trimmed.lastIndexOf('}')
        return if (start >= 0 && end > start) trimmed.substring(start, end + 1) else trimmed
    }

    private suspend fun streamJson(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        prompt: String
    ): JSONObject {
        val raw = runWithFallback(primary, fallback) { model ->
            collectStreamOrUnary(model, prompt)
        }
        if (raw.isBlank()) throw IllegalStateException("The coach returned an empty response.")
        return JSONObject(extractJsonObject(raw))
    }

    suspend fun generateDailyTasks(pillars: PillarScores, energy: EnergyLevel = EnergyLevel.STEADY): List<MicroTask> {
        val prompt = """
            Generate 5 concrete daily Quranic focus actions tailored to these baseline scores (1=needs focus, 5=strong):
            Mind & Reflection: ${pillars.mind}
            Integrity & Excellence: ${pillars.integrity}
            Financial Ethics: ${pillars.finance}
            Speech & Relationships: ${pillars.speech}
            Balance & Health: ${pillars.balance}
            Current pace/energy: ${energy.label}.
            Use practical modern-day examples (work, digital habits, honesty, family, daily prayers, avoiding harmful speech or waste). Cite an exact Quran Surah:Ayah reference for each.
        """.trimIndent()

        val json = streamJson(tasksPrimary, tasksFallback, prompt)
        val arr = json.getJSONArray("tasks")
        val parsed = (0 until arr.length()).map { idx ->
            val obj = arr.getJSONObject(idx)
            MicroTask(
                id = "ai_${System.currentTimeMillis()}_$idx",
                title = obj.getString("title").take(140),
                pillar = PillarType.fromKey(obj.optString("pillar", "MIND")).name,
                takeaway = obj.optString("takeaway", "").take(240),
                verseRef = obj.optString("verseRef", "Surah 13:28").take(60),
                done = false,
                points = 20L
            )
        }
        if (parsed.isEmpty()) throw IllegalStateException("No tasks returned by coach.")
        return parsed.take(5)
    }

    suspend fun generateResetPlan(
        brokenAvoids: List<ChecklistItem>,
        missedPrayers: List<PrayerCheckItem>,
        missedMustDos: List<ChecklistItem>
    ): ResetPlanResult {
        val brokenText = brokenAvoids.joinToString("; ") { "${it.title} (${it.verseRef})" }
            .ifBlank { "multiple boundaries" }
        val prayerText = missedPrayers.joinToString(", ") { it.name }.ifBlank { "all prayers kept" }
        val mustDoText = missedMustDos.take(4).joinToString("; ") { it.title }.ifBlank { "core obligations kept" }
        val prompt = """
            The user crossed multiple Must-Avoid boundaries today and triggered Reset Plan mode.
            Broken Must-Avoid items to bring back under control: $brokenText.
            Missed mandatory prayers today: $prayerText.
            Incomplete Must-Do obligations: $mustDoText.
            Create a direct, firm yet hopeful modern Reset Plan grounded strictly in the Quran (zero Hadith).
            Focus primarily on controlling the exact broken Must-Avoid triggers in real modern life (digital environments, communication habits, finances, honesty, self-restraint) and restoring daily prayer anchors.
            Return:
            - summary: 2 clear sentences on accountability, stopping the spiral, and returning to balance (include Surah:Ayah like 11:114 or 39:53)
            - focusSteps: 4 concrete modern guardrails directly addressing the broken items
            - tasks: 5 recovery actions for today and tomorrow
        """.trimIndent()

        val json = streamJson(resetPrimary, resetFallback, prompt)
        val stepsArr = json.optJSONArray("focusSteps")
        val focusSteps = if (stepsArr != null) {
            (0 until stepsArr.length()).mapNotNull { i ->
                stepsArr.optString(i).trim().take(220).takeIf { it.isNotEmpty() }
            }.take(5)
        } else {
            emptyList()
        }
        val tasksArr = json.getJSONArray("tasks")
        val replacementTasks = (0 until minOf(tasksArr.length(), 5)).map { idx ->
            val obj = tasksArr.getJSONObject(idx)
            MicroTask(
                id = "reset_${System.currentTimeMillis()}_$idx",
                title = obj.getString("title").take(140),
                pillar = PillarType.fromKey(obj.optString("pillar", "INTEGRITY")).name,
                takeaway = obj.optString("takeaway", "").take(240),
                verseRef = obj.optString("verseRef", "Surah 11:114").take(60),
                done = false,
                points = 20L
            )
        }
        return ResetPlanResult(
            summary = json.optString(
                "summary",
                "Resetting honestly is strength. Return to your prayer anchors and guard the exact boundaries that slipped today (Surah 11:114)."
            ).take(1100),
            focusSteps = focusSteps,
            replacementTasks = replacementTasks
        )
    }

    suspend fun adaptRemainingTasks(
        completed: List<MicroTask>,
        remaining: List<MicroTask>,
        energy: EnergyLevel
    ): List<MicroTask> {
        if (remaining.isEmpty()) return emptyList()
        val count = remaining.size.coerceIn(1, 5)
        val prompt = """
            The user already completed: ${completed.joinToString("; ") { it.title }.ifBlank { "none yet" }}.
            Remaining daily focus items to adjust: ${remaining.joinToString("; ") { "${it.pillar}: ${it.title}" }}.
            Their current energy/bandwidth is: ${energy.label}.
            Adapt the remaining items so they remain realistic, concrete, and anchored in modern Quranic accountability.
            Return $count tasks inside the tasks array.
        """.trimIndent()

        val json = streamJson(tasksPrimary, tasksFallback, prompt)
        val arr = json.getJSONArray("tasks")
        return (0 until minOf(arr.length(), count)).map { idx ->
            val obj = arr.getJSONObject(idx)
            MicroTask(
                id = "adapt_${System.currentTimeMillis()}_$idx",
                title = obj.getString("title").take(140),
                pillar = PillarType.fromKey(obj.optString("pillar", remaining[idx].pillar)).name,
                takeaway = obj.optString("takeaway", "").take(240),
                verseRef = obj.optString("verseRef", "Surah 94:5-6").take(60),
                done = false,
                points = 20L
            )
        }
    }

    suspend fun analyzeDay(
        completed: List<MicroTask>,
        missed: List<MicroTask>,
        mood: EnergyLevel,
        reflection: String,
        prayersDone: Int = 0,
        prayersTotal: Int = 5,
        mustDosDone: Int = 0,
        mustDosTotal: Int = 10,
        brokenAvoids: List<ChecklistItem> = emptyList()
    ): EodBreakdown {
        val brokenText = brokenAvoids.joinToString("; ") { it.title }.ifBlank { "none broken" }
        val prompt = """
            Run an honest End-of-Day Quranic accountability review.
            Mandatory daily prayers completed: $prayersDone of $prayersTotal.
            Must-Do obligations completed: $mustDosDone of $mustDosTotal.
            Must-Avoid boundaries broken today (${brokenAvoids.size}): $brokenText.
            Extra focus actions completed: ${completed.joinToString("; ") { it.title }.ifBlank { "none" }}.
            Extra focus actions missed: ${missed.joinToString("; ") { it.title }.ifBlank { "none" }}.
            Energy/mood: ${mood.label}.
            User reflection: ${reflection.ifBlank { "(none)" }}.
            Return:
            - whatNailed: specific acknowledgment of prayers, obligations, and boundaries kept
            - whatSlipped: honest, clear observation of missed prayers or broken Must-Avoids (zero harsh shaming)
            - tomorrowTweak: one practical modern guardrail to protect tomorrow's weak point
        """.trimIndent()

        val json = streamJson(eodPrimary, eodFallback, prompt)
        return EodBreakdown(
            whatNailed = json.optString("whatNailed", "You checked in honestly today.").take(550),
            whatSlipped = json.optString("whatSlipped", "Review which prayer or boundary needs stronger protection.").take(550),
            tomorrowTweak = json.optString("tomorrowTweak", "Anchor tomorrow around Fajr and one concrete boundary rule.").take(550)
        )
    }

    suspend fun analyzeProgress(
        period: String,
        plans: List<DailyPlan>,
        audits: List<EodAudit>
    ): GeneratedInsight {
        val planLines = plans.takeLast(30).joinToString("\n") { p ->
            val pDone = p.prayers.count { it.done }
            val mDone = p.mustDos.count { it.done }
            val aBroken = p.mustAvoids.count { it.done }
            "${p.dateKey}: score=${p.completionPercent}% prayers=$pDone/${p.prayers.size} mustDo=$mDone/${p.mustDos.size} avoidBroken=$aBroken"
        }
        val auditLines = audits.takeLast(14).joinToString("\n") { a ->
            "${a.dateKey}: mood=${a.mood} reflection=\"${a.reflection.take(80)}\""
        }
        val prompt = """
            Analyze this user's $period daily accountability logs (prayers, Must-Do obligations, and Must-Avoid boundaries).
            Daily logs:
            ${planLines.ifBlank { "No plans yet." }}
            Recent reflections:
            ${auditLines.ifBlank { "No reflections yet." }}
            Return strengths, dropOffPattern, nextFocus, and summary using clear modern examples.
        """.trimIndent()

        val json = streamJson(insightPrimary, insightFallback, prompt)
        return GeneratedInsight(
            strengths = json.optString("strengths", "").take(550),
            dropOffPattern = json.optString("dropOffPattern", "").take(550),
            nextFocus = json.optString("nextFocus", "").take(550),
            summary = json.optString("summary", "").take(900)
        )
    }

    suspend fun askAdvisor(
        history: List<AdvisorMessage>,
        question: String,
        languageName: String = "English"
    ): AdvisorReply {
        val trimmedHistory = history
            .filter { it.text.isNotBlank() }
            .takeLast(12)
            .dropWhile { it.role != "user" }
            .fold(mutableListOf<AdvisorMessage>()) { acc, msg ->
                val normalizedRole = if (msg.role == "model") "model" else "user"
                val prevRole = acc.lastOrNull()?.role
                if (normalizedRole != prevRole) {
                    acc.add(msg.copy(role = normalizedRole))
                }
                acc
            }
        // Gemini requires multiturn chat history to alternate and never end with a "user" turn
        // right before sendMessage(prompt) appends the new "user" turn (which caused HTTP 400
        // whenever a previous question had no reply yet, e.g. from web sync or a failed request).
        while (trimmedHistory.lastOrNull()?.role == "user") {
            trimmedHistory.removeAt(trimmedHistory.lastIndex)
        }
        val chatHistory = trimmedHistory.map { msg ->
            content(role = msg.role) {
                text(msg.text.trim())
            }
        }
        val prompt = """
            User question: $question
            Respond in $languageName with short, calm, practical modern guidance (3–5 short sentences or quick steps). Include an optional Quran reference in verseRef (e.g., 'Surah 41:34') if naturally helpful, or empty string otherwise.
        """.trimIndent()

        val raw = runWithFallback(advisorPrimary, advisorFallback) { model ->
            val chat = model.startChat(history = chatHistory)
            try {
                val buffer = StringBuilder()
                chat.sendMessageStream(prompt).collect { chunk ->
                    val delta = chunk.text
                    if (!delta.isNullOrEmpty()) buffer.append(delta)
                }
                val streamed = buffer.toString()
                if (streamed.isNotBlank()) {
                    streamed
                } else {
                    model.startChat(history = chatHistory).sendMessage(prompt).text.orEmpty()
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                if (!isRetryableStreamFailure(e)) throw e
                currentCoroutineContext().ensureActive()
                Log.w(TAG, "Advisor streaming failed (${causeSummary(e)}); retrying unary sendMessage", e)
                model.startChat(history = chatHistory).sendMessage(prompt).text.orEmpty()
            }
        }
        if (raw.isBlank()) throw IllegalStateException("Advisor returned an empty reply.")
        return parseAdvisorReply(raw)
    }

    private fun parseAdvisorReply(raw: String): AdvisorReply {
        val cleaned = raw.trim()
        return try {
            val json = JSONObject(cleaned)
            val replyText = json.optString("reply", "").trim().ifBlank { cleaned }
            AdvisorReply(
                text = replyText.take(3800),
                verseRef = json.optString("verseRef", "").trim().take(100)
            )
        } catch (_: Exception) {
            AdvisorReply(
                text = cleaned.take(3800),
                verseRef = ""
            )
        }
    }

    suspend fun translateGuide(guide: ItemGuide, targetLanguage: AppLanguage): ItemGuide {
        if (targetLanguage == AppLanguage.EN) return guide
        val payload = LearnMoreTranslator.buildCacheJson(guide, targetLanguage)
        val prompt = """
            Translate every string value in the JSON below (including every Quranic verse meaning in verseTranslations) into natural, faithful, idiomatic ${targetLanguage.englishName} (${targetLanguage.nativeName}).
            Preserve the exact JSON structure, array lengths, and element order.
            Do NOT add any Hadith, extra commentary, or new rules. Do NOT omit any item.
            Do NOT translate the word "Elwazn" if it appears, and keep any numeric Surah:Ayah citations intact (e.g., 2:45).
            Input JSON:
            $payload
        """.trimIndent()
        val json = streamJson(guideTranslatePrimary, guideTranslateFallback, prompt)
        return LearnMoreTranslator.applyTranslation(guide, json, targetLanguage)
    }
}
