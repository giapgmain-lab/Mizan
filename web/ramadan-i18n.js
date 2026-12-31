// Ramadan Mode 20-language localization hub
import { RAMADAN_I18N_A } from "./ramadan-i18n-a.js";
import { RAMADAN_I18N_B } from "./ramadan-i18n-b.js";

export const RAMADAN_EN = {
  toggle_title: "Ramadan Mode",
  toggle_desc: "Enable the Siyam (fasting), Zakat & Quranic Ramadan checklist.",
  badge: "Ramadan Mode",
  on_label: "Active",
  off_label: "Turn On",
  section_title: "Ramadan Checklist",
  section_sub: "Siyam, Quranic reflection & Zakat — grounded in the Quran.",
  filter_ramadan: "Ramadan",
  cat_siyam: "Siyam",
  cat_quran: "Quran",
  cat_zakat: "Zakat",
  quick_cta_on: "Ramadan Mode On — tap to switch off",
  quick_cta_off: "Preparing for Ramadan? Turn on Siyam, Zakat & Quranic checklists",
  landing_eyebrow: "Seasonal Feature",
  landing_title: "Ramadan Mode — Siyam, Zakat & Quranic Focus",
  landing_body: "Switch on Ramadan Mode anytime to unlock a dedicated, Quran-grounded checklist for fasting (Siyam), Suhoor & Iftar mindfulness, mercy exemptions, Zakat & feeding the needy, daily Tadabbur, night prayer, and Laylatul Qadr — synced live across Android and web.",
  landing_f1: "Siyam & Mercy Exemptions (Surah 2:183–187)",
  landing_f2: "Zakat, Charity & Feeding the Needy (Surah 2:110 • 76:8–9)",
  landing_f3: "Quran Tadabbur, Night Prayer & Laylatul Qadr (Surah 97:1–5)",
  verse_ar: "شَهْرُ رَمَضَانَ الَّذِي أُنزِلَ فِيهِ الْقُرْآنُ هُدًى لِّلنَّاسِ",
  verse_tr: "The month of Ramadan in which was revealed the Quran, a guidance for mankind.",
  verse_ref: "Surah Al-Baqarah 2:185",
  items: {
    rm_suhoor: ["Pre-dawn meal (Suhoor) & clear intention", "Wake before dawn, hydrate calmly, and eat enough to stay steady during work or study."],
    rm_fast: ["Observe today's fast (Siyam) with patience", "Abstain from food and drink from dawn to sunset while keeping your energy composed."],
    rm_iftar: ["Break fast at sunset with gratitude & moderation", "End the fast at nightfall without excess or food waste—start simply with water and thanks."],
    rm_exemption: ["Honor Quranic mercy exemptions honestly", "If ill, traveling, or unable to fast, accept the mercy granted—make up days or feed someone in need."],
    rm_quran: ["Read & reflect on the Quran (Tadabbur)", "Read even one page slowly with meaning and note one clear guidance point to apply today."],
    rm_night_prayer: ["Stand in quiet night prayer & remembrance", "Trade 15 minutes of late scrolling for calm recitation, prayer, and sincere supplication."],
    rm_guard_speech: ["Guard tongue, temper & feeds while fasting", "Fast from arguments, gossip, and outrage clips—let hunger soften your patience everywhere."],
    rm_qadr: ["Seek Laylatul Qadr with focused sincerity", "Especially in the final nights, clear distractions, seek forgiveness, and focus on the Quran."],
    rm_zakat_review: ["Review wealth & calculate Zakat obligation", "Check savings and surplus income transparently so your purifying charity (Zakat) is accurate."],
    rm_zakat_give: ["Pay Zakat or give charity quietly", "Direct purifying charity to those who truly need it without posting or seeking praise."],
    rm_feed_needy: ["Feed someone in need or share iftar", "Sponsor a meal, share groceries, or invite someone to iftar purely for the sake of God."],
    rm_kinship: ["Support relatives, orphans & struggling neighbors", "Check on family, orphans, or quiet neighbors and offer practical help with dignity."]
  }
};

const ALL = { en: RAMADAN_EN, ...RAMADAN_I18N_A, ...RAMADAN_I18N_B };

export function getRamadanLocale(lang) {
  return ALL[lang] || RAMADAN_EN;
}

export function ramadanText(lang, key) {
  const b = ALL[lang] || RAMADAN_EN;
  return b[key] || RAMADAN_EN[key] || "";
}

export function localizeRamadanItem(item, lang) {
  if (!item) return item;
  const b = ALL[lang] || RAMADAN_EN;
  const pair = b.items?.[item.id] || RAMADAN_EN.items?.[item.id];
  if (!pair) return item;
  return {
    ...item,
    title: pair[0],
    modernExample: pair[1]
  };
}
