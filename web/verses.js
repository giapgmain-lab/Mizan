// Verified Quranic verses (Arabic calligraphy, localized meaning across 20 languages, and concise modern reflection)
// Strictly grounded in direct Quranic text for Elwazn authenticated sections and 1-minute "Do you know?" cards.
import { VERSES_I18N_A } from "./verses-i18n-a.js";
import { VERSES_I18N_B } from "./verses-i18n-b.js";

const VERSES_I18N = { ...VERSES_I18N_A, ...VERSES_I18N_B };

export const SECTION_VERSES = {
  today: {
    arabic: "فَإِنَّ مَعَ الْعُسْرِ يُسْرًا ۝ إِنَّ مَعَ الْعُسْرِ يُسْرًا",
    translation: "For indeed, with hardship comes ease. Indeed, with hardship comes ease.",
    ref: "Surah Ash-Sharh 94:5–6",
    note: "Small, steady acts of balance turn heavy days into calm momentum."
  },
  audit: {
    arabic: "وَلْتَنظُرْ نَفْسٌ مَّا قَدَّمَتْ لِغَدٍ",
    translation: "And let every soul look to what it has put forth for tomorrow.",
    ref: "Surah Al-Hashr 59:18",
    note: "Honest evening reflection protects tomorrow's clarity and purpose."
  },
  progress: {
    arabic: "وَأَن لَّيْسَ لِلْإِنسَانِ إِلَّا مَا سَعَىٰ",
    translation: "And that there is not for a person except that for which they strive.",
    ref: "Surah An-Najm 53:39",
    note: "Consistent effort counts more than flawless days."
  },
  rewards: {
    arabic: "إِنَّا لَا نُضِيعُ أَجْرَ مَنْ أَحْسَنَ عَمَلًا",
    translation: "Indeed, We do not allow the reward of those who do good to be lost.",
    ref: "Surah Al-Kahf 18:30",
    note: "Every quiet kept promise and sincere prayer carries lasting weight."
  },
  advisor: {
    arabic: "وَقُل رَّبِّ زِدْنِي عِلْمًا",
    translation: "And say: My Lord, increase me in knowledge.",
    ref: "Surah Ta-Ha 20:114",
    note: "Seek clarity with humility when modern life feels complex."
  }
};

export const DO_YOU_KNOW_VERSES = [
  {
    arabic: "أَلَا بِذِكْرِ اللَّهِ تَطْمَئِنُّ الْقُلُوبُ",
    translation: "Unquestionably, by the remembrance of God hearts find rest.",
    ref: "Surah Ar-Ra'd 13:28",
    insight: "Pause for three calm breaths and remember God before checking the next notification."
  },
  {
    arabic: "إِنَّ الصَّلَاةَ تَنْهَىٰ عَنِ الْفَحْشَاءِ وَالْمُنكَرِ",
    translation: "Indeed, prayer restrains from immorality and wrongdoing.",
    ref: "Surah Al-Ankabut 29:45",
    insight: "Each daily prayer resets your moral compass mid-schedule before drift compounds."
  },
  {
    arabic: "لَا يُكَلِّفُ اللَّهُ نَفْسًا إِلَّا وُسْعَهَا",
    translation: "God does not burden a soul beyond what it can bear.",
    ref: "Surah Al-Baqarah 2:286",
    insight: "On low-energy days, protect the essentials honestly instead of quitting altogether."
  },
  {
    arabic: "وَأَوْفُوا بِالْعَهْدِ إِنَّ الْعَهْدَ كَانَ مَسْئُولًا",
    translation: "And fulfill every commitment; indeed, commitment will be questioned.",
    ref: "Surah Al-Isra 17:34",
    insight: "Replying on time, honoring deadlines, and keeping family promises are daily acts of faith."
  },
  {
    arabic: "ادْفَعْ بِالَّتِي هِيَ أَحْسَنُ",
    translation: "Repel what is harmful with that which is better.",
    ref: "Surah Fussilat 41:34",
    insight: "A calm, dignified reply defuses conflict far better than matching someone's anger."
  },
  {
    arabic: "وَتَعَاوَنُوا عَلَى الْبِرِّ وَالتَّقْوَىٰ",
    translation: "And cooperate in righteousness and mindfulness, not in sin and aggression.",
    ref: "Surah Al-Ma'idah 5:2",
    insight: "Choose workplaces, teams, and group chats that lift character rather than reward gossip."
  },
  {
    arabic: "فَاذْكُرُونِي أَذْكُرْكُمْ وَاشْكُرُوا لِي وَلَا تَكْفُرُونِ",
    translation: "So remember Me; I will remember you. And be grateful to Me and do not deny Me.",
    ref: "Surah Al-Baqarah 2:152",
    insight: "Gratitude interrupts lifestyle comparison and centers your mind on what is already enough."
  },
  {
    arabic: "يَا أَيُّهَا الَّذِينَ آمَنُوا إِن جَاءَكُمْ فَاسِقٌ بِنَبَإٍ فَتَبَيَّنُوا",
    translation: "O you who believe, if a report reaches you, verify it first.",
    ref: "Surah Al-Hujurat 49:6",
    insight: "Fact-checking before forwarding viral clips protects real people and your own integrity."
  },
  {
    arabic: "وَالسَّمَاءَ رَفَعَهَا وَوَضَعَ الْمِيزَانَ ۝ أَلَّا تَطْغَوْا فِي الْمِيزَانِ",
    translation: "And the heaven He raised and set the balance, that you not transgress in the balance.",
    ref: "Surah Ar-Rahman 55:7–8",
    insight: "Fairness in pricing, credit, effort, and family time mirrors cosmic equilibrium."
  },
  {
    arabic: "قُل لِّعِبَادِي يَقُولُوا الَّتِي هِيَ أَحْسَنُ",
    translation: "Tell My servants to say that which is best.",
    ref: "Surah Al-Isra 17:53",
    insight: "Tone matters as much as truth — especially in short texts and tense meetings."
  },
  {
    arabic: "وَلَا تَقْفُ مَا لَيْسَ لَكَ بِهِ عِلْمٌ",
    translation: "And do not pursue that of which you have no knowledge.",
    ref: "Surah Al-Isra 17:36",
    insight: "Staying silent until facts are clear saves energy and preserves trust."
  },
  {
    arabic: "وَقَضَىٰ رَبُّكَ أَلَّا تَعْبُدُوا إِلَّا إِيَّاهُ وَبِالْوَالِدَيْنِ إِحْسَانًا",
    translation: "And your Lord has decreed that you worship none but Him, and to parents show excellence.",
    ref: "Surah Al-Isra 17:23",
    insight: "A brief sincere call or patient tone with parents anchors a busy week."
  },
  {
    arabic: "وَجَعَلْنَا نَوْمَكُمْ سُبَاتًا",
    translation: "And We made your sleep a means for rest.",
    ref: "Surah An-Naba 78:9",
    insight: "Protecting sleep from late-night scrolling guards tomorrow's patience and clarity."
  },
  {
    arabic: "وَلَا تُسْرِفُوا إِنَّهُ لَا يُحِبُّ الْمُسْرِفِينَ",
    translation: "And do not be wasteful; indeed, He does not love the extravagant.",
    ref: "Surah Al-An'am 6:141",
    insight: "Mindful spending, less food waste, and intentional screen limits cultivate quiet freedom."
  },
  {
    arabic: "إِنَّ اللَّهَ يَأْمُرُ بِالْعَدْلِ وَالْإِحْسَانِ",
    translation: "Indeed, God commands justice and excellence.",
    ref: "Surah An-Nahl 16:90",
    insight: "Even small anonymous tasks deserve honesty and thoughtful craftsmanship."
  },
  {
    arabic: "فَمَن يَعْمَلْ مِثْقَالَ ذَرَّةٍ خَيْرًا يَرَهُ",
    translation: "So whoever does an atom's weight of good will see it.",
    ref: "Surah Az-Zalzalah 99:7",
    insight: "No quiet kindness, fair deal, or sincere apology ever goes unnoticed."
  },
  {
    arabic: "إِنَّ مَعَ الْعُسْرِ يُسْرًا",
    translation: "Indeed, with hardship comes ease.",
    ref: "Surah Ash-Sharh 94:6",
    insight: "Difficulty and relief often coexist — stay steady and keep showing up gently."
  },
  {
    arabic: "يُرِيدُ اللَّهُ بِكُمُ الْيُسْرَ وَلَا يُرِيدُ بِكُمُ الْعُسْرَ",
    translation: "God intends ease for you and does not intend hardship for you.",
    ref: "Surah Al-Baqarah 2:185",
    insight: "Simple, sustainable daily habits outlast guilt-driven extremes."
  }
];

export function getSectionVerse(slot, lang = "en") {
  const base = SECTION_VERSES[slot];
  if (!base) return null;
  const localized = VERSES_I18N[lang]?.section?.[slot];
  if (!localized) return base;
  return {
    ...base,
    translation: localized[0] || base.translation,
    note: localized[1] || base.note
  };
}

export function getDykVerse(index, lang = "en") {
  const safeIdx = Math.max(0, Math.min(DO_YOU_KNOW_VERSES.length - 1, Number(index) || 0));
  const base = DO_YOU_KNOW_VERSES[safeIdx];
  const localized = VERSES_I18N[lang]?.dyk?.[safeIdx];
  if (!localized) return base;
  return {
    ...base,
    translation: localized[0] || base.translation,
    insight: localized[1] || base.insight
  };
}
