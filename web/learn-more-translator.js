const CACHE_PREFIX = "elwazn_lm_cache_v2";

const STATIC_LANGS = new Set(["bn", "ar", "ur", "id", "fa"]);
const STATIC_GUIDE_PACKS = {};
const STATIC_PACK_PROMISES = {};

function cacheKey(guideId, lang) {
  return `${CACHE_PREFIX}:${lang}:${guideId}`;
}

export function hasStaticPack(lang) {
  return Boolean(lang && STATIC_LANGS.has(lang));
}

export async function ensureStaticGuidePack(lang) {
  if (!hasStaticPack(lang)) return null;
  if (STATIC_GUIDE_PACKS[lang]) return STATIC_GUIDE_PACKS[lang];
  if (STATIC_PACK_PROMISES[lang]) return STATIC_PACK_PROMISES[lang];
  const upper = lang.toUpperCase();
  const imports = [
    import(`./learn-more-${lang}-1.js`),
    import(`./learn-more-${lang}-2.js`)
  ];
  if (lang !== "ar") {
    imports.push(
      import(`./learn-more-verses-${lang}.js`).catch(() => null)
    );
  }
  const promise = Promise.all(imports)
    .then(([m1, m2, mv]) => {
      const p1 = m1[`LEARN_MORE_${upper}_1`] || {};
      const p2 = m2[`LEARN_MORE_${upper}_2`] || {};
      const verseMap = (mv && mv[`LEARN_MORE_VERSES_${upper}`]) || null;
      const combined = { ...p1, ...p2 };
      STATIC_GUIDE_PACKS[lang] = { entries: combined, verseMap };
      return STATIC_GUIDE_PACKS[lang];
    })
    .catch((err) => {
      delete STATIC_PACK_PROMISES[lang];
      throw err;
    });
  STATIC_PACK_PROMISES[lang] = promise;
  return promise;
}

export function getStaticTranslatedGuide(base, lang) {
  if (!base || !lang || lang === "en") return null;
  const pack = STATIC_GUIDE_PACKS[lang];
  if (!pack || !pack.entries || !pack.entries[base.id]) return null;
  const entry = pack.entries[base.id];
  const verseTranslations =
    lang === "ar"
      ? (Array.isArray(base.verses) ? base.verses.map(() => "") : [])
      : Array.isArray(entry.verseTranslations)
      ? entry.verseTranslations
      : pack.verseMap && Array.isArray(base.verses)
      ? base.verses.map((v) => pack.verseMap[v.translation] || v.translation)
      : null;
  return mergeTranslatedGuide(base, { ...entry, verseTranslations }, lang);
}

export function buildTranslatablePayload(guide, lang = "") {
  const isArabic = lang === "ar";
  return {
    title: guide.title || "",
    subtitle: guide.subtitle || "",
    overview: guide.overview || "",
    verseTranslations: isArabic
      ? []
      : Array.isArray(guide.verses)
      ? guide.verses.map((v) => v.translation || "")
      : [],
    verseLessons: Array.isArray(guide.verses) ? guide.verses.map((v) => v.lesson || "") : [],
    scenarios: Array.isArray(guide.scenarios)
      ? guide.scenarios.map((sc) => ({
          context: sc.context || "",
          title: sc.title || "",
          detail: sc.detail || "",
          response: sc.response || ""
        }))
      : [],
    practicalSteps: Array.isArray(guide.practicalSteps) ? guide.practicalSteps.slice() : [],
    resetNote: guide.resetNote || ""
  };
}

/**
 * Strictly locks arabicTitle, original Arabic Quranic script, and Surah:Ayah ref verbatim,
 * while translating all prose and Quranic verse meanings into the target language.
 * In Arabic mode ("ar"), hides redundant English verse translations completely.
 */
export function mergeTranslatedGuide(base, data, lang = "") {
  if (!data || typeof data !== "object") return base;
  const isArabic = lang === "ar";
  const lessons = Array.isArray(data.verseLessons) ? data.verseLessons : [];
  const translations = Array.isArray(data.verseTranslations) ? data.verseTranslations : [];
  const mergedVerses = Array.isArray(base.verses)
    ? base.verses.map((v, idx) => ({
        arabic: v.arabic,
        translation: isArabic
          ? ""
          : typeof translations[idx] === "string" && translations[idx].trim()
          ? translations[idx].trim()
          : v.translation,
        ref: v.ref,
        lesson: typeof lessons[idx] === "string" && lessons[idx].trim() ? lessons[idx].trim() : v.lesson
      }))
    : [];

  const scenariosIn = Array.isArray(data.scenarios) ? data.scenarios : [];
  const mergedScenarios = Array.isArray(base.scenarios)
    ? base.scenarios.map((sc, idx) => {
        const t = scenariosIn[idx];
        if (!t || typeof t !== "object") return sc;
        return {
          context: typeof t.context === "string" && t.context.trim() ? t.context.trim() : sc.context,
          title: typeof t.title === "string" && t.title.trim() ? t.title.trim() : sc.title,
          detail: typeof t.detail === "string" && t.detail.trim() ? t.detail.trim() : sc.detail,
          response: typeof t.response === "string" && t.response.trim() ? t.response.trim() : sc.response
        };
      })
    : [];

  const stepsIn = Array.isArray(data.practicalSteps) ? data.practicalSteps : [];
  const mergedSteps = Array.isArray(base.practicalSteps)
    ? base.practicalSteps.map((s, idx) =>
        typeof stepsIn[idx] === "string" && stepsIn[idx].trim() ? stepsIn[idx].trim() : s
      )
    : [];

  const mergedReset =
    !base.resetNote
      ? ""
      : typeof data.resetNote === "string" && data.resetNote.trim()
      ? data.resetNote.trim()
      : base.resetNote;

  return {
    id: base.id,
    categoryKey: base.categoryKey,
    categoryLabel: base.categoryLabel,
    arabicTitle: base.arabicTitle,
    title: typeof data.title === "string" && data.title.trim() ? data.title.trim() : base.title,
    subtitle: typeof data.subtitle === "string" && data.subtitle.trim() ? data.subtitle.trim() : base.subtitle,
    overview: typeof data.overview === "string" && data.overview.trim() ? data.overview.trim() : base.overview,
    verses: mergedVerses,
    scenarios: mergedScenarios,
    practicalSteps: mergedSteps,
    resetNote: mergedReset
  };
}

export function getCachedTranslatedGuide(base, lang) {
  if (!base || !lang || lang === "en") return base;
  const staticHit = getStaticTranslatedGuide(base, lang);
  if (staticHit) return staticHit;
  try {
    const raw = localStorage.getItem(cacheKey(base.id, lang));
    if (!raw) return null;
    const data = JSON.parse(raw);
    const vCount = Array.isArray(base.verses) ? base.verses.length : 0;
    const sCount = Array.isArray(base.scenarios) ? base.scenarios.length : 0;
    const pCount = Array.isArray(base.practicalSteps) ? base.practicalSteps.length : 0;
    if (lang !== "ar" && (!Array.isArray(data.verseTranslations) || data.verseTranslations.length !== vCount)) {
      return null;
    }
    if (!Array.isArray(data.verseLessons) || data.verseLessons.length !== vCount) return null;
    if (!Array.isArray(data.scenarios) || data.scenarios.length !== sCount) return null;
    if (!Array.isArray(data.practicalSteps) || data.practicalSteps.length !== pCount) return null;
    return mergeTranslatedGuide(base, data, lang);
  } catch (_) {
    return null;
  }
}

export function saveCachedTranslatedGuide(base, lang, translated) {
  if (!base || !lang || lang === "en") return;
  try {
    localStorage.setItem(cacheKey(base.id, lang), JSON.stringify(buildTranslatablePayload(translated, lang)));
  } catch (_) {
    // ignore quota/private-mode storage errors
  }
}

function parseJsonObject(raw) {
  const cleaned = String(raw || "")
    .replace(/^```json\s*/i, "")
    .replace(/^```\s*/i, "")
    .replace(/\s*```$/i, "")
    .trim();
  const start = cleaned.indexOf("{");
  const end = cleaned.lastIndexOf("}");
  return JSON.parse(start >= 0 && end > start ? cleaned.slice(start, end + 1) : cleaned);
}

export async function translateGuideWithModel(base, langMeta, primaryModel, fallbackModel) {
  const payload = JSON.stringify(buildTranslatablePayload(base, langMeta.code));
  const prompt = [
    `Translate every string value in the JSON below (including every Quranic verse meaning in verseTranslations) into natural, faithful, idiomatic ${langMeta.englishName} (${langMeta.nativeName}).`,
    "Return ONLY valid JSON matching the exact input structure, keys, array lengths, and element order.",
    "Do NOT add Hadith, extra commentary, or new rules. Do NOT omit any item.",
    'Do NOT translate the word "Elwazn" if it appears, and keep numeric Surah:Ayah citations intact (e.g., 2:45).',
    "Input JSON:",
    payload
  ].join("\n");

  let result;
  try {
    result = await primaryModel.generateContent(prompt);
  } catch (err) {
    if (!fallbackModel) throw err;
    result = await fallbackModel.generateContent(prompt);
  }
  const parsed = parseJsonObject(result?.response?.text?.() || "");
  const merged = mergeTranslatedGuide(base, parsed, langMeta.code);
  saveCachedTranslatedGuide(base, langMeta.code, merged);
  return merged;
}
