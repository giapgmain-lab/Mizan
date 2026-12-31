import { MUSLIM_TRANSLATIONS } from "./i18n-muslim.js";
import { GLOBAL_TRANSLATIONS } from "./i18n-global.js";

export const LANG_PREF_KEY = "elwazn_lang";

export const LANGUAGES = [
  { code: "en", nativeName: "English", englishName: "English", dir: "ltr" },
  { code: "ar", nativeName: "العربية", englishName: "Arabic", dir: "rtl" },
  { code: "ur", nativeName: "اردو", englishName: "Urdu", dir: "rtl" },
  { code: "fa", nativeName: "فارسی", englishName: "Persian", dir: "rtl" },
  { code: "bn", nativeName: "বাংলা", englishName: "Bengali", dir: "ltr" },
  { code: "id", nativeName: "Bahasa Indonesia", englishName: "Indonesian", dir: "ltr" },
  { code: "ms", nativeName: "Bahasa Melayu", englishName: "Malay", dir: "ltr" },
  { code: "tr", nativeName: "Türkçe", englishName: "Turkish", dir: "ltr" },
  { code: "fr", nativeName: "Français", englishName: "French", dir: "ltr" },
  { code: "es", nativeName: "Español", englishName: "Spanish", dir: "ltr" },
  { code: "hi", nativeName: "हिन्दी", englishName: "Hindi", dir: "ltr" },
  { code: "zh", nativeName: "中文", englishName: "Chinese", dir: "ltr" },
  { code: "ru", nativeName: "Русский", englishName: "Russian", dir: "ltr" },
  { code: "pt", nativeName: "Português", englishName: "Portuguese", dir: "ltr" },
  { code: "de", nativeName: "Deutsch", englishName: "German", dir: "ltr" },
  { code: "sw", nativeName: "Kiswahili", englishName: "Swahili", dir: "ltr" },
  { code: "ha", nativeName: "Hausa", englishName: "Hausa", dir: "ltr" },
  { code: "ps", nativeName: "پښتو", englishName: "Pashto", dir: "rtl" },
  { code: "uz", nativeName: "Oʻzbekcha", englishName: "Uzbek", dir: "ltr" },
  { code: "ta", nativeName: "தமிழ்", englishName: "Tamil", dir: "ltr" }
];

const EN_TRANSLATIONS = {
  nav_what: "What It Is",
  nav_how: "How It Works",
  nav_why: "Why Elwazn",
  nav_who: "Who It's For",
  nav_signin: "Sign In",
  hero_eyebrow: "Contemporary Quranic Accountability",
  hero_ayah_tr: "“And the heaven He raised and established the balance.” — Surah Ar-Rahman, 55:7",
  hero_h1_pre: "Live a clear, balanced",
  hero_h1_em: "Quranic life",
  hero_h1_post: "in the modern world.",
  hero_lead: "Elwazn translates timeless Quranic guidance into one calm daily checklist — built for modern work, digital habits, finance, family life, and honest self-accountability.",
  hero_cta_primary: "Start Your Daily Checklist",
  hero_cta_secondary: "See How It Works",
  m_prayers: "Daily Prayers",
  m_mustdo: "Must-Do Duties",
  m_mustavoid: "Must-Avoid Lines",
  m_live: "Live",
  m_sync: "Android & Web Sync",
  auth_title: "Welcome to Elwazn",
  auth_sub: "Sign in to sync your daily checklist across Android & web.",
  auth_tab_google: "Google",
  auth_tab_email: "Email",
  auth_google_note: "Recommended for instant two-way sync with the Elwazn Android app.",
  auth_google_btn: "Sign in with Google",
  auth_name_lbl: "Display name (optional)",
  auth_name_ph: "Your name",
  auth_email_lbl: "Email address",
  auth_email_ph: "you@example.com",
  auth_pass_lbl: "Password",
  auth_pass_ph: "At least 6 characters",
  auth_submit_in: "Sign In",
  auth_submit_up: "Create Account",
  auth_toggle_up: "Create account",
  auth_toggle_in: "Have an account?",
  auth_forgot: "Forgot password?",
  auth_foot: "Private, encrypted per-account sync. Sign in with the same method on Android & web.",
  caption_tr: "“Indeed, prayer restrains from immorality and wrongdoing.” — Surah Al-Ankabut, 29:45",
  what_eyebrow: "What Is Elwazn?",
  what_h2: "Faith made clear for everyday life.",
  what_sub: "Elwazn (“The Measure”) is a personal Quranic accountability companion for modern Muslims. It brings your entire day into three calm, measurable commitments grounded directly in the Quran.",
  p1_title: "5 Mandatory Daily Prayers",
  p1_body: "Fajr, Dhuhr, Asr, Maghrib, and Isha — anchored calmly into modern schedules, meetings, classes, and commutes so your day always returns to stillness.",
  p2_title: "10 Core Must-Do Obligations",
  p2_body: "Truthfulness, keeping promises, caring for parents, charity, fairness at work, patience, gratitude, and mindful restraint — paired with crisp modern-life actions.",
  p3_title: "12 Must-Avoid Boundaries",
  p3_body: "Honest tracking of clear Quranic red lines — deception, backbiting, arrogance, exploiting others with usury, injustice, and distraction — with calm recovery plans.",
  prev_eyebrow: "Interactive Preview",
  prev_h2: "Calm clarity in every single check-in.",
  prev_body1: "Every item in Elwazn explains why it matters today with a direct Surah reference and a real contemporary example.",
  prev_body2: "Try tapping an item on the right to feel how effortless daily accountability becomes.",
  prev_note: "This is an interactive sample preview. Sign in above to track your real synced daily plan.",
  prev_label: "Sample Day",
  prev_title: "Today's Balance",
  how_eyebrow: "How To Use Elwazn",
  how_h2: "Four simple steps, every single day.",
  how_sub: "Designed to take less than three minutes a day while building lasting discipline, honesty, and peace of mind.",
  s1_title: "Sign In Once",
  s1_body: "Use Google or Email on both the Android app and this website. Your profile, streak, and daily plan stay synchronized automatically.",
  s2_title: "Check Off Your Day",
  s2_body: "Mark completed prayers and Must-Do obligations as you move through your schedule. Each item includes a modern example and Quranic reference.",
  s3_title: "Stay Honest & Reset",
  s3_body: "When a Must-Avoid slip happens, log it honestly. 3+ slips triggers a focused Reset Plan to bounce back.",
  s4_title: "Close With Clarity",
  s4_body: "Finish with a 60-second evening audit, review calm progress trends, and ask the Quran-grounded Advisor.",
  why_eyebrow: "Why Elwazn Was Created",
  why_tr: "“So remind, if the reminder should benefit.” — Surah Al-A'la, 87:9",
  why_h2: "Modern life moves fast. Our principles shouldn't get lost in the noise.",
  why_p1: "Today's Muslims navigate digital feeds engineered for distraction, complex modern finance, and demanding workplaces. It is easy to feel disconnected from clear guidance during an ordinary afternoon.",
  why_p2: "Elwazn was built to return directly to the clarity, mercy, and moral backbone of the Quran — without shaming, noise, or over-complication.",
  who_eyebrow: "Who Can Use Elwazn?",
  who_h2: "Built for every Muslim living in the contemporary world.",
  who_sub: "Whether you are strengthening long-standing habits or starting from square one, Elwazn meets you where life actually happens.",
  a1_tag: "Workplace & Career",
  a1_title: "Professionals & Builders",
  a1_body: "Keep integrity at the center of contracts, deadlines, leadership, remote work, and financial decisions.",
  a2_tag: "Growth & Rhythm",
  a2_title: "Students & Young Adults",
  a2_body: "Anchor busy semesters, exams, and social media habits around the five daily prayers.",
  a3_tag: "Home & Example",
  a3_title: "Parents & Families",
  a3_body: "Cultivate patience, gratitude, truthful speech, and calm daily routines together.",
  a4_tag: "Renewal & Peace",
  a4_title: "Anyone Seeking a Fresh Start",
  a4_body: "No judgment, no overwhelm. Honest tracking and structured Reset Plans help you pick yourself up cleanly.",
  close_tr: "“God intends for you ease and does not intend for you hardship.” — Surah Al-Baqarah, 2:185",
  close_h2: "Begin your day with balance.",
  close_sub: "Sign in on the web or Android and carry one quiet, trustworthy Quranic compass wherever you go.",
  close_cta: "Sign In / Create Account",
  footer_sub: "Direct Quranic principles for contemporary daily life.",
  lang_label: "Language",
  synced: "Synced",
  nav_today: "Today",
  nav_audit: "EOD Audit",
  nav_progress: "Progress",
  nav_rewards: "Rewards",
  nav_advisor: "Advisor",
  bnav_today: "Today",
  bnav_audit: "Audit",
  bnav_progress: "Progress",
  bnav_rewards: "Rewards",
  bnav_advisor: "Advisor",
  sidebar_blessing: "Live today in measured stillness & sincerity.",
  btn_random_verse: "Random Verse",
  btn_settings: "Settings",
  btn_sign_out: "Sign out",
  greet_morning: "Good morning",
  greet_afternoon: "Good afternoon",
  greet_evening: "Good evening",
  salam_prefix: "Salam,",
  streak_suffix: "day streak",
  grace_suffix: "Grace",
  reset_active: "Reset Active",
  resets_suffix: "Resets",
  master_journey: "Master Journey",
  to_mastery: "to Mastery",
  today_word: "Today",
  daily_accountability: "Daily Accountability",
  prayers_word: "Prayers",
  mustdo_word: "Must-Do",
  boundaries_clear: "Boundaries clear:",
  slips_label: "Must-Avoid slips:",
  energy_low: "Low",
  energy_steady: "Steady",
  energy_energized: "Energized",
  filter_all: "All",
  filter_focus: "Focus",
  filter_prayers: "Prayers",
  filter_mustavoid: "Must-Avoid",
  filter_mustdo: "Must-Do",
  sec_focus: "Today's Focus Actions",
  sec_recovery_focus: "Recovery Focus Actions",
  sec_prayers: "Mandatory Prayers",
  sec_avoid: "Did I break any Must-Avoid?",
  sec_mustdo: "Daily Must-Do Checklist",
  done_word: "Done",
  prayed_word: "Prayed",
  clear_word: "Clear",
  slip_word: "Slip",
  each_word: "each",
  btn_build_reset: "Build Reset Plan",
  btn_refresh_reset: "Refresh Reset Plan",
  btn_exit_reset: "Exit Reset",
  audit_eyebrow: "Evening Muhasabah",
  audit_title: "60-Second EOD Audit",
  audit_sub: "Honest daily review—prayers, obligations, and boundaries.",
  audit_slips: "Slips",
  audit_mood_q: "How did your energy feel?",
  audit_ref_lbl: "1-sentence reflection (optional)",
  audit_ref_ph: "e.g., Afternoon felt rushed, mornings felt calm.",
  audit_save: "Save Audit (+4% Journey)",
  audit_update: "Update Today's Audit",
  audit_nailed: "What You Nailed",
  audit_slipped: "What Slipped",
  audit_tweak: "One Tweak for Tomorrow",
  prog_eyebrow: "Measured Consistency",
  prog_title: "Progress Analytics",
  prog_sub: "Calm trends over perfection.",
  period_weekly: "Weekly",
  period_monthly: "Monthly",
  kpi_avg: "Average",
  kpi_days: "Days Logged",
  kpi_best: "Best Day",
  kpi_avg_prayers: "Avg Prayers",
  kpi_clean: "Clean Days",
  kpi_slips: "Total Slips",
  chart_week: "Daily Completion (Last 7 Days)",
  chart_month: "Daily Completion (30-Day Window)",
  pillar_balance: "5-Pillar Balance",
  insight_title: "AI Pattern Insight",
  rew_eyebrow: "Steadfastness & Growth",
  rew_title: "Rewards & Mastery",
  rew_sub: "Every quiet check-in builds lasting alignment.",
  rew_path: "Path to Elwazn Mastery",
  rew_ladder: "Milestone Ladder",
  rew_badges: "Achievement Badges",
  rew_themes: "Calming Accent Themes",
  adv_eyebrow: "Quranic Perspective",
  adv_title: "Ask Elwazn",
  adv_sub: "Synced guidance for modern life.",
  btn_clear: "Clear",
  btn_send: "Send",
  adv_ph: "Ask anything on your mind...",
  adv_thinking: "Elwazn is thinking...",
  adv_s1: "How do I handle a toxic coworker?",
  adv_s2: "How should I approach a mortgage or modern banking?",
  adv_s3: "I feel burned out and distracted",
  dyk_badge: "Do you know?",
  dyk_pause: "Pause",
  dyk_resume: "Resume",
  dyk_next: "Next Verse",
  settings_title: "Settings",
  btn_close: "Close",
  settings_dyk_title: "1-Minute Quranic Reflections",
  settings_dyk_desc: "Show a random “Do you know?” Quranic verse card every minute.",
  settings_demo_title: "14-Day Demo History",
  settings_demo_desc: "Seed sample logs so charts are immediately testable across web & mobile.",
  settings_lang_desc: "Translate the landing page and every section of the app."
};

export const TRANSLATIONS = {
  en: EN_TRANSLATIONS,
  ...MUSLIM_TRANSLATIONS,
  ...GLOBAL_TRANSLATIONS
};

export function resolveLang(code) {
  const clean = String(code || "").toLowerCase().trim();
  return LANGUAGES.some((l) => l.code === clean) ? clean : "en";
}

export function getLanguageMeta(code) {
  const safe = resolveLang(code);
  return LANGUAGES.find((l) => l.code === safe) || LANGUAGES[0];
}

export function loadSavedLang() {
  try {
    const saved = localStorage.getItem(LANG_PREF_KEY);
    if (saved) return resolveLang(saved);
  } catch (_) {
    // ignore storage errors
  }
  const browser = (navigator.language || "en").slice(0, 2).toLowerCase();
  return LANGUAGES.some((l) => l.code === browser) ? browser : "en";
}

export function saveLang(code) {
  const safe = resolveLang(code);
  try {
    localStorage.setItem(LANG_PREF_KEY, safe);
  } catch (_) {
    // ignore storage errors
  }
  return safe;
}

export function t(lang, key, fallback) {
  const safe = resolveLang(lang);
  const dict = TRANSLATIONS[safe] || EN_TRANSLATIONS;
  return dict[key] ?? EN_TRANSLATIONS[key] ?? fallback ?? key;
}

export function applyDocumentLanguage(code) {
  const meta = getLanguageMeta(code);
  document.documentElement.lang = meta.code;
  document.documentElement.dir = meta.dir;
  return meta;
}
