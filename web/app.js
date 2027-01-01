import { initializeApp } from "https://www.gstatic.com/firebasejs/12.1.0/firebase-app.js";
import {
  createUserWithEmailAndPassword,
  getAuth,
  GoogleAuthProvider,
  onAuthStateChanged,
  sendPasswordResetEmail,
  signInWithEmailAndPassword,
  signInWithPopup,
  signOut,
  updateProfile
} from "https://www.gstatic.com/firebasejs/12.1.0/firebase-auth.js";
import {
  addDoc,
  collection,
  doc,
  getDocs,
  getFirestore,
  limit,
  onSnapshot,
  orderBy,
  query,
  runTransaction,
  serverTimestamp,
  updateDoc,
  where,
  writeBatch
} from "https://www.gstatic.com/firebasejs/12.1.0/firebase-firestore.js";
import {
  firebaseConfig,
  FIRESTORE_DATABASE_ID,
  RECAPTCHA_SITE_KEY
} from "./firebase-config.js";
import {
  AVOID_SLIP_PENALTY_PCT,
  FOCUS_ACTION_REWARD_PCT,
  MUST_AVOID_RESET_THRESHOLD,
  MUST_DO_REWARD_PCT,
  PRAYER_REWARD_PCT,
  RAMADAN_ITEM_REWARD_PCT,
  RESET_TRIGGER_EXTRA_PENALTY_PCT,
  calculateScore,
  defaultFocusTasks,
  defaultMustAvoids,
  defaultMustDos,
  defaultPrayers,
  defaultRamadanItems,
  ensureChecklist,
  ramadanCategory
} from "./checklist-catalog.js";
import { localizeRamadanItem, ramadanText } from "./ramadan-i18n.js";
import { getLearnMoreGuide, lmText, renderLearnMoreView } from "./learn-more.js";
import { createPrayerRemindersController } from "./prayer-reminders-ui.js";
import {
  ensureStaticGuidePack,
  getCachedTranslatedGuide,
  hasStaticPack,
  translateGuideWithModel
} from "./learn-more-translator.js";
import {
  DO_YOU_KNOW_VERSES,
  getDykVerse,
  getSectionVerse
} from "./verses.js";
import {
  localizeChecklistUi,
  localizeEnergyLabel,
  localizeMustAvoidItem,
  localizeMustDoItem,
  localizePillarLabel,
  localizePrayerItem,
  localizeTaskItem
} from "./checklist-i18n.js";
import { getPreviewLocale } from "./preview-i18n.js";
import {
  LANGUAGES,
  applyDocumentLanguage,
  getLanguageMeta,
  loadSavedLang,
  saveLang,
  t
} from "./i18n.js";

const PILLARS = [
  { id: "MIND", label: "Mind & Reflection", short: "Mind", color: "#4B7A67" },
  { id: "INTEGRITY", label: "Integrity & Excellence", short: "Integrity", color: "#4A6B82" },
  { id: "FINANCE", label: "Financial Ethics", short: "Finance", color: "#B58932" },
  { id: "SPEECH", label: "Speech & Relationships", short: "Speech", color: "#8B6472" },
  { id: "BALANCE", label: "Balance & Health", short: "Balance", color: "#6C7D4C" }
];

const MILESTONES = [
  { percent: 10, title: "First Spark", subtitle: "You started showing up gently.", reward: "First Spark Badge" },
  { percent: 25, title: "Steady Rhythm", subtitle: "Small wins are becoming automatic.", reward: "Desert Sand Theme" },
  { percent: 50, title: "Balanced Core", subtitle: "Halfway toward calm daily alignment.", reward: "Calm Slate Theme" },
  { percent: 75, title: "Resilient Mind", subtitle: "Grace tokens keep momentum intact.", reward: "Golden Olive Theme" },
  { percent: 100, title: "Elwazn Mastery", subtitle: "Your compass works under real pressure.", reward: "Mastery Emblem" }
];

const BADGES = [
  { id: "first_spark", title: "First Anchor", desc: "Complete your first daily prayer or obligation" },
  { id: "3_day_momentum", title: "3-Day Steadiness", desc: "Keep a 3-day honest accountability streak" },
  { id: "all_five_prayers", title: "All 5 Prayers", desc: "Complete all 5 mandatory prayers in one day" },
  { id: "boundary_keeper", title: "Boundary Keeper", desc: "Finish a day with zero Must-Avoid slips" },
  { id: "honest_auditor", title: "Honest Auditor", desc: "Save an End-of-Day review" },
  { id: "calm_communicator", title: "Calm Speech", desc: "Honor speech & relationship habits consistently" },
  { id: "clean_steward", title: "Clean Steward", desc: "Practice fair financial stewardship" },
  { id: "mizan_balanced", title: "Balanced Core", desc: "Reach 50% Master Journey" }
];

const THEMES = [
  { id: "sage", name: "Soft Sage", subtitle: "Calming forest neutral", min: 0, swatch: "#3E6655" },
  { id: "sand", name: "Desert Sand", subtitle: "Warm grounded linen", min: 25, swatch: "#7D5D42" },
  { id: "slate", name: "Calm Slate", subtitle: "Clear coastal focus", min: 50, swatch: "#3B596A" },
  { id: "amber", name: "Golden Olive", subtitle: "Warm sunrise clarity", min: 75, swatch: "#666033" }
];

const ALLOWED_THEMES = new Set(["sage", "sand", "slate", "amber"]);
const ALLOWED_ENERGY = new Set(["LOW", "STEADY", "ENERGIZED"]);

const state = {
  user: null,
  profile: null,
  plans: [],
  audits: [],
  messages: [],
  insights: [],
  period: "WEEKLY",
  checklistFilter: "ALL",
  expandedId: null,
  auditMood: "STEADY",
  resetLoading: false,
  lang: loadSavedLang(),
  unsubscribers: []
};

function tr(key, fallback) {
  return t(state.lang, key, fallback);
}

const isConfigReady = Boolean(
  firebaseConfig.apiKey &&
  !firebaseConfig.apiKey.startsWith("YOUR_") &&
  firebaseConfig.projectId &&
  firebaseConfig.authDomain
);

let app = null;
let auth = null;
let db = null;
let webAiModel = null;
let webAiFallbackModel = null;
let webTranslateModel = null;
let webTranslateFallbackModel = null;
let webAiInitError = "";
let advisorThinking = false;
let isCreateEmailAccount = false;
let dykTimer = null;
let dykInitialTimer = null;
let dykLastIndex = -1;
let dykPaused = false;
const DYK_INTERVAL_MS = 60000;
const DYK_PREF_KEY = "elwazn_dyk_enabled";

function el(tag, className, text) {
  const node = document.createElement(tag);
  if (className) node.className = className;
  if (text !== undefined && text !== null) node.textContent = String(text);
  return node;
}

function clear(node) {
  while (node.firstChild) node.removeChild(node.firstChild);
}

let toastTimer = null;
function showToast(msg) {
  const t = document.getElementById("toast");
  t.textContent = msg;
  t.classList.remove("hidden");
  clearTimeout(toastTimer);
  toastTimer = setTimeout(() => t.classList.add("hidden"), 3200);
}

function setError(id, msg) {
  const node = document.getElementById(id);
  if (!msg) {
    node.textContent = "";
    node.classList.add("hidden");
    return;
  }
  node.textContent = msg;
  node.classList.remove("hidden");
}

function todayKey() {
  const d = new Date();
  const y = d.getFullYear();
  const m = String(d.getMonth() + 1).padStart(2, "0");
  const day = String(d.getDate()).padStart(2, "0");
  return `${y}-${m}-${day}`;
}

function daysAgoKey(days) {
  const d = new Date();
  d.setDate(d.getDate() - days);
  const y = d.getFullYear();
  const m = String(d.getMonth() + 1).padStart(2, "0");
  const day = String(d.getDate()).padStart(2, "0");
  return `${y}-${m}-${day}`;
}

function shortDayLabel(key) {
  const [y, m, d] = key.split("-").map(Number);
  const dt = new Date(y, m - 1, d);
  return dt.toLocaleDateString(undefined, { weekday: "short" });
}

function greetingForNow() {
  const h = new Date().getHours();
  if (h >= 4 && h <= 11) return tr("greet_morning", "Good morning");
  if (h >= 12 && h <= 16) return tr("greet_afternoon", "Good afternoon");
  return tr("greet_evening", "Good evening");
}

function pillarMeta(raw) {
  const key = String(raw || "MIND").toUpperCase();
  return PILLARS.find((p) => p.id === key) || PILLARS[0];
}

function getTodayPlan() {
  const tk = todayKey();
  return state.plans.find((p) => p.dateKey === tk) || null;
}

function getTodayAudit() {
  const tk = todayKey();
  return state.audits.find((a) => a.dateKey === tk) || null;
}

function applyTheme(themeId) {
  const safe = ALLOWED_THEMES.has(themeId) ? themeId : "sage";
  document.documentElement.setAttribute("data-theme", safe);
}

function teardownListeners() {
  state.unsubscribers.forEach((unsub) => {
    try {
      unsub();
    } catch (_) {
      // ignore teardown errors
    }
  });
  state.unsubscribers = [];
}

async function initFirebase() {
  if (!isConfigReady) {
    const notice = document.getElementById("config-notice");
    notice.textContent =
      "Setup needed: Add your Firebase Web apiKey and appId to web/firebase-config.js (from Firebase Console → Register a Web App in project gen-lang-client-0559334770). Both apps share the same Firestore database automatically.";
    notice.classList.remove("hidden");
    document.getElementById("btn-google-signin").disabled = true;
    document.getElementById("btn-email-submit").disabled = true;
    return;
  }

  const effectiveConfig = { ...firebaseConfig };
  if (!effectiveConfig.appId || effectiveConfig.appId.startsWith("YOUR_")) {
    delete effectiveConfig.appId;
  }

  app = initializeApp(effectiveConfig);
  auth = getAuth(app);
  db = getFirestore(app, FIRESTORE_DATABASE_ID);

  const ADVISOR_SYSTEM_INSTRUCTION =
    "You are Elwazn, a calm, clear, practical daily Quranic accountability and lifestyle coach for modern Muslims. Derive all ethical, spiritual, and lifestyle guidance strictly from the direct text and universal principles of the Quran. Never cite Hadith, classical dogma, or invent extra prohibitions (for example, the Quran prohibits taking/charging usury, not paying it in ordinary modern financial systems). Use concrete modern-day examples and short, practical, non-lecturing sentences.";

  if (effectiveConfig.apiKey && effectiveConfig.projectId) {
    if (!effectiveConfig.appId) {
      webAiModel = null;
      webAiFallbackModel = null;
      webTranslateModel = null;
      webTranslateFallbackModel = null;
      webAiInitError = "";
    } else {
      try {
        if (RECAPTCHA_SITE_KEY) {
          const { initializeAppCheck, ReCaptchaEnterpriseProvider } = await import(
            "https://www.gstatic.com/firebasejs/12.1.0/firebase-app-check.js"
          );
          initializeAppCheck(app, {
            provider: new ReCaptchaEnterpriseProvider(RECAPTCHA_SITE_KEY),
            isTokenAutoRefreshEnabled: true
          });
        }
        const { getAI, getGenerativeModel, GoogleAIBackend } = await import(
          "https://www.gstatic.com/firebasejs/12.1.0/firebase-ai.js"
        );
        const ai = getAI(app, { backend: new GoogleAIBackend() });
        // Free-tier-first: gemini-3.5-flash-lite requires no billing and maximizes free quota.
        webAiModel = getGenerativeModel(ai, {
          model: "gemini-3.5-flash-lite",
          systemInstruction: ADVISOR_SYSTEM_INSTRUCTION,
          generationConfig: { maxOutputTokens: 1024 }
        });
        webAiFallbackModel = getGenerativeModel(ai, {
          model: "gemini-4-hydrogen",
          systemInstruction: ADVISOR_SYSTEM_INSTRUCTION,
          generationConfig: { maxOutputTokens: 1024 }
        });
        webTranslateModel = getGenerativeModel(ai, {
          model: "gemini-3.5-flash-lite",
          generationConfig: {
            responseMimeType: "application/json",
            maxOutputTokens: 6144
          }
        });
        webTranslateFallbackModel = getGenerativeModel(ai, {
          model: "gemini-4-hydrogen",
          generationConfig: {
            responseMimeType: "application/json",
            maxOutputTokens: 6144
          }
        });
        webAiInitError = "";
      } catch (err) {
        webAiModel = null;
        webAiFallbackModel = null;
        webTranslateModel = null;
        webTranslateFallbackModel = null;
        const rawMsg = String(err?.message || "");
        webAiInitError = rawMsg.includes("no-app-id")
          ? ""
          : rawMsg || "Could not connect live guidance on web right now.";
      }
    }
  }

  document.getElementById("settings-db-id").textContent = FIRESTORE_DATABASE_ID;
  document.getElementById("advisor-ai-note").textContent = webAiModel
    ? "Live replies are connected and synced with the Elwazn Android app."
    : "Questions are saved and synced with the Elwazn Android app for instant replies.";

  onAuthStateChanged(auth, async (user) => {
    teardownListeners();
    state.user = user;
    if (!user) {
      activeLearnMore = null;
      const lmView = document.getElementById("learn-more-view");
      if (lmView) lmView.classList.add("hidden");
      stopDykRotation();
      document.getElementById("auth-view").classList.remove("hidden");
      document.getElementById("app-shell").classList.add("hidden");
      applyTheme("sage");
      return;
    }
    document.getElementById("auth-view").classList.add("hidden");
    document.getElementById("app-shell").classList.remove("hidden");
    setError("app-error", "");
    renderSectionVerses();
    startDykRotation();
    renderAll();
    try {
      await ensureProfileAndDemo(user);
    } catch (err) {
      setError("app-error", err?.message || "Could not finish initial sync. Live data will still try to connect.");
    } finally {
      subscribeAll(user.uid);
    }
  });
}

function starterTasks() {
  return defaultFocusTasks();
}

async function ensureProfileAndDemo(user) {
  const userRef = doc(db, "users", user.uid);
  const created = await runTransaction(db, async (tx) => {
    const snap = await tx.get(userRef);
    if (!snap.exists()) {
      const fallbackName =
        (user.displayName || "").trim() ||
        (user.email ? user.email.split("@")[0] : "") ||
        (user.phoneNumber || "") ||
        "Friend";
      const cleanName = fallbackName.slice(0, 80) || "Friend";
      tx.set(userRef, {
        userId: user.uid,
        displayName: cleanName,
        onboardingCompleted: true,
        pillars: { mind: 3, integrity: 3, finance: 3, speech: 3, balance: 3 },
        journeyPercent: 26,
        currentStreak: 5,
        graceTokens: 2,
        selectedThemeId: "sage",
        unlockedBadges: ["first_spark", "3_day_momentum", "honest_auditor"],
        demoDataLoaded: true,
        resetModeActive: false,
        ramadanModeEnabled: false,
        totalPenalties: 0,
        lastPenaltyDate: "",
        createdAt: serverTimestamp(),
        updatedAt: serverTimestamp()
      });
      return true;
    }
    return false;
  });
  if (created) {
    await seedDemoHistory(user.uid);
  }
  const tk = todayKey();
  const todayRef = doc(db, "users", user.uid, "daily_plans", tk);
  await runTransaction(db, async (tx) => {
    const snap = await tx.get(todayRef);
    if (!snap.exists()) {
      tx.set(todayRef, {
        userId: user.uid,
        dateKey: tk,
        tasks: starterTasks(),
        completionPercent: 0,
        energyLevel: "STEADY",
        demoSeeded: false,
        prayers: defaultPrayers(),
        mustDos: defaultMustDos(),
        mustAvoids: defaultMustAvoids(),
        ramadanItems: defaultRamadanItems(),
        resetModeActive: false,
        resetPenaltyApplied: false,
        penaltyPoints: 0,
        resetPlanSummary: "",
        resetFocusItems: [],
        createdAt: serverTimestamp(),
        updatedAt: serverTimestamp()
      });
    }
  });
}

async function seedDemoHistory(uid) {
  const pattern = [80, 100, 60, 80, 100, 40, 80, 100, 60, 100, 80, 60, 80, 100];
  const moods = ["STEADY", "ENERGIZED", "LOW", "STEADY", "ENERGIZED", "LOW", "STEADY"];
  const batch = writeBatch(db);
  for (let i = 14; i >= 1; i--) {
    const idx = 14 - i;
    const dateKey = daysAgoKey(i);
    const pct = pattern[idx % pattern.length];
    const doneCount = Math.round(pct / 20);
    const mood = moods[idx % moods.length];
    const tasks = starterTasks().map((t, tIdx) => ({
      ...t,
      id: `demo_${dateKey}_${tIdx}`,
      done: (tIdx + idx) % 5 < doneCount
    }));
    const pTarget = pct >= 100 ? 5 : pct >= 60 ? 4 : 3;
    const prayers = defaultPrayers().map((p, pIdx) => ({ ...p, done: pIdx < pTarget }));
    const mTarget = Math.max(3, Math.min(10, Math.floor(pct / 10)));
    const mustDos = defaultMustDos().map((m, mIdx) => ({ ...m, done: mIdx < mTarget }));
    const avoidBroken = pct <= 40 ? 2 : pct <= 60 ? 1 : 0;
    const mustAvoids = defaultMustAvoids().map((a, aIdx) => ({
      ...a,
      done: (aIdx === idx % 12 && avoidBroken >= 1) || (aIdx === (idx + 3) % 12 && avoidBroken >= 2)
    }));
    const score = calculateScore(prayers, mustDos, mustAvoids);

    batch.set(doc(db, "users", uid, "daily_plans", dateKey), {
      userId: uid,
      dateKey,
      tasks,
      completionPercent: score.completionPercent,
      energyLevel: mood,
      demoSeeded: true,
      prayers,
      mustDos,
      mustAvoids,
      resetModeActive: score.needsReset,
      resetPenaltyApplied: score.needsReset,
      penaltyPoints: score.penaltyPoints,
      resetPlanSummary: "",
      resetFocusItems: [],
      createdAt: serverTimestamp(),
      updatedAt: serverTimestamp()
    });
    batch.set(doc(db, "users", uid, "eod_audits", dateKey), {
      userId: uid,
      dateKey,
      mood,
      reflection: "Synced check-in from demo history.",
      completedCount: doneCount,
      missedCount: 5 - doneCount,
      completionPercent: score.completionPercent,
      whatNailed: "You protected your daily prayer anchors.",
      whatSlipped: avoidBroken > 0 ? "A Must-Avoid boundary needed tighter guardrails." : "Minor schedule drift mid-afternoon.",
      tomorrowTweak: "Prepare tomorrow's key boundary before morning messages.",
      demoSeeded: true,
      prayersDoneCount: pTarget,
      prayersTotal: 5,
      mustDosDoneCount: mTarget,
      mustDosTotal: 10,
      mustAvoidBrokenCount: avoidBroken,
      penaltyApplied: score.needsReset,
      createdAt: serverTimestamp(),
      updatedAt: serverTimestamp()
    });
  }
  await batch.commit();
}

function subscribeAll(uid) {
  const onErr = (err) => setError("app-error", err?.message || "Sync interrupted.");

  state.unsubscribers.push(
    onSnapshot(doc(db, "users", uid), (snap) => {
      state.profile = snap.exists() ? snap.data() : null;
      if (state.profile) applyTheme(state.profile.selectedThemeId);
      renderAll();
    }, onErr)
  );

  state.unsubscribers.push(
    onSnapshot(
      query(collection(db, "users", uid, "daily_plans"), orderBy("dateKey", "desc"), limit(35)),
      (snap) => {
        state.plans = snap.docs.map((d) => d.data()).sort((a, b) => a.dateKey.localeCompare(b.dateKey));
        renderAll();
      },
      onErr
    )
  );

  state.unsubscribers.push(
    onSnapshot(
      query(collection(db, "users", uid, "eod_audits"), orderBy("dateKey", "desc"), limit(35)),
      (snap) => {
        state.audits = snap.docs.map((d) => d.data()).sort((a, b) => a.dateKey.localeCompare(b.dateKey));
        renderAudit();
      },
      onErr
    )
  );

  state.unsubscribers.push(
    onSnapshot(
      query(collection(db, "users", uid, "advisor_messages"), orderBy("createdAt", "asc"), limit(60)),
      (snap) => {
        state.messages = snap.docs.map((d) => ({ docId: d.id, ...d.data() }));
        renderAdvisor();
      },
      onErr
    )
  );

  state.unsubscribers.push(
    onSnapshot(collection(db, "users", uid, "insights"), (snap) => {
      state.insights = snap.docs.map((d) => d.data());
      renderProgress();
    }, onErr)
  );
}

function renderAll() {
  renderToday();
  renderAudit();
  renderProgress();
  renderRewards();
  renderAdvisor();
  const toggle = document.getElementById("toggle-demo");
  if (state.profile) toggle.checked = Boolean(state.profile.demoDataLoaded);
  const ramadanToggle = document.getElementById("toggle-ramadan-mode");
  if (ramadanToggle && state.profile) ramadanToggle.checked = Boolean(state.profile.ramadanModeEnabled);
}

function makeSectionHeader(title, subtitle, badgeText, isWarning = false) {
  const head = el("div", "section-head");
  const left = el("div");
  left.appendChild(el("h3", isWarning ? "section-title-warn" : "", title));
  left.appendChild(el("p", "section-sub", subtitle));
  const pill = el("span", `badge-pill${isWarning ? " warning" : ""}`, badgeText);
  head.append(left, pill);
  return head;
}

let activeLearnMore = null;
let savedScrollY = 0;
let learnMoreReqSeq = 0;

function renderActiveLearnMore() {
  const lmView = document.getElementById("learn-more-view");
  if (!lmView || !activeLearnMore) return;
  const { id, fallback } = activeLearnMore;
  const lang = state.lang;
  const baseGuide = getLearnMoreGuide(id, fallback);
  const onBack = () => closeLearnMore(false);
  const reqId = ++learnMoreReqSeq;

  if (lang === "en") {
    renderLearnMoreView(lmView, baseGuide, lang, onBack);
    return;
  }

  const cached = getCachedTranslatedGuide(baseGuide, lang);
  if (cached) {
    renderLearnMoreView(lmView, cached, lang, onBack);
    return;
  }

  if (hasStaticPack(lang)) {
    renderLearnMoreView(lmView, baseGuide, lang, onBack, { isTranslating: true });
    ensureStaticGuidePack(lang)
      .then(() => {
        if (reqId !== learnMoreReqSeq || !activeLearnMore) return;
        const resolved = getCachedTranslatedGuide(baseGuide, lang) || baseGuide;
        renderLearnMoreView(lmView, resolved, state.lang, onBack);
      })
      .catch(() => {
        if (reqId !== learnMoreReqSeq || !activeLearnMore) return;
        renderLearnMoreView(lmView, baseGuide, state.lang, onBack);
      });
    return;
  }

  if (!webTranslateModel) {
    renderLearnMoreView(lmView, baseGuide, lang, onBack);
    return;
  }

  renderLearnMoreView(lmView, baseGuide, lang, onBack, { isTranslating: true });
  const langMeta = getLanguageMeta(lang);
  translateGuideWithModel(baseGuide, langMeta, webTranslateModel, webTranslateFallbackModel)
    .then((translated) => {
      if (reqId !== learnMoreReqSeq || !activeLearnMore) return;
      renderLearnMoreView(lmView, translated, state.lang, onBack);
    })
    .catch((err) => {
      if (reqId !== learnMoreReqSeq || !activeLearnMore) return;
      renderLearnMoreView(lmView, baseGuide, state.lang, onBack, {
        error: err?.message || "Could not translate guide right now.",
        onRetry: () => renderActiveLearnMore()
      });
    });
}

function openLearnMore(id, fallback = {}) {
  const lmView = document.getElementById("learn-more-view");
  const appShell = document.getElementById("app-shell");
  if (!lmView || !appShell) return;
  savedScrollY = window.scrollY || 0;
  activeLearnMore = { id, fallback };
  appShell.classList.add("hidden");
  lmView.classList.remove("hidden");
  renderActiveLearnMore();
  window.scrollTo({ top: 0, behavior: "auto" });
  const targetHash = `#guide/${encodeURIComponent(id)}`;
  if (window.location.hash !== targetHash) {
    history.pushState({ learnMoreId: id }, "", targetHash);
  }
}

function closeLearnMore(fromHistory = false) {
  const lmView = document.getElementById("learn-more-view");
  const appShell = document.getElementById("app-shell");
  if (!activeLearnMore && (!lmView || lmView.classList.contains("hidden"))) return;
  learnMoreReqSeq += 1;
  activeLearnMore = null;
  if (lmView) lmView.classList.add("hidden");
  if (state.user && appShell) appShell.classList.remove("hidden");
  if (!fromHistory && window.location.hash.startsWith("#guide/")) {
    history.replaceState(null, "", window.location.pathname + window.location.search);
  }
  requestAnimationFrame(() => window.scrollTo({ top: savedScrollY, behavior: "auto" }));
}

function makeLearnMoreBtn(id, fallback) {
  const btn = el("button", "btn-learn-more", `${lmText(state.lang, "learn_more")} →`);
  btn.type = "button";
  btn.setAttribute("data-learn-more-id", id);
  btn.addEventListener("click", (e) => {
    e.stopPropagation();
    openLearnMore(id, fallback);
  });
  return btn;
}

function renderToday() {
  const profile = state.profile;
  const rawPlan = getTodayPlan();
  const plan = rawPlan
    ? ensureChecklist(rawPlan)
    : state.user
    ? ensureChecklist({ dateKey: todayKey(), energyLevel: "STEADY" })
    : null;
  const prayers = plan ? plan.prayers : [];
  const mustDos = plan ? plan.mustDos : [];
  const mustAvoids = plan ? plan.mustAvoids : [];
  const tasks = plan ? plan.tasks : [];
  const brokenAvoids = mustAvoids.filter((a) => Boolean(a.done));
  const score = calculateScore(prayers, mustDos, mustAvoids);

  const name = (profile?.displayName || state.user?.displayName || "Friend").split(" ")[0];
  document.getElementById("greeting-label").textContent = greetingForNow();
  document.getElementById("greeting-name").textContent = `${tr("salam_prefix", "Salam,")} ${name}`;
  document.getElementById("streak-pill").textContent = `${profile?.currentStreak ?? 0} ${tr("streak_suffix", "day streak")}`;
  document.getElementById("grace-pill").textContent = `${profile?.graceTokens ?? 2} ${tr("grace_suffix", "Grace")}`;

  const resetActive = Boolean(plan && (plan.resetModeActive || score.needsReset || profile?.resetModeActive));
  document.getElementById("reset-badge-pill").classList.toggle("hidden", !resetActive);
  document.getElementById("reset-badge-pill").textContent = tr("reset_active", "Reset Active");

  const totalPenalties = Number(profile?.totalPenalties ?? 0);
  const penPill = document.getElementById("penalties-pill");
  penPill.classList.toggle("hidden", totalPenalties <= 0);
  penPill.textContent = `${totalPenalties} ${tr("resets_suffix", "Resets")}`;

  const pct = Math.max(0, Math.min(100, Number(profile?.journeyPercent ?? 0)));
  document.getElementById("journey-label").textContent = `${pct}% ${tr("to_mastery", "to Mastery")}`;
  document.getElementById("journey-fill").style.width = `${Math.max(2, pct)}%`;

  const circumference = 314.16;
  const arc = document.getElementById("today-ring-arc");
  arc.style.strokeDashoffset = String(circumference * (1 - score.completionPercent / 100));
  arc.classList.toggle("warning", score.needsReset);
  document.getElementById("today-ring-pct").textContent = `${score.completionPercent}%`;
  document.getElementById("today-ring-pct").style.color = score.needsReset ? "var(--error)" : "var(--primary)";
  document.getElementById("today-ring-count").textContent =
    score.penaltyPoints > 0 ? `-${score.penaltyPoints}%` : tr("today_word", "Today");

  document.getElementById("today-pace-subtitle").textContent =
    `${tr("prayers_word", "Prayers")} ${score.prayersDone}/${score.prayersTotal} • ${tr("mustdo_word", "Must-Do")} ${score.mustDosDone}/${score.mustDosTotal}`;
  const boundaryNode = document.getElementById("today-boundary-status");
  boundaryNode.textContent =
    score.avoidBrokenCount === 0
      ? `${tr("boundaries_clear", "Boundaries clear:")} ${score.avoidTotal}/${score.avoidTotal}`
      : `${tr("slips_label", "Must-Avoid slips:")} ${score.avoidBrokenCount} (${MUST_AVOID_RESET_THRESHOLD})`;
  boundaryNode.style.color = score.avoidBrokenCount > 0 ? "var(--error)" : "var(--primary)";

  const energy = ALLOWED_ENERGY.has(plan?.energyLevel) ? plan.energyLevel : "STEADY";
  document.querySelectorAll("#tab-today .chip[data-energy]").forEach((btn) => {
    btn.classList.toggle("active", btn.dataset.energy === energy);
  });

  // Reset Plan Banner
  const resetBanner = document.getElementById("reset-plan-banner");
  resetBanner.classList.toggle("hidden", !resetActive);
  if (resetActive && plan) {
    document.getElementById("reset-banner-sub").textContent =
      `${localizeChecklistUi("reset_sub", "Accountability setback applied. Focus on stopping the triggers below.", state.lang)} (-${score.penaltyPoints}%)`;
    const chipRow = document.getElementById("reset-broken-chips");
    clear(chipRow);
    brokenAvoids.forEach((a) => {
      const la = localizeMustAvoidItem(a, state.lang);
      chipRow.appendChild(el("span", "reset-chip", la.title));
    });

    const planBox = document.getElementById("reset-plan-box");
    const hasSummary = Boolean(plan.resetPlanSummary);
    planBox.classList.toggle("hidden", !hasSummary);
    if (hasSummary) {
      document.getElementById("reset-plan-summary").textContent = plan.resetPlanSummary;
      const focusList = document.getElementById("reset-focus-list");
      clear(focusList);
      plan.resetFocusItems.forEach((step) => focusList.appendChild(el("li", "", step)));
    }

    const buildBtn = document.getElementById("btn-build-reset");
    buildBtn.disabled = state.resetLoading;
    buildBtn.textContent = state.resetLoading
      ? "..."
      : hasSummary
      ? tr("btn_refresh_reset", "Refresh Reset Plan")
      : tr("btn_build_reset", "Build Reset Plan");

    document
      .getElementById("btn-exit-reset")
      .classList.toggle("hidden", brokenAvoids.length >= MUST_AVOID_RESET_THRESHOLD);
  }

  const ramadanEnabled = Boolean(profile?.ramadanModeEnabled);
  if (!ramadanEnabled && state.checklistFilter === "RAMADAN") {
    state.checklistFilter = "ALL";
  }

  const quickBar = document.getElementById("btn-toggle-ramadan-quick");
  if (quickBar) {
    quickBar.classList.toggle("active", ramadanEnabled);
    quickBar.setAttribute("aria-pressed", ramadanEnabled ? "true" : "false");
    const qTitle = document.getElementById("ramadan-quick-title");
    const qSub = document.getElementById("ramadan-quick-sub");
    const qPill = document.getElementById("ramadan-quick-pill");
    if (qTitle) qTitle.textContent = ramadanText(state.lang, "toggle_title");
    if (qSub) qSub.textContent = ramadanText(state.lang, ramadanEnabled ? "quick_cta_on" : "quick_cta_off");
    if (qPill) qPill.textContent = ramadanText(state.lang, ramadanEnabled ? "on_label" : "off_label");
  }

  const ramadanFilterChip = document.getElementById("filter-chip-ramadan");
  if (ramadanFilterChip) {
    ramadanFilterChip.classList.toggle("hidden", !ramadanEnabled);
  }

  document.querySelectorAll("#checklist-filters .chip").forEach((btn) => {
    btn.classList.toggle("active", btn.dataset.filter === state.checklistFilter);
  });

  const sections = document.getElementById("today-checklist-sections");
  clear(sections);
  if (!plan) {
    sections.appendChild(
      el("p", "muted", localizeChecklistUi("preparing", "Preparing your daily Quranic checklist...", state.lang))
    );
    return;
  }

  const energyLabel = localizeEnergyLabel(
    energy,
    energy.charAt(0) + energy.slice(1).toLowerCase(),
    state.lang
  );
  if (!rawPlan) {
    const syncNote = el(
      "p",
      "section-sub",
      localizeChecklistUi("syncing_note", "Syncing your account checklist — you can start checking actions right away.", state.lang)
    );
    sections.appendChild(syncNote);
  }

  // 0. Dedicated Ramadan Checklist (shown when Ramadan Mode is enabled)
  if (ramadanEnabled && (state.checklistFilter === "ALL" || state.checklistFilter === "RAMADAN")) {
    const rmItems = Array.isArray(plan.ramadanItems) && plan.ramadanItems.length
      ? plan.ramadanItems
      : defaultRamadanItems();
    const rmDone = rmItems.filter((r) => Boolean(r.done)).length;
    sections.appendChild(
      makeSectionHeader(
        ramadanText(state.lang, "section_title"),
        `${rmDone}/${rmItems.length} ${tr("done_word", "Done")} • ${ramadanText(state.lang, "section_sub")}`,
        `+${RAMADAN_ITEM_REWARD_PCT}% ${tr("each_word", "each")}`
      )
    );
    const banner = el("div", "ramadan-verse-banner");
    const bAr = el("p", "calligraphy ramadan-verse-ar", ramadanText(state.lang, "verse_ar"));
    bAr.setAttribute("lang", "ar");
    bAr.setAttribute("dir", "rtl");
    banner.appendChild(bAr);
    banner.appendChild(el("p", "ramadan-verse-tr", `“${ramadanText(state.lang, "verse_tr")}”`));
    banner.appendChild(el("span", "ramadan-verse-ref", ramadanText(state.lang, "verse_ref")));
    sections.appendChild(banner);

    rmItems.forEach((rawRm) => {
      const item = localizeRamadanItem(rawRm, state.lang);
      const catKey = ramadanCategory(item.id);
      const catClass = catKey.toLowerCase();
      const catLabel = ramadanText(state.lang, `cat_${catClass}`);
      const card = el("div", `task-card ramadan-card${item.done ? " done" : ""}`);
      const row = el("div", "task-row");
      const checkBtn = el("button", `task-check${item.done ? " checked" : ""}`, item.done ? "✓" : "");
      checkBtn.type = "button";
      checkBtn.setAttribute("aria-label", item.done ? `${tr("done_word", "Done")}: ${item.title}` : item.title);
      checkBtn.setAttribute("aria-pressed", item.done ? "true" : "false");
      checkBtn.addEventListener("click", () => toggleRamadanItem(plan, item.id));

      const main = el("div", "task-main");
      main.addEventListener("click", () => {
        state.expandedId = state.expandedId === item.id ? null : item.id;
        renderToday();
      });
      main.appendChild(el("p", "task-title", item.title));
      main.appendChild(el("span", `ramadan-cat-tag ${catClass}`, catLabel));

      row.append(
        checkBtn,
        main,
        el("span", `status-tag${item.done ? "" : " pending"}`, item.done ? tr("done_word", "Done") : `+${RAMADAN_ITEM_REWARD_PCT}%`)
      );
      card.appendChild(row);

      if (state.expandedId === item.id) {
        const detail = el("div", "task-detail");
        if (item.modernExample) detail.appendChild(el("p", "", item.modernExample));
        if (item.verseRef) detail.appendChild(el("span", "verse-pill", item.verseRef));
        detail.appendChild(
          makeLearnMoreBtn(item.id, {
            title: item.title,
            summary: item.modernExample,
            verseRef: item.verseRef,
            categoryKey: catClass
          })
        );
        card.appendChild(detail);
      }
      sections.appendChild(card);
    });
  }

  // 1. Focus / Recovery Actions (immediately below Energy selector)
  if (state.checklistFilter === "ALL" || state.checklistFilter === "FOCUS") {
    sections.appendChild(
      makeSectionHeader(
        resetActive ? tr("sec_recovery_focus", "Recovery Focus Actions") : tr("sec_focus", "Today's Focus Actions"),
        `${energyLabel} • ${tasks.filter((t) => t.done).length}/${tasks.length} ${tr("done_word", "Done")}`,
        `+${FOCUS_ACTION_REWARD_PCT}% ${tr("each_word", "each")}`
      )
    );
    tasks.forEach((rawTask) => {
      const task = localizeTaskItem(rawTask, state.lang);
      const meta = pillarMeta(task.pillar);
      const card = el("div", `task-card${task.done ? " done" : ""}`);
      const row = el("div", "task-row");
      const checkBtn = el("button", `task-check${task.done ? " checked" : ""}`, task.done ? "✓" : "");
      checkBtn.type = "button";
      checkBtn.setAttribute(
        "aria-label",
        task.done ? `${tr("done_word", "Done")}: ${task.title}` : task.title
      );
      checkBtn.setAttribute("aria-pressed", task.done ? "true" : "false");
      checkBtn.addEventListener("click", () => toggleTask(plan, task.id));

      const main = el("div", "task-main");
      main.addEventListener("click", () => {
        state.expandedId = state.expandedId === task.id ? null : task.id;
        renderToday();
      });
      main.appendChild(el("p", "task-title", task.title));
      const tag = el("span", "pillar-tag", localizePillarLabel(meta.id, meta.short, state.lang));
      tag.style.color = meta.color;
      main.appendChild(tag);

      row.append(
        checkBtn,
        main,
        el("span", `status-tag${task.done ? "" : " pending"}`, task.done ? tr("done_word", "Done") : `+${FOCUS_ACTION_REWARD_PCT}%`)
      );
      card.appendChild(row);

      if (state.expandedId === task.id) {
        const detail = el("div", "task-detail");
        if (task.takeaway) detail.appendChild(el("p", "", task.takeaway));
        if (task.verseRef) detail.appendChild(el("span", "verse-pill", task.verseRef));
        detail.appendChild(
          makeLearnMoreBtn(task.id, {
            title: task.title,
            summary: task.takeaway,
            verseRef: task.verseRef,
            categoryKey: "focus"
          })
        );
        card.appendChild(detail);
      }
      sections.appendChild(card);
    });
  }

  // 2. Mandatory Prayers
  if (state.checklistFilter === "ALL" || state.checklistFilter === "PRAYERS") {
    sections.appendChild(
      makeSectionHeader(tr("sec_prayers", "Mandatory Prayers"), `${score.prayersDone}/${score.prayersTotal} ${tr("prayed_word", "Prayed")}`, `+${PRAYER_REWARD_PCT}% ${tr("each_word", "each")}`)
    );
    const pCard = el("div", `prayer-card${score.prayersDone === score.prayersTotal && score.prayersTotal > 0 ? " complete" : ""}`);
    prayers.forEach((rawP) => {
      const p = localizePrayerItem(rawP, state.lang);
      const wrap = el("div", "prayer-row");
      const row = el("div", "task-row");
      const checkBtn = el("button", `task-check${p.done ? " checked" : ""}`, p.done ? "✓" : "");
      checkBtn.type = "button";
      checkBtn.setAttribute("aria-label", p.done ? `${p.name} ${tr("prayed_word", "Prayed")}` : p.name);
      checkBtn.addEventListener("click", () => togglePrayer(plan, p.id));

      const main = el("div", "task-main");
      main.addEventListener("click", () => {
        state.expandedId = state.expandedId === p.id ? null : p.id;
        renderToday();
      });
      main.appendChild(el("p", "task-title", p.name));
      main.appendChild(el("span", "section-sub", p.windowLabel));

      const tag = el("span", `status-tag${p.done ? "" : " pending"}`, p.done ? tr("prayed_word", "Prayed") : `+${PRAYER_REWARD_PCT}%`);
      row.append(checkBtn, main, tag);
      wrap.appendChild(row);

      if (state.expandedId === p.id) {
        const detail = el("div", "task-detail");
        if (p.modernTip) detail.appendChild(el("p", "", p.modernTip));
        if (p.verseRef) detail.appendChild(el("span", "verse-pill", p.verseRef));
        detail.appendChild(
          makeLearnMoreBtn(p.id, {
            title: p.name,
            summary: p.modernTip,
            verseRef: p.verseRef,
            categoryKey: "prayer"
          })
        );
        wrap.appendChild(detail);
      }
      pCard.appendChild(wrap);
    });
    sections.appendChild(pCard);
  }

  // 2. Must-Avoid Checklist
  if (state.checklistFilter === "ALL" || state.checklistFilter === "MUST_AVOID") {
    sections.appendChild(
      makeSectionHeader(
        tr("sec_avoid", "Did I break any Must-Avoid?"),
        score.avoidBrokenCount === 0
          ? `${tr("boundaries_clear", "Boundaries clear:")} ${score.avoidTotal}/${score.avoidTotal}`
          : `${score.avoidBrokenCount} • ${MUST_AVOID_RESET_THRESHOLD}+ ${tr("reset_active", "Reset Active")}`,
        `-${AVOID_SLIP_PENALTY_PCT}% ${tr("slip_word", "Slip")}`,
        true
      )
    );
    const resetPrefix = localizeChecklistUi("reset_step", "Reset step:", state.lang);
    mustAvoids.forEach((rawItem) => {
      const item = localizeMustAvoidItem(rawItem, state.lang);
      const broken = Boolean(item.done);
      const card = el("div", `avoid-card${broken ? " broken" : ""}`);
      const row = el("div", "task-row");
      row.style.alignItems = "flex-start";

      const checkBtn = el("button", `avoid-check${broken ? " broken" : ""}`, broken ? "!" : "○");
      checkBtn.type = "button";
      checkBtn.setAttribute("aria-label", broken ? `${tr("clear_word", "Clear")}: ${item.title}` : `${tr("slip_word", "Slip")}: ${item.title}`);
      checkBtn.addEventListener("click", () => toggleMustAvoid(plan, item.id));

      const main = el("div", "task-main");
      main.addEventListener("click", () => {
        state.expandedId = state.expandedId === item.id ? null : item.id;
        renderToday();
      });

      const titleRow = el("div", "row-between");
      titleRow.style.gap = "8px";
      titleRow.appendChild(el("p", "task-title", item.title));
      titleRow.appendChild(el("span", `status-tag${broken ? " slip" : ""}`, broken ? `${tr("slip_word", "Slip")} -${AVOID_SLIP_PENALTY_PCT}%` : tr("clear_word", "Clear")));
      main.appendChild(titleRow);

      row.append(checkBtn, main);
      card.appendChild(row);

      if (state.expandedId === item.id || broken) {
        const detail = el("div", "task-detail");
        if (item.modernExample) detail.appendChild(el("p", "avoid-example", item.modernExample));
        if (item.resetTip) detail.appendChild(el("div", "reset-tip-box", `${resetPrefix} ${item.resetTip}`));
        if (item.verseRef) detail.appendChild(el("span", "verse-pill", item.verseRef));
        detail.appendChild(
          makeLearnMoreBtn(item.id, {
            title: item.title,
            summary: item.modernExample,
            verseRef: item.verseRef,
            categoryKey: "must_avoid"
          })
        );
        card.appendChild(detail);
      }
      sections.appendChild(card);
    });
  }

  // 3. Must-Do Checklist
  if (state.checklistFilter === "ALL" || state.checklistFilter === "MUST_DO") {
    sections.appendChild(
      makeSectionHeader(tr("sec_mustdo", "Daily Must-Do Checklist"), `${score.mustDosDone}/${score.mustDosTotal} ${tr("done_word", "Done")}`, `+${MUST_DO_REWARD_PCT}% ${tr("each_word", "each")}`)
    );
    mustDos.forEach((rawItem) => {
      const item = localizeMustDoItem(rawItem, state.lang);
      const meta = pillarMeta(item.pillar);
      const card = el("div", `task-card${item.done ? " done" : ""}`);
      const row = el("div", "task-row");
      const checkBtn = el("button", `task-check${item.done ? " checked" : ""}`, item.done ? "✓" : "");
      checkBtn.type = "button";
      checkBtn.setAttribute("aria-label", item.done ? `${tr("done_word", "Done")}: ${item.title}` : item.title);
      checkBtn.addEventListener("click", () => toggleMustDo(plan, item.id));

      const main = el("div", "task-main");
      main.addEventListener("click", () => {
        state.expandedId = state.expandedId === item.id ? null : item.id;
        renderToday();
      });
      main.appendChild(el("p", "task-title", item.title));
      const tag = el("span", "pillar-tag", localizePillarLabel(meta.id, meta.short, state.lang));
      tag.style.color = meta.color;
      main.appendChild(tag);

      row.append(checkBtn, main, el("span", `status-tag${item.done ? "" : " pending"}`, item.done ? tr("done_word", "Done") : `+${MUST_DO_REWARD_PCT}%`));
      card.appendChild(row);

      if (state.expandedId === item.id) {
        const detail = el("div", "task-detail");
        if (item.modernExample) detail.appendChild(el("p", "", item.modernExample));
        if (item.verseRef) detail.appendChild(el("span", "verse-pill", item.verseRef));
        detail.appendChild(
          makeLearnMoreBtn(item.id, {
            title: item.title,
            summary: item.modernExample,
            verseRef: item.verseRef,
            categoryKey: "must_do"
          })
        );
        card.appendChild(detail);
      }
      sections.appendChild(card);
    });
  }
}

async function persistChecklistUpdate(plan, prayers, mustDos, mustAvoids, journeyDelta, newBadges = []) {
  if (!state.user || !plan) return null;
  const uid = state.user.uid;
  const planRef = doc(db, "users", uid, "daily_plans", plan.dateKey);
  const profileRef = doc(db, "users", uid);
  const score = calculateScore(prayers, mustDos, mustAvoids);

  return runTransaction(db, async (tx) => {
    const planSnap = await tx.get(planRef);
    const profileSnap = await tx.get(profileRef);
    const existingResetApplied = planSnap.exists() ? Boolean(planSnap.data().resetPenaltyApplied) : false;
    const existingPlanResetMode = planSnap.exists() ? Boolean(planSnap.data().resetModeActive) : false;
    const resetTriggeredNow = score.needsReset && !existingResetApplied;
    const nextResetApplied = existingResetApplied || resetTriggeredNow;
    const nextPlanResetMode = score.needsReset || existingPlanResetMode;

    const currentPct = profileSnap.exists() ? Number(profileSnap.data().journeyPercent || 0) : 0;
    const extraPenalty = resetTriggeredNow ? RESET_TRIGGER_EXTRA_PENALTY_PCT : 0;
    const nextPct = Math.max(0, Math.min(100, currentPct + journeyDelta - extraPenalty));
    const currentStreak = profileSnap.exists() ? Number(profileSnap.data().currentStreak || 0) : 0;
    const nextStreak = resetTriggeredNow ? 0 : currentStreak;
    const totalPenalties = profileSnap.exists() ? Number(profileSnap.data().totalPenalties || 0) : 0;
    const nextPenalties = resetTriggeredNow ? Math.min(10000, totalPenalties + 1) : totalPenalties;

    const badges = new Set(profileSnap.exists() && Array.isArray(profileSnap.data().unlockedBadges) ? profileSnap.data().unlockedBadges : []);
    newBadges.forEach((b) => badges.add(b));
    if (nextPct >= 10) badges.add("first_spark");
    if (nextPct >= 50) badges.add("mizan_balanced");
    if (score.prayersTotal > 0 && score.prayersDone === score.prayersTotal) badges.add("all_five_prayers");

    if (planSnap.exists()) {
      tx.update(planRef, {
        prayers,
        mustDos,
        mustAvoids,
        completionPercent: score.completionPercent,
        penaltyPoints: score.penaltyPoints,
        resetModeActive: nextPlanResetMode,
        resetPenaltyApplied: nextResetApplied,
        demoSeeded: false,
        updatedAt: serverTimestamp()
      });
    } else {
      tx.set(planRef, {
        userId: uid,
        dateKey: plan.dateKey,
        tasks: starterTasks(),
        prayers,
        mustDos,
        mustAvoids,
        completionPercent: score.completionPercent,
        energyLevel: "STEADY",
        penaltyPoints: score.penaltyPoints,
        resetModeActive: nextPlanResetMode,
        resetPenaltyApplied: nextResetApplied,
        resetPlanSummary: "",
        resetFocusItems: [],
        demoSeeded: false,
        createdAt: serverTimestamp(),
        updatedAt: serverTimestamp()
      });
    }

    if (profileSnap.exists()) {
      const updates = {
        journeyPercent: nextPct,
        currentStreak: nextStreak,
        unlockedBadges: Array.from(badges).slice(0, 30),
        updatedAt: serverTimestamp()
      };
      if (resetTriggeredNow) {
        updates.resetModeActive = true;
        updates.totalPenalties = nextPenalties;
        updates.lastPenaltyDate = plan.dateKey;
      }
      tx.update(profileRef, updates);
    }

    return { resetTriggeredNow };
  });
}

async function togglePrayer(plan, prayerId) {
  const target = plan.prayers.find((p) => p.id === prayerId);
  if (!target) return;
  const nextDone = !target.done;
  const updated = plan.prayers.map((p) => (p.id === prayerId ? { ...p, done: nextDone } : p));
  const delta = nextDone ? PRAYER_REWARD_PCT : -PRAYER_REWARD_PCT;
  const badges = nextDone ? ["first_spark"] : [];
  if (nextDone && updated.every((p) => p.done)) badges.push("all_five_prayers");
  try {
    await persistChecklistUpdate(plan, updated, plan.mustDos, plan.mustAvoids, delta, badges);
    if (nextDone) showToast(`${target.name} logged. +${PRAYER_REWARD_PCT}% Journey.`);
  } catch (err) {
    setError("app-error", err?.message || "Could not update prayer.");
  }
}

async function toggleMustDo(plan, itemId) {
  const target = plan.mustDos.find((m) => m.id === itemId);
  if (!target) return;
  const nextDone = !target.done;
  const updated = plan.mustDos.map((m) => (m.id === itemId ? { ...m, done: nextDone } : m));
  const delta = nextDone ? MUST_DO_REWARD_PCT : -MUST_DO_REWARD_PCT;
  const badges = nextDone ? ["first_spark"] : [];
  if (nextDone && target.pillar === "SPEECH") badges.push("calm_communicator");
  if (nextDone && target.pillar === "FINANCE") badges.push("clean_steward");
  try {
    await persistChecklistUpdate(plan, plan.prayers, updated, plan.mustAvoids, delta, badges);
    if (nextDone) showToast(`Must-Do logged. +${MUST_DO_REWARD_PCT}% Journey.`);
  } catch (err) {
    setError("app-error", err?.message || "Could not update obligation.");
  }
}

async function toggleMustAvoid(plan, itemId) {
  const target = plan.mustAvoids.find((a) => a.id === itemId);
  if (!target) return;
  const nextBroken = !target.done;
  const updated = plan.mustAvoids.map((a) => (a.id === itemId ? { ...a, done: nextBroken } : a));
  const delta = nextBroken ? -AVOID_SLIP_PENALTY_PCT : AVOID_SLIP_PENALTY_PCT;
  try {
    const res = await persistChecklistUpdate(plan, plan.prayers, plan.mustDos, updated, delta);
    if (res?.resetTriggeredNow) {
      showToast(`3+ Must-Avoids crossed: -${RESET_TRIGGER_EXTRA_PENALTY_PCT}% setback, streak reset & Reset Plan active.`);
    } else if (nextBroken) {
      showToast(`Must-Avoid slip logged (-${AVOID_SLIP_PENALTY_PCT}% Journey).`);
    } else {
      showToast(`Entry removed (+${AVOID_SLIP_PENALTY_PCT}% restored).`);
    }
  } catch (err) {
    setError("app-error", err?.message || "Could not update boundary check.");
  }
}

async function toggleRamadanMode(enabled) {
  if (!state.user) return;
  const uid = state.user.uid;
  const nextVal = Boolean(enabled);
  try {
    await updateDoc(doc(db, "users", uid), {
      ramadanModeEnabled: nextVal,
      updatedAt: serverTimestamp()
    });
    if (nextVal) {
      const tk = todayKey();
      const planRef = doc(db, "users", uid, "daily_plans", tk);
      await runTransaction(db, async (tx) => {
        const snap = await tx.get(planRef);
        if (snap.exists()) {
          const existingRm = snap.data().ramadanItems;
          if (!Array.isArray(existingRm) || existingRm.length === 0) {
            tx.update(planRef, {
              ramadanItems: defaultRamadanItems(),
              updatedAt: serverTimestamp()
            });
          }
        }
      });
    } else if (state.checklistFilter === "RAMADAN") {
      state.checklistFilter = "ALL";
    }
    showToast(`${ramadanText(state.lang, "toggle_title")}: ${ramadanText(state.lang, nextVal ? "on_label" : "off_label")}`);
  } catch (err) {
    setError("app-error", err?.message || "Could not update Ramadan Mode.");
  }
}

async function toggleRamadanItem(plan, itemId) {
  if (!state.user || !plan) return;
  const uid = state.user.uid;
  const sourceItems = Array.isArray(plan.ramadanItems) && plan.ramadanItems.length
    ? plan.ramadanItems
    : defaultRamadanItems();
  const target = sourceItems.find((r) => r.id === itemId);
  if (!target) return;
  const nextDone = !target.done;
  const updated = sourceItems.slice(0, 15).map((r) => (r.id === itemId ? { ...r, done: nextDone } : r));
  try {
    await runTransaction(db, async (tx) => {
      const planRef = doc(db, "users", uid, "daily_plans", plan.dateKey);
      const profileRef = doc(db, "users", uid);
      const planSnap = await tx.get(planRef);
      const profileSnap = await tx.get(profileRef);
      if (planSnap.exists()) {
        tx.update(planRef, {
          ramadanItems: updated,
          demoSeeded: false,
          updatedAt: serverTimestamp()
        });
      } else {
        const prayers = Array.isArray(plan.prayers) && plan.prayers.length ? plan.prayers : defaultPrayers();
        const mustDos = Array.isArray(plan.mustDos) && plan.mustDos.length ? plan.mustDos : defaultMustDos();
        const mustAvoids = Array.isArray(plan.mustAvoids) && plan.mustAvoids.length ? plan.mustAvoids : defaultMustAvoids();
        const score = calculateScore(prayers, mustDos, mustAvoids);
        tx.set(planRef, {
          userId: uid,
          dateKey: plan.dateKey,
          tasks: starterTasks(),
          prayers,
          mustDos,
          mustAvoids,
          ramadanItems: updated,
          completionPercent: score.completionPercent,
          energyLevel: "STEADY",
          demoSeeded: false,
          resetModeActive: score.needsReset,
          resetPenaltyApplied: score.needsReset,
          penaltyPoints: score.penaltyPoints,
          resetPlanSummary: "",
          resetFocusItems: [],
          createdAt: serverTimestamp(),
          updatedAt: serverTimestamp()
        });
      }
      if (profileSnap.exists()) {
        const currentPct = Number(profileSnap.data().journeyPercent || 0);
        const nextPct = Math.max(0, Math.min(100, currentPct + (nextDone ? RAMADAN_ITEM_REWARD_PCT : -RAMADAN_ITEM_REWARD_PCT)));
        const badges = new Set(Array.isArray(profileSnap.data().unlockedBadges) ? profileSnap.data().unlockedBadges : []);
        if (nextDone) badges.add("first_spark");
        if (nextPct >= 50) badges.add("mizan_balanced");
        tx.update(profileRef, {
          journeyPercent: nextPct,
          unlockedBadges: Array.from(badges).slice(0, 30),
          updatedAt: serverTimestamp()
        });
      }
    });
    if (nextDone) {
      showToast(`${ramadanText(state.lang, "badge")} +${RAMADAN_ITEM_REWARD_PCT}%`);
    }
  } catch (err) {
    setError("app-error", err?.message || "Could not update Ramadan checklist item.");
  }
}

async function buildResetPlan() {
  const raw = getTodayPlan();
  if (!state.user || !raw) return;
  const plan = ensureChecklist(raw);
  const broken = plan.mustAvoids.filter((a) => a.done);
  const missedPrayers = plan.prayers.filter((p) => !p.done);
  if (!webAiModel) {
    showToast("Open the Elwazn Android app to generate your personalized Reset Plan.");
    return;
  }
  state.resetLoading = true;
  renderToday();
  try {
    const prompt = `Respond as strict JSON with keys "summary" (string, 2 short sentences citing a Quran verse like Surah 11:114 or 39:53) and "focusSteps" (array of 4 short practical modern-day guardrail strings). Broken Must-Avoid boundaries: ${broken.map((b) => b.title).join("; ") || "multiple boundaries"}. Missed prayers: ${missedPrayers.map((p) => p.name).join(", ") || "none"}. Strictly Quran-only, zero Hadith, modern examples.`;
    let result;
    try {
      result = await webAiModel.generateContent(prompt);
    } catch (primaryErr) {
      if (webAiFallbackModel && isTransientWebAiError(primaryErr)) {
        result = await webAiFallbackModel.generateContent(prompt);
      } else {
        throw primaryErr;
      }
    }
    const rawText = (result.response.text() || "").replace(/```json|```/g, "").trim();
    const parsed = JSON.parse(rawText);
    const summary = String(parsed.summary || "").slice(0, 1100);
    const focusSteps = Array.isArray(parsed.focusSteps) ? parsed.focusSteps.map((s) => String(s).slice(0, 220)).slice(0, 5) : [];
    const uid = state.user.uid;
    await runTransaction(db, async (tx) => {
      tx.update(doc(db, "users", uid, "daily_plans", plan.dateKey), {
        resetPlanSummary: summary,
        resetFocusItems: focusSteps,
        resetModeActive: true,
        demoSeeded: false,
        updatedAt: serverTimestamp()
      });
      tx.update(doc(db, "users", uid), {
        resetModeActive: true,
        updatedAt: serverTimestamp()
      });
    });
    showToast("Reset Plan ready and synced with mobile.");
  } catch (err) {
    setError("app-error", err?.message || "Could not build Reset Plan.");
  } finally {
    state.resetLoading = false;
    renderToday();
  }
}

async function exitResetMode() {
  const plan = getTodayPlan();
  if (!state.user || !plan) return;
  const uid = state.user.uid;
  try {
    await runTransaction(db, async (tx) => {
      tx.update(doc(db, "users", uid, "daily_plans", plan.dateKey), {
        resetModeActive: false,
        updatedAt: serverTimestamp()
      });
      tx.update(doc(db, "users", uid), {
        resetModeActive: false,
        updatedAt: serverTimestamp()
      });
    });
    showToast("Reset Mode cleared.");
  } catch (err) {
    setError("app-error", err?.message || "Could not exit Reset Mode.");
  }
}

async function toggleTask(plan, taskId) {
  if (!state.user || !plan) return;
  const uid = state.user.uid;
  const sourceTasks = Array.isArray(plan.tasks) && plan.tasks.length ? plan.tasks : defaultFocusTasks();
  const target = sourceTasks.find((t) => t.id === taskId);
  if (!target) return;
  const nextDone = !target.done;
  const updatedTasks = sourceTasks.slice(0, 10).map((t) => (t.id === taskId ? { ...t, done: nextDone } : t));
  const energy = ALLOWED_ENERGY.has(plan.energyLevel) ? plan.energyLevel : "STEADY";

  try {
    await runTransaction(db, async (tx) => {
      const planRef = doc(db, "users", uid, "daily_plans", plan.dateKey);
      const profileRef = doc(db, "users", uid);
      const planSnap = await tx.get(planRef);
      const profileSnap = await tx.get(profileRef);
      if (planSnap.exists()) {
        tx.update(planRef, {
          tasks: updatedTasks,
          energyLevel: energy,
          demoSeeded: false,
          updatedAt: serverTimestamp()
        });
      } else {
        const prayers = Array.isArray(plan.prayers) && plan.prayers.length ? plan.prayers : defaultPrayers();
        const mustDos = Array.isArray(plan.mustDos) && plan.mustDos.length ? plan.mustDos : defaultMustDos();
        const mustAvoids = Array.isArray(plan.mustAvoids) && plan.mustAvoids.length ? plan.mustAvoids : defaultMustAvoids();
        const score = calculateScore(prayers, mustDos, mustAvoids);
        tx.set(planRef, {
          userId: uid,
          dateKey: plan.dateKey,
          tasks: updatedTasks,
          completionPercent: score.completionPercent,
          energyLevel: energy,
          demoSeeded: false,
          prayers,
          mustDos,
          mustAvoids,
          resetModeActive: score.needsReset,
          resetPenaltyApplied: score.needsReset,
          penaltyPoints: score.penaltyPoints,
          resetPlanSummary: "",
          resetFocusItems: [],
          createdAt: serverTimestamp(),
          updatedAt: serverTimestamp()
        });
      }
      if (profileSnap.exists()) {
        const currentPct = Number(profileSnap.data().journeyPercent || 0);
        const nextPct = Math.max(
          0,
          Math.min(100, currentPct + (nextDone ? FOCUS_ACTION_REWARD_PCT : -FOCUS_ACTION_REWARD_PCT))
        );
        const badges = new Set(Array.isArray(profileSnap.data().unlockedBadges) ? profileSnap.data().unlockedBadges : []);
        if (nextDone) badges.add("first_spark");
        if (nextPct >= 50) badges.add("mizan_balanced");
        tx.update(profileRef, {
          journeyPercent: nextPct,
          unlockedBadges: Array.from(badges).slice(0, 30),
          updatedAt: serverTimestamp()
        });
      }
    });
    showToast(
      nextDone
        ? `Focus action complete. +${FOCUS_ACTION_REWARD_PCT}% Master Journey.`
        : "Focus action marked undone."
    );
  } catch (err) {
    setError("app-error", err?.message || "Could not update task.");
  }
}

async function setTodayEnergy(energy) {
  if (!state.user || !ALLOWED_ENERGY.has(energy)) return;
  const uid = state.user.uid;
  const rawPlan = getTodayPlan();
  const dateKey = rawPlan?.dateKey || todayKey();
  try {
    await runTransaction(db, async (tx) => {
      const planRef = doc(db, "users", uid, "daily_plans", dateKey);
      const snap = await tx.get(planRef);
      if (snap.exists()) {
        tx.update(planRef, {
          energyLevel: energy,
          updatedAt: serverTimestamp()
        });
      } else {
        tx.set(planRef, {
          userId: uid,
          dateKey,
          tasks: defaultFocusTasks(),
          completionPercent: 0,
          energyLevel: energy,
          demoSeeded: false,
          prayers: defaultPrayers(),
          mustDos: defaultMustDos(),
          mustAvoids: defaultMustAvoids(),
          resetModeActive: false,
          resetPenaltyApplied: false,
          penaltyPoints: 0,
          resetPlanSummary: "",
          resetFocusItems: [],
          createdAt: serverTimestamp(),
          updatedAt: serverTimestamp()
        });
      }
    });
    showToast(`Energy set to ${energy.charAt(0) + energy.slice(1).toLowerCase()}.`);
  } catch (err) {
    setError("app-error", err?.message || "Could not update energy level.");
  }
}

function renderAudit() {
  const raw = getTodayPlan();
  const plan = raw ? ensureChecklist(raw) : null;
  const audit = getTodayAudit();
  const prayers = plan ? plan.prayers : [];
  const mustDos = plan ? plan.mustDos : [];
  const mustAvoids = plan ? plan.mustAvoids : [];
  const brokenAvoids = mustAvoids.filter((a) => a.done);
  const prayersDone = prayers.filter((p) => p.done).length;
  const mustDosDone = mustDos.filter((m) => m.done).length;
  const penaltyApplied = Boolean(plan?.resetPenaltyApplied) || brokenAvoids.length >= MUST_AVOID_RESET_THRESHOLD;

  document.getElementById("audit-kpi-prayers").textContent = `${prayersDone}/${prayers.length || 5}`;
  document.getElementById("audit-kpi-prayers-card").classList.toggle("warning", prayers.length > 0 && prayersDone < prayers.length);
  document.getElementById("audit-kpi-mustdo").textContent = `${mustDosDone}/${mustDos.length || 10}`;
  document.getElementById("audit-kpi-slips").textContent = `${brokenAvoids.length}/${mustAvoids.length || 12}`;
  document.getElementById("audit-kpi-slips-card").classList.toggle("warning", brokenAvoids.length > 0);

  const slipsBox = document.getElementById("audit-slips-box");
  slipsBox.classList.toggle("hidden", brokenAvoids.length === 0);
  if (brokenAvoids.length > 0) {
    document.getElementById("audit-slips-title").textContent = penaltyApplied
      ? `${tr("reset_active", "Reset Active")} (${brokenAvoids.length} ${tr("slip_word", "Slip")})`
      : tr("sec_avoid", "Must-Avoid Slips Logged Today");
    const list = document.getElementById("audit-slips-list");
    clear(list);
    brokenAvoids.forEach((b) => list.appendChild(el("li", "", localizeMustAvoidItem(b, state.lang).title)));
  }

  const tasks = plan ? plan.tasks : [];
  const doneCount = tasks.filter((t) => Boolean(t.done)).length;
  const leftCount = tasks.length - doneCount;
  document.getElementById("audit-snapshot-count").textContent =
    `${doneCount}/${tasks.length} ${localizeChecklistUi("done_left", "done • left", state.lang)} (${leftCount})`;
  const snap = document.getElementById("audit-task-snapshot");
  clear(snap);
  tasks.forEach((rawT) => {
    const t = localizeTaskItem(rawT, state.lang);
    const row = el("div", "snapshot-row");
    row.appendChild(el("span", t.done ? "accent-text" : "muted", t.done ? "●" : "○"));
    row.appendChild(el("span", t.done ? "" : "muted", t.title));
    snap.appendChild(row);
  });

  if (audit) {
    state.auditMood = ALLOWED_ENERGY.has(audit.mood) ? audit.mood : "STEADY";
    document.getElementById("audit-reflection").value = audit.reflection || "";
    document.getElementById("audit-nailed").textContent = audit.whatNailed || "";
    document.getElementById("audit-slipped").textContent = audit.whatSlipped || "";
    document.getElementById("audit-tweak").textContent = audit.tomorrowTweak || "";
    document.getElementById("audit-breakdown").classList.remove("hidden");
    document.getElementById("btn-save-audit").textContent = tr("audit_update", "Update Today's Audit");
  } else {
    document.getElementById("audit-breakdown").classList.add("hidden");
    document.getElementById("btn-save-audit").textContent = penaltyApplied
      ? tr("reset_active", "Reset Plan Active")
      : tr("audit_save", "Save Audit (+4% Journey)");
  }

  document.querySelectorAll("#audit-mood-chips .chip").forEach((btn) => {
    btn.classList.toggle("active", btn.dataset.mood === state.auditMood);
  });
}

async function saveAudit() {
  if (!state.user) return;
  const uid = state.user.uid;
  const tk = todayKey();
  const raw = getTodayPlan();
  const plan = raw ? ensureChecklist(raw) : null;
  const existing = getTodayAudit();
  const prayers = plan ? plan.prayers : [];
  const mustDos = plan ? plan.mustDos : [];
  const mustAvoids = plan ? plan.mustAvoids : [];
  const score = calculateScore(prayers, mustDos, mustAvoids);
  const penaltyApplied = Boolean(plan?.resetPenaltyApplied) || score.needsReset;
  const tasks = plan ? plan.tasks : [];
  const completedCount = tasks.filter((t) => Boolean(t.done)).length;
  const missedCount = Math.max(0, tasks.length - completedCount);
  const reflection = document.getElementById("audit-reflection").value.trim().slice(0, 500);
  const mood = ALLOWED_ENERGY.has(state.auditMood) ? state.auditMood : "STEADY";

  const nailed = existing?.whatNailed || `Prayers: ${score.prayersDone}/${score.prayersTotal}, Must-Do: ${score.mustDosDone}/${score.mustDosTotal}.`;
  const slipped = existing?.whatSlipped || (score.avoidBrokenCount > 0 ? `${score.avoidBrokenCount} Must-Avoid boundary slip(s) logged.` : "Zero Must-Avoid slips today.");
  const tweak = existing?.tomorrowTweak || "Protect Fajr and pick one concrete guardrail for your hardest trigger.";

  try {
    const auditRef = doc(db, "users", uid, "eod_audits", tk);
    const profileRef = doc(db, "users", uid);
    await runTransaction(db, async (tx) => {
      const aSnap = await tx.get(auditRef);
      const pSnap = await tx.get(profileRef);
      const payload = {
        mood,
        reflection,
        completedCount,
        missedCount,
        completionPercent: score.completionPercent,
        whatNailed: nailed,
        whatSlipped: slipped,
        tomorrowTweak: tweak,
        demoSeeded: false,
        prayersDoneCount: score.prayersDone,
        prayersTotal: score.prayersTotal || 5,
        mustDosDoneCount: score.mustDosDone,
        mustDosTotal: score.mustDosTotal || 10,
        mustAvoidBrokenCount: score.avoidBrokenCount,
        penaltyApplied,
        updatedAt: serverTimestamp()
      };
      if (aSnap.exists()) {
        tx.update(auditRef, payload);
      } else {
        tx.set(auditRef, { userId: uid, dateKey: tk, ...payload, createdAt: serverTimestamp() });
        if (pSnap.exists()) {
          const currentPct = Number(pSnap.data().journeyPercent || 0);
          const currentStreak = Number(pSnap.data().currentStreak || 0);
          const badges = new Set(Array.isArray(pSnap.data().unlockedBadges) ? pSnap.data().unlockedBadges : []);
          badges.add("honest_auditor");
          if (score.avoidBrokenCount === 0 && plan) badges.add("boundary_keeper");
          if (score.prayersDone === score.prayersTotal && score.prayersTotal > 0) badges.add("all_five_prayers");
          tx.update(profileRef, {
            journeyPercent: Math.min(100, currentPct + (penaltyApplied ? 0 : 4)),
            currentStreak: penaltyApplied ? currentStreak : Math.min(10000, currentStreak + 1),
            unlockedBadges: Array.from(badges).slice(0, 30),
            updatedAt: serverTimestamp()
          });
        }
      }
    });
    showToast(existing ? "Today's audit updated and synced." : penaltyApplied ? "Audit saved. Focus on your Reset Plan." : "Audit saved. +4% Master Journey.");
  } catch (err) {
    setError("app-error", err?.message || "Could not save audit.");
  }
}

function renderProgress() {
  const isMonthly = state.period === "MONTHLY";
  document.getElementById("btn-period-weekly").classList.toggle("active", !isMonthly);
  document.getElementById("btn-period-monthly").classList.toggle("active", isMonthly);
  document.getElementById("chart-title").textContent = isMonthly
    ? tr("chart_month", "Daily Completion (30-Day Window)")
    : tr("chart_week", "Daily Completion (Last 7 Days)");

  const windowPlans = isMonthly ? state.plans.slice(-30) : state.plans.slice(-7);
  const avg = windowPlans.length
    ? Math.round(windowPlans.reduce((s, p) => s + Number(p.completionPercent || 0), 0) / windowPlans.length)
    : 0;
  const best = windowPlans.length
    ? Math.max(...windowPlans.map((p) => Number(p.completionPercent || 0)))
    : 0;

  const withPrayers = windowPlans.filter((p) => Array.isArray(p.prayers) && p.prayers.length > 0);
  const avgPrayers = withPrayers.length
    ? `${(withPrayers.reduce((s, p) => s + p.prayers.filter((x) => x.done).length, 0) / withPrayers.length).toFixed(1)}/5`
    : "—";
  const cleanDays = windowPlans.filter((p) => Array.isArray(p.mustAvoids) && p.mustAvoids.length > 0 && p.mustAvoids.every((x) => !x.done)).length;
  const totalSlips = windowPlans.reduce((s, p) => s + (Array.isArray(p.mustAvoids) ? p.mustAvoids.filter((x) => x.done).length : 0), 0);

  document.getElementById("kpi-avg").textContent = `${avg}%`;
  document.getElementById("kpi-days").textContent = String(windowPlans.length);
  document.getElementById("kpi-best").textContent = `${best}%`;
  document.getElementById("kpi-avg-prayers").textContent = avgPrayers;
  document.getElementById("kpi-clean-days").textContent = String(cleanDays);
  document.getElementById("kpi-total-slips").textContent = String(totalSlips);
  document.getElementById("kpi-slips-card").classList.toggle("warning", totalSlips > 0);

  drawTrendChart(windowPlans, isMonthly);

  const bars = document.getElementById("pillar-bars");
  clear(bars);
  const allItems = windowPlans.flatMap((p) => [
    ...(Array.isArray(p.tasks) ? p.tasks : []),
    ...(Array.isArray(p.mustDos) ? p.mustDos : [])
  ]);
  PILLARS.forEach((pillar) => {
    const matches = allItems.filter((t) => String(t.pillar || "").toUpperCase() === pillar.id);
    const pct = matches.length ? Math.round((matches.filter((t) => t.done).length * 100) / matches.length) : 0;
    const row = el("div", "pillar-bar-row");
    const meta = el("div", "pillar-bar-meta");
    meta.appendChild(el("span", "", localizePillarLabel(pillar.id, pillar.label, state.lang)));
    const val = el("strong", "", `${pct}%`);
    val.style.color = pillar.color;
    meta.appendChild(val);
    const track = el("div", "bar-track");
    const fill = el("div", "bar-fill");
    fill.style.width = `${Math.max(2, pct)}%`;
    fill.style.background = pillar.color;
    track.appendChild(fill);
    row.append(meta, track);
    bars.appendChild(row);
  });

  const insight = state.insights.find((i) => String(i.period || "").toUpperCase() === state.period);
  const box = document.getElementById("insight-content");
  clear(box);
  if (!insight) {
    box.appendChild(el("p", "muted", "Insights generated in Elwazn mobile appear here automatically."));
  } else {
    box.appendChild(el("p", "muted-dark", insight.summary));
    if (insight.strengths) box.appendChild(el("p", "small-label muted", `Strengths: ${insight.strengths}`));
    if (insight.dropOffPattern) box.appendChild(el("p", "small-label muted", `Drop-off pattern: ${insight.dropOffPattern}`));
    if (insight.nextFocus) box.appendChild(el("p", "small-label accent-text", `Next focus: ${insight.nextFocus}`));
  }
}

function drawTrendChart(plans, isMonthly) {
  const canvas = document.getElementById("trend-chart");
  const ctx = canvas.getContext("2d");
  const w = canvas.width;
  const h = canvas.height;
  ctx.clearRect(0, 0, w, h);

  const labels = document.getElementById("chart-labels");
  clear(labels);
  if (!plans.length) return;

  const styles = getComputedStyle(document.documentElement);
  const primary = styles.getPropertyValue("--primary").trim() || "#3e6655";
  const primarySoft = styles.getPropertyValue("--primary-container").trim() || "#d9e6df";
  const gold = styles.getPropertyValue("--gold").trim() || "#c49a45";
  const outline = styles.getPropertyValue("--outline").trim() || "#e0dacb";

  const padTop = 18;
  const padBottom = 10;
  const chartH = h - padTop - padBottom;

  ctx.strokeStyle = outline;
  ctx.lineWidth = 1;
  [0, 0.5, 1].forEach((f) => {
    const y = padTop + chartH * (1 - f);
    ctx.beginPath();
    ctx.moveTo(0, y);
    ctx.lineTo(w, y);
    ctx.stroke();
  });

  const slotW = w / plans.length;
  const barW = Math.max(10, Math.min(36, slotW * 0.56));
  const pts = [];

  plans.forEach((p, idx) => {
    const frac = Math.max(0, Math.min(100, Number(p.completionPercent || 0))) / 100;
    const barH = Math.max(6, chartH * frac);
    const cx = idx * slotW + slotW / 2;
    const y = padTop + chartH - barH;
    ctx.fillStyle = frac >= 0.8 ? primary : primarySoft;
    ctx.beginPath();
    ctx.roundRect(cx - barW / 2, y, barW, barH, 8);
    ctx.fill();
    pts.push({ x: cx, y });

    const showLabel = !isMonthly || idx === 0 || idx === plans.length - 1 || idx % 4 === 0;
    labels.appendChild(
      el("span", "", showLabel ? (isMonthly ? p.dateKey.slice(-2) : shortDayLabel(p.dateKey)) : "")
    );
  });

  if (pts.length >= 2) {
    ctx.strokeStyle = gold;
    ctx.lineWidth = 3;
    ctx.lineCap = "round";
    ctx.beginPath();
    pts.forEach((pt, idx) => {
      if (idx === 0) ctx.moveTo(pt.x, pt.y);
      else ctx.lineTo(pt.x, pt.y);
    });
    ctx.stroke();
    pts.forEach((pt) => {
      ctx.fillStyle = gold;
      ctx.beginPath();
      ctx.arc(pt.x, pt.y, 4.5, 0, Math.PI * 2);
      ctx.fill();
    });
  }
}

function renderRewards() {
  const pct = Math.max(0, Math.min(100, Number(state.profile?.journeyPercent ?? 0)));
  document.getElementById("rewards-journey-label").textContent = `${pct}% ${tr("to_mastery", "to Mastery")}`;
  document.getElementById("rewards-journey-fill").style.width = `${Math.max(2, pct)}%`;

  const ladder = document.getElementById("milestone-ladder");
  clear(ladder);
  MILESTONES.forEach((m) => {
    const reached = pct >= m.percent;
    const row = el("div", "ladder-row");
    row.appendChild(el("div", `ladder-dot${reached ? " done" : ""}`, reached ? "✓" : String(m.percent)));
    const body = el("div");
    body.appendChild(el("strong", "", `${m.percent}% • ${m.title}`));
    body.appendChild(el("p", "muted small-label", `${m.subtitle} — ${m.reward}`));
    row.appendChild(body);
    ladder.appendChild(row);
  });

  const unlockedSet = new Set(Array.isArray(state.profile?.unlockedBadges) ? state.profile.unlockedBadges : []);
  const grid = document.getElementById("badge-grid");
  clear(grid);
  BADGES.forEach((b) => {
    const unlocked =
      unlockedSet.has(b.id) ||
      (b.id === "3_day_momentum" && Number(state.profile?.currentStreak ?? 0) >= 3) ||
      (b.id === "mizan_balanced" && pct >= 50);
    const card = el("div", `badge-card${unlocked ? " unlocked" : ""}`);
    card.appendChild(el("strong", "", unlocked ? b.title : `${localizeChecklistUi("locked", "Locked", state.lang)} • ${b.title}`));
    card.appendChild(el("p", "muted small-label", b.desc));
    grid.appendChild(card);
  });

  const list = document.getElementById("theme-list");
  clear(list);
  THEMES.forEach((t) => {
    const unlocked = pct >= t.min;
    const selected = (state.profile?.selectedThemeId || "sage") === t.id;
    const row = el("div", `theme-row${selected ? " selected" : ""}${!unlocked ? " locked" : ""}`);
    const swatch = el("div", "swatch");
    swatch.style.background = t.swatch;
    const copy = el("div");
    copy.appendChild(el("strong", "", t.name));
    copy.appendChild(el("p", "muted small-label", unlocked ? t.subtitle : `${localizeChecklistUi("unlocks_at", "Unlocks at", state.lang)} ${t.min}%`));
    row.append(swatch, copy);
    if (unlocked) {
      row.addEventListener("click", () => selectTheme(t.id));
    }
    list.appendChild(row);
  });
}

async function selectTheme(themeId) {
  if (!state.user || !ALLOWED_THEMES.has(themeId)) return;
  applyTheme(themeId);
  try {
    await updateDoc(doc(db, "users", state.user.uid), {
      selectedThemeId: themeId,
      updatedAt: serverTimestamp()
    });
    showToast("Theme synced across web & mobile.");
  } catch (err) {
    setError("app-error", err?.message || "Could not update theme.");
  }
}

function setAdvisorStatus(msg, isError = false) {
  const node = document.getElementById("advisor-inline-status");
  if (!node) return;
  if (!msg) {
    node.textContent = "";
    node.classList.add("hidden");
    node.classList.remove("error");
    return;
  }
  node.textContent = msg;
  node.classList.toggle("error", isError);
  node.classList.remove("hidden");
}

function describeAdvisorError(err) {
  const msg = String(err?.message || err?.code || "").toLowerCase();
  if (msg.includes("no-app-id")) {
    return "Your question is saved and synced — open the Elwazn Android app for a reply.";
  }
  if (msg.includes("app check") || msg.includes("appcheck") || msg.includes("403") || msg.includes("permission")) {
    return "Live replies aren't available on web right now — your question is saved and synced with the Elwazn Android app.";
  }
  if (msg.includes("429") || msg.includes("quota") || msg.includes("rate limit")) {
    return "Free-tier quota is briefly busy right now. Please wait a minute and try again (no charges apply on the Spark free plan).";
  }
  if (msg.includes("network") || msg.includes("offline") || msg.includes("failed to fetch")) {
    return "Please check your internet connection and try again.";
  }
  return err?.message || "Could not reach Elwazn right now. Please try again.";
}

function buildAdvisorChatHistory(messages) {
  const valid = (Array.isArray(messages) ? messages : [])
    .filter((m) => typeof m?.text === "string" && m.text.trim().length > 0)
    .slice(-12);
  const startIdx = valid.findIndex((m) => m.role === "user");
  const alternating = [];
  if (startIdx >= 0) {
    for (let i = startIdx; i < valid.length; i++) {
      const role = valid[i].role === "model" ? "model" : "user";
      const prevRole = alternating.length ? alternating[alternating.length - 1].role : null;
      if (role !== prevRole) {
        alternating.push({ role, parts: [{ text: valid[i].text.trim() }] });
      }
    }
  }
  // Ensure history never ends with a "user" turn right before sending a new user message.
  while (alternating.length && alternating[alternating.length - 1].role === "user") {
    alternating.pop();
  }
  return alternating;
}

function isTransientWebAiError(err) {
  const msg = String(err?.message || err?.code || "").toLowerCase();
  if (msg.includes("app check") || msg.includes("appcheck") || /\b(400|401|403)\b/.test(msg)) {
    return false;
  }
  return /\b(429|503|504)\b/.test(msg) ||
    msg.includes("unavailable") ||
    msg.includes("overloaded") ||
    msg.includes("quota") ||
    msg.includes("timeout");
}

function renderAdvisor() {
  const feed = document.getElementById("advisor-messages");
  const starters = document.getElementById("advisor-starters");
  clear(feed);
  starters.classList.toggle("hidden", state.messages.length > 0 || advisorThinking);
  state.messages.forEach((m) => {
    const bubble = el("div", `bubble ${m.role === "user" ? "user" : "model"}`);
    bubble.appendChild(el("span", "", m.text));
    if (m.role !== "user" && m.verseRef) {
      bubble.appendChild(el("span", "verse-pill", m.verseRef));
    }
    feed.appendChild(bubble);
  });
  if (advisorThinking) {
    feed.appendChild(el("div", "bubble model thinking-bubble", tr("adv_thinking", "Elwazn is thinking...")));
  }
  feed.scrollTop = feed.scrollHeight;
}

async function generateWebAdvisorReply(history, question) {
  const langMeta = getLanguageMeta(state.lang);
  const prompt =
    `User question: ${question}\n` +
    `Respond in ${langMeta.englishName} with calm, practical modern guidance grounded strictly in the Quran (3–5 short sentences or quick steps). ` +
    "If helpful, end with a concise Surah:Ayah reference.";
  const models = [webAiModel, webAiFallbackModel].filter(Boolean);
  let lastErr = null;
  for (let i = 0; i < models.length; i++) {
    const model = models[i];
    try {
      const chat = model.startChat({ history });
      const result = await chat.sendMessage(prompt);
      const reply = (result?.response?.text?.() || "").trim().slice(0, 3800);
      if (reply) return reply;
      throw new Error("Elwazn returned an empty reply.");
    } catch (err) {
      lastErr = err;
      if (i === 0 && models.length > 1 && isTransientWebAiError(err)) {
        continue;
      }
      throw err;
    }
  }
  throw lastErr || new Error("Could not reach Elwazn right now.");
}

let lastAdvisorSentAt = 0;
const ADVISOR_COOLDOWN_MS = 4000;

async function sendAdvisorQuestion(rawText) {
  if (!state.user || advisorThinking) return;
  const now = Date.now();
  if (now - lastAdvisorSentAt < ADVISOR_COOLDOWN_MS) {
    setAdvisorStatus("Please wait a moment before sending another question.", false);
    return;
  }
  const text = String(rawText || "").trim().slice(0, 1000);
  if (!text) return;
  lastAdvisorSentAt = now;
  const uid = state.user.uid;
  const sendBtn = document.getElementById("btn-send-advisor");
  const priorHistory = buildAdvisorChatHistory(state.messages);
  sendBtn.disabled = true;
  advisorThinking = true;
  setAdvisorStatus(tr("adv_thinking", "Elwazn is thinking..."), false);
  renderAdvisor();
  try {
    await addDoc(collection(db, "users", uid, "advisor_messages"), {
      userId: uid,
      role: "user",
      text,
      verseRef: "",
      createdAt: serverTimestamp(),
      updatedAt: serverTimestamp()
    });
    if (!webAiModel) {
      setAdvisorStatus(
        "Your question is saved and synced — open the Elwazn Android app for a reply.",
        false
      );
      return;
    }
    const reply = await generateWebAdvisorReply(priorHistory, text);
    await addDoc(collection(db, "users", uid, "advisor_messages"), {
      userId: uid,
      role: "model",
      text: reply,
      verseRef: "",
      createdAt: serverTimestamp(),
      updatedAt: serverTimestamp()
    });
    setAdvisorStatus("", false);
  } catch (err) {
    setAdvisorStatus(describeAdvisorError(err), true);
  } finally {
    advisorThinking = false;
    sendBtn.disabled = false;
    renderAdvisor();
  }
}

async function clearAdvisorHistory() {
  if (!state.user) return;
  try {
    const snap = await getDocs(collection(db, "users", state.user.uid, "advisor_messages"));
    const batch = writeBatch(db);
    snap.docs.forEach((d) => batch.delete(d.ref));
    await batch.commit();
    showToast("Conversation cleared across devices.");
  } catch (err) {
    setError("app-error", err?.message || "Could not clear conversation.");
  }
}

async function toggleDemoHistory(enabled) {
  if (!state.user) return;
  const uid = state.user.uid;
  try {
    if (enabled) {
      await seedDemoHistory(uid);
      await updateDoc(doc(db, "users", uid), {
        demoDataLoaded: true,
        currentStreak: 5,
        journeyPercent: 26,
        updatedAt: serverTimestamp()
      });
      showToast("14-day demo history restored.");
    } else {
      const tk = todayKey();
      const [pSnap, aSnap] = await Promise.all([
        getDocs(query(collection(db, "users", uid, "daily_plans"), where("demoSeeded", "==", true))),
        getDocs(query(collection(db, "users", uid, "eod_audits"), where("demoSeeded", "==", true)))
      ]);
      const batch = writeBatch(db);
      pSnap.docs.filter((d) => d.id !== tk).forEach((d) => batch.delete(d.ref));
      aSnap.docs.filter((d) => d.id !== tk).forEach((d) => batch.delete(d.ref));
      await batch.commit();
      await updateDoc(doc(db, "users", uid), {
        demoDataLoaded: false,
        updatedAt: serverTimestamp()
      });
      showToast("Demo history cleared.");
    }
  } catch (err) {
    setError("app-error", err?.message || "Could not update demo history.");
  }
}

function switchTab(tabId) {
  document.querySelectorAll(".tab-panel").forEach((panel) => {
    panel.classList.toggle("active", panel.id === `tab-${tabId}`);
  });
  document.querySelectorAll("[data-tab]").forEach((btn) => {
    btn.classList.toggle("active", btn.dataset.tab === tabId);
  });
  if (tabId === "progress") renderProgress();
}

function setAuthStatus(msg) {
  const node = document.getElementById("auth-status");
  if (!node) return;
  if (!msg) {
    node.textContent = "";
    node.classList.add("hidden");
    return;
  }
  node.textContent = msg;
  node.classList.remove("hidden");
}

function describeWebAuthError(err) {
  const code = err?.code || "";
  switch (code) {
    case "auth/unauthorized-domain":
      return `Add "${window.location.hostname}" to Firebase Console → Authentication → Settings → Authorized domains (project gen-lang-client-0559334770), then try again.`;
    case "auth/operation-not-allowed":
      return "This sign-in method isn't enabled yet in Firebase Console → Authentication → Sign-in method.";
    case "auth/invalid-email":
      return "Please enter a valid email address.";
    case "auth/invalid-credential":
    case "auth/wrong-password":
      return "Incorrect email or password.";
    case "auth/user-not-found":
      return "No account found. Click Create account to get started.";
    case "auth/email-already-in-use":
      return "An account already exists with this email. Try signing in instead.";
    case "auth/weak-password":
      return "Password must be at least 6 characters.";
    case "auth/too-many-requests":
      return "Too many attempts. Please wait a moment and try again.";
    case "auth/popup-closed-by-user":
      return "Sign-in popup was closed before finishing.";
    default:
      return err?.message || "Sign-in failed. Please try again.";
  }
}

function isDykEnabled() {
  try {
    return localStorage.getItem(DYK_PREF_KEY) !== "false";
  } catch (_) {
    return true;
  }
}

function setDykEnabled(enabled) {
  try {
    localStorage.setItem(DYK_PREF_KEY, enabled ? "true" : "false");
  } catch (_) {
    // ignore storage errors
  }
  if (enabled) {
    dykPaused = false;
    updateDykPauseButton();
    if (state.user) {
      showRandomDykVerse(true);
      scheduleDykInterval();
    }
  } else {
    stopDykRotation();
  }
}

function renderSectionVerses() {
  document.querySelectorAll("[data-verse-slot]").forEach((slot) => {
    const verse = getSectionVerse(slot.dataset.verseSlot, state.lang);
    if (!verse) return;
    clear(slot);

    const ornament = el("div", "sv-ornament", "✦");
    ornament.setAttribute("aria-hidden", "true");

    const body = el("div", "sv-body");
    const ar = el("p", "calligraphy sv-arabic", verse.arabic);
    ar.setAttribute("lang", "ar");
    ar.setAttribute("dir", "rtl");
    const trNode = el("p", "sv-translation", `“${verse.translation}”`);
    const meta = el("div", "sv-meta");
    meta.appendChild(el("span", "sv-ref", verse.ref));
    meta.appendChild(el("span", "sv-note", verse.note));
    body.append(ar, trNode, meta);

    slot.append(ornament, body);
  });
}

function pickRandomDykIndex() {
  if (DO_YOU_KNOW_VERSES.length <= 1) return 0;
  let next = Math.floor(Math.random() * DO_YOU_KNOW_VERSES.length);
  if (next === dykLastIndex) {
    next = (next + 1) % DO_YOU_KNOW_VERSES.length;
  }
  dykLastIndex = next;
  return next;
}

function restartDykProgressBar() {
  const bar = document.getElementById("dyk-progress-bar");
  if (!bar) return;
  bar.classList.remove("running", "paused");
  void bar.offsetWidth;
  if (!dykPaused && isDykEnabled()) {
    bar.classList.add("running");
  }
}

function updateDykPauseButton() {
  const btn = document.getElementById("btn-dyk-pause");
  if (btn) btn.textContent = dykPaused ? tr("dyk_resume", "Resume") : tr("dyk_pause", "Pause");
  const bar = document.getElementById("dyk-progress-bar");
  if (bar) bar.classList.toggle("paused", dykPaused);
}

function renderDykVerseContent(index) {
  const verse = getDykVerse(index, state.lang);
  if (!verse) return;
  document.getElementById("dyk-ref").textContent = verse.ref;
  document.getElementById("dyk-arabic").textContent = verse.arabic;
  document.getElementById("dyk-translation").textContent = `“${verse.translation}”`;
  document.getElementById("dyk-insight").textContent = verse.insight;
}

function showRandomDykVerse(force = false) {
  const popup = document.getElementById("dyk-verse-popup");
  if (!popup || !state.user) return;
  if (!force && (!isDykEnabled() || dykPaused)) return;
  renderDykVerseContent(pickRandomDykIndex());
  popup.classList.remove("hidden");
  popup.classList.remove("dyk-enter");
  void popup.offsetWidth;
  popup.classList.add("dyk-enter");
  updateDykPauseButton();
  restartDykProgressBar();
}

function scheduleDykInterval() {
  if (dykTimer) {
    clearInterval(dykTimer);
    dykTimer = null;
  }
  if (!isDykEnabled() || dykPaused) return;
  dykTimer = setInterval(() => {
    if (state.user && isDykEnabled() && !dykPaused) {
      showRandomDykVerse(false);
    }
  }, DYK_INTERVAL_MS);
}

function startDykRotation() {
  stopDykRotation();
  const toggle = document.getElementById("toggle-dyk-verses");
  if (toggle) toggle.checked = isDykEnabled();
  if (!isDykEnabled()) return;
  dykPaused = false;
  dykInitialTimer = setTimeout(() => {
    if (state.user && isDykEnabled() && !dykPaused) {
      showRandomDykVerse(false);
    }
  }, 3500);
  scheduleDykInterval();
}

function stopDykRotation() {
  if (dykInitialTimer) {
    clearTimeout(dykInitialTimer);
    dykInitialTimer = null;
  }
  if (dykTimer) {
    clearInterval(dykTimer);
    dykTimer = null;
  }
  const popup = document.getElementById("dyk-verse-popup");
  if (popup) popup.classList.add("hidden");
  const bar = document.getElementById("dyk-progress-bar");
  if (bar) bar.classList.remove("running", "paused");
}

function switchAuthTab(tab) {
  setError("auth-error", "");
  setAuthStatus("");
  document.querySelectorAll(".auth-tab").forEach((btn) => {
    const active = btn.dataset.authTab === tab;
    btn.classList.toggle("active", active);
    btn.setAttribute("aria-selected", active ? "true" : "false");
  });
  ["google", "email"].forEach((id) => {
    const panel = document.getElementById(`auth-panel-${id}`);
    if (panel) panel.classList.toggle("hidden", id !== tab);
  });
}

function renderLandingPreview() {
  const sampleButtons = Array.from(document.querySelectorAll("[data-sample]"));
  const previewScoreEl = document.getElementById("lp-preview-score");
  const loc = getPreviewLocale(state.lang);

  sampleButtons.forEach((btn, idx) => {
    const entry = loc.items[idx];
    if (!entry) return;
    const titleEl = btn.querySelector("strong");
    const smallEl = btn.querySelector("small");
    if (titleEl) titleEl.textContent = entry[0];
    if (smallEl) {
      clear(smallEl);
      smallEl.appendChild(document.createTextNode(`${entry[1]} `));
      smallEl.appendChild(el("em", "", entry[2]));
    }
  });

  if (previewScoreEl) {
    const positive = sampleButtons.filter((b) => b.dataset.avoid !== "true");
    const completed = positive.filter((b) => b.classList.contains("done")).length;
    const slips = sampleButtons.filter((b) => b.dataset.avoid === "true" && b.classList.contains("slipped")).length;
    const baseText = loc.ofWord === "/"
      ? `${completed}/${positive.length}`
      : `${completed} ${loc.ofWord} ${positive.length}`;
    previewScoreEl.textContent = slips > 0
      ? `${baseText} · ${slips} ${loc.slipWord}`
      : baseText;
  }
}

function bindEvents() {
  const sampleButtons = Array.from(document.querySelectorAll("[data-sample]"));
  sampleButtons.forEach((btn) => {
    btn.addEventListener("click", () => {
      const check = btn.querySelector(".lp-sample-check");
      if (btn.dataset.avoid === "true") {
        const isSlipped = btn.classList.toggle("slipped");
        if (check) check.textContent = isSlipped ? "!" : "";
      } else {
        const isDone = btn.classList.toggle("done");
        if (check) check.textContent = isDone ? "\u2713" : "";
      }
      renderLandingPreview();
    });
  });
  renderLandingPreview();

  document.querySelectorAll(".auth-tab").forEach((btn) => {
    btn.addEventListener("click", () => switchAuthTab(btn.dataset.authTab));
  });

  document.getElementById("btn-google-signin").addEventListener("click", async () => {
    if (!auth) return;
    setError("auth-error", "");
    setAuthStatus("");
    try {
      await signInWithPopup(auth, new GoogleAuthProvider());
    } catch (err) {
      setError("auth-error", describeWebAuthError(err));
    }
  });

  document.getElementById("btn-email-mode-toggle").addEventListener("click", () => {
    isCreateEmailAccount = !isCreateEmailAccount;
    setError("auth-error", "");
    setAuthStatus("");
    document.getElementById("email-name-group").classList.toggle("hidden", !isCreateEmailAccount);
    document.getElementById("btn-email-submit").textContent = isCreateEmailAccount
      ? tr("auth_submit_up", "Create Account")
      : tr("auth_submit_in", "Sign In");
    document.getElementById("btn-email-mode-toggle").textContent = isCreateEmailAccount
      ? tr("auth_toggle_in", "Have an account?")
      : tr("auth_toggle_up", "Create account");
    document.getElementById("btn-forgot-password").classList.toggle("hidden", isCreateEmailAccount);
    document.getElementById("email-password-input").setAttribute(
      "autocomplete",
      isCreateEmailAccount ? "new-password" : "current-password"
    );
  });

  document.getElementById("auth-panel-email").addEventListener("submit", async (e) => {
    e.preventDefault();
    if (!auth) return;
    setError("auth-error", "");
    setAuthStatus("");
    const emailVal = document.getElementById("email-address-input").value.trim();
    const passVal = document.getElementById("email-password-input").value;
    const nameVal = document.getElementById("email-name-input").value.trim().slice(0, 80);
    if (!emailVal || !emailVal.includes("@")) {
      setError("auth-error", "Please enter a valid email address.");
      return;
    }
    if (!passVal || passVal.length < 6) {
      setError("auth-error", "Password must be at least 6 characters.");
      return;
    }
    const submitBtn = document.getElementById("btn-email-submit");
    submitBtn.disabled = true;
    try {
      if (isCreateEmailAccount) {
        const cred = await createUserWithEmailAndPassword(auth, emailVal, passVal);
        if (nameVal) {
          try {
            await updateProfile(cred.user, { displayName: nameVal });
          } catch (_) {
            // fallback name derived from email
          }
        }
      } else {
        await signInWithEmailAndPassword(auth, emailVal, passVal);
      }
      document.getElementById("email-password-input").value = "";
    } catch (err) {
      setError("auth-error", describeWebAuthError(err));
    } finally {
      submitBtn.disabled = false;
    }
  });

  document.getElementById("btn-forgot-password").addEventListener("click", async () => {
    if (!auth) return;
    setError("auth-error", "");
    setAuthStatus("");
    const emailVal = document.getElementById("email-address-input").value.trim();
    if (!emailVal || !emailVal.includes("@")) {
      setError("auth-error", "Enter your email address first.");
      return;
    }
    try {
      await sendPasswordResetEmail(auth, emailVal);
      setAuthStatus("Password reset link sent to your email.");
    } catch (err) {
      setError("auth-error", describeWebAuthError(err));
    }
  });

  document.getElementById("btn-sign-out").addEventListener("click", async () => {
    teardownListeners();
    stopDykRotation();
    if (auth) await signOut(auth);
  });

  document.getElementById("btn-show-verse-now").addEventListener("click", () => {
    dykPaused = false;
    showRandomDykVerse(true);
    if (isDykEnabled()) scheduleDykInterval();
  });

  document.getElementById("btn-dyk-close").addEventListener("click", () => {
    document.getElementById("dyk-verse-popup").classList.add("hidden");
  });

  document.getElementById("btn-dyk-next").addEventListener("click", () => {
    showRandomDykVerse(true);
    if (isDykEnabled() && !dykPaused) scheduleDykInterval();
  });

  document.getElementById("btn-dyk-pause").addEventListener("click", () => {
    dykPaused = !dykPaused;
    updateDykPauseButton();
    if (dykPaused) {
      if (dykTimer) {
        clearInterval(dykTimer);
        dykTimer = null;
      }
    } else if (isDykEnabled()) {
      restartDykProgressBar();
      scheduleDykInterval();
    }
  });

  document.querySelectorAll("[data-tab]").forEach((btn) => {
    btn.addEventListener("click", () => switchTab(btn.dataset.tab));
  });

  document.querySelectorAll("#tab-today .chip[data-energy]").forEach((btn) => {
    btn.addEventListener("click", () => setTodayEnergy(btn.dataset.energy));
  });

  document.querySelectorAll("#checklist-filters .chip").forEach((btn) => {
    btn.addEventListener("click", () => {
      state.checklistFilter = btn.dataset.filter;
      renderToday();
    });
  });

  document.getElementById("btn-build-reset").addEventListener("click", buildResetPlan);
  document.getElementById("btn-exit-reset").addEventListener("click", exitResetMode);

  document.querySelectorAll("#audit-mood-chips .chip").forEach((btn) => {
    btn.addEventListener("click", () => {
      state.auditMood = btn.dataset.mood;
      document.querySelectorAll("#audit-mood-chips .chip").forEach((b) => {
        b.classList.toggle("active", b.dataset.mood === state.auditMood);
      });
    });
  });

  document.getElementById("btn-save-audit").addEventListener("click", saveAudit);

  document.getElementById("btn-period-weekly").addEventListener("click", () => {
    state.period = "WEEKLY";
    renderProgress();
  });
  document.getElementById("btn-period-monthly").addEventListener("click", () => {
    state.period = "MONTHLY";
    renderProgress();
  });

  document.querySelectorAll(".starter-btn").forEach((btn) => {
    btn.addEventListener("click", () => sendAdvisorQuestion(btn.textContent));
  });

  document.getElementById("advisor-form").addEventListener("submit", async (e) => {
    e.preventDefault();
    const input = document.getElementById("advisor-input");
    const q = input.value;
    input.value = "";
    await sendAdvisorQuestion(q);
  });

  document.getElementById("btn-clear-chat").addEventListener("click", clearAdvisorHistory);

  document.getElementById("btn-open-settings").addEventListener("click", () => {
    if (prayerRemindersCtrl) {
      prayerRemindersCtrl.syncDefaultEmail();
      prayerRemindersCtrl.render();
    }
    document.getElementById("settings-modal").classList.remove("hidden");
  });
  const btnAuditEmail = document.getElementById("btn-audit-email-summary");
  if (btnAuditEmail) {
    btnAuditEmail.addEventListener("click", () => {
      prayerRemindersCtrl?.openEmailSummary();
    });
  }
  const btnAuditCopy = document.getElementById("btn-audit-copy-summary");
  if (btnAuditCopy) {
    btnAuditCopy.addEventListener("click", () => {
      prayerRemindersCtrl?.copySummary();
    });
  }
  document.getElementById("btn-close-settings").addEventListener("click", () => {
    document.getElementById("settings-modal").classList.add("hidden");
  });
  document.getElementById("toggle-ramadan-mode").addEventListener("change", (e) => {
    toggleRamadanMode(Boolean(e.target.checked));
  });
  document.getElementById("btn-toggle-ramadan-quick").addEventListener("click", () => {
    const currentlyOn = Boolean(state.profile?.ramadanModeEnabled);
    toggleRamadanMode(!currentlyOn);
  });
  document.getElementById("toggle-dyk-verses").addEventListener("change", (e) => {
    setDykEnabled(Boolean(e.target.checked));
  });
  document.getElementById("toggle-demo").addEventListener("change", (e) => {
    toggleDemoHistory(Boolean(e.target.checked));
  });

  window.addEventListener("popstate", () => {
    if (activeLearnMore && !window.location.hash.startsWith("#guide/")) {
      closeLearnMore(true);
    }
  });

  window.addEventListener("keydown", (e) => {
    if (e.key === "Escape" && activeLearnMore) {
      closeLearnMore(false);
    }
  });

  initLanguageControls();
}

function getLangSelects() {
  return [
    document.getElementById("lang-select-landing"),
    document.getElementById("lang-select-sidebar"),
    document.getElementById("lang-select-settings")
  ].filter(Boolean);
}

function renderRamadanStaticTexts() {
  document.querySelectorAll("[data-ramadan-i18n]").forEach((node) => {
    const val = ramadanText(state.lang, node.dataset.ramadanI18n);
    if (val) node.textContent = val;
  });
}

function applyAppLanguage(code, persist = true) {
  state.lang = persist ? saveLang(code) : getLanguageMeta(code).code;
  applyDocumentLanguage(state.lang);

  getLangSelects().forEach((sel) => {
    if (sel.value !== state.lang) sel.value = state.lang;
  });

  document.querySelectorAll("[data-i18n]").forEach((node) => {
    node.textContent = tr(node.dataset.i18n, node.textContent);
  });

  document.querySelectorAll("[data-i18n-placeholder]").forEach((node) => {
    node.setAttribute("placeholder", tr(node.dataset.i18nPlaceholder, node.getAttribute("placeholder") || ""));
  });

  document.getElementById("btn-email-submit").textContent = isCreateEmailAccount
    ? tr("auth_submit_up", "Create Account")
    : tr("auth_submit_in", "Sign In");
  document.getElementById("btn-email-mode-toggle").textContent = isCreateEmailAccount
    ? tr("auth_toggle_in", "Have an account?")
    : tr("auth_toggle_up", "Create account");

  renderRamadanStaticTexts();
  updateDykPauseButton();
  renderLandingPreview();
  renderSectionVerses();
  const dykPopup = document.getElementById("dyk-verse-popup");
  if (dykPopup && !dykPopup.classList.contains("hidden") && dykLastIndex >= 0) {
    renderDykVerseContent(dykLastIndex);
  }
  if (activeLearnMore) {
    const lmView = document.getElementById("learn-more-view");
    if (lmView && !lmView.classList.contains("hidden")) {
      renderActiveLearnMore();
    }
  }
  if (prayerRemindersCtrl) {
    prayerRemindersCtrl.render();
    prayerRemindersCtrl.reschedule();
  }
  renderAll();
}

function initLanguageControls() {
  const selects = getLangSelects();
  selects.forEach((sel) => {
    clear(sel);
    LANGUAGES.forEach((lang) => {
      const opt = document.createElement("option");
      opt.value = lang.code;
      opt.textContent = lang.code === "en" ? lang.nativeName : `${lang.nativeName} (${lang.englishName})`;
      sel.appendChild(opt);
    });
    sel.value = state.lang;
    sel.addEventListener("change", (e) => {
      applyAppLanguage(e.target.value, true);
      const meta = getLanguageMeta(state.lang);
      showToast(`${tr("lang_label", "Language")}: ${meta.nativeName}`);
    });
  });
  applyAppLanguage(state.lang, false);
}

let prayerRemindersCtrl = null;
bindEvents();
prayerRemindersCtrl = createPrayerRemindersController({
  getLang: () => state.lang,
  getUserEmail: () => state.user?.email || "",
  getProfile: () => state.profile,
  getTodayPlan: () => getTodayPlan(),
  getTodayAudit: () => getTodayAudit(),
  getTodayKey: () => todayKey(),
  onMarkPrayerDone: async (prayerId) => {
    const plan = getTodayPlan();
    if (!plan) return;
    const target = (plan.prayers || []).find((p) => p.id === prayerId);
    if (target && !target.done) {
      await togglePrayer(plan, prayerId);
    }
  },
  showToast: (msg) => showToast(msg)
});
initFirebase();

