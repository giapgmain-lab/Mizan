// Shared daily Quranic accountability checklist catalog matching Android DailyChecklistCatalog.kt
export const MUST_AVOID_RESET_THRESHOLD = 3;
export const PRAYER_REWARD_PCT = 1;
export const MUST_DO_REWARD_PCT = 1;
export const FOCUS_ACTION_REWARD_PCT = 2;
export const AVOID_SLIP_PENALTY_PCT = 2;
export const RESET_TRIGGER_EXTRA_PENALTY_PCT = 5;
export const RAMADAN_ITEM_REWARD_PCT = 1;

export function ramadanCategory(id) {
  if (id === "rm_suhoor" || id === "rm_fast" || id === "rm_iftar" || id === "rm_exemption") {
    return "SIYAM";
  }
  if (id === "rm_zakat_review" || id === "rm_zakat_give" || id === "rm_feed_needy" || id === "rm_kinship") {
    return "ZAKAT";
  }
  return "QURAN";
}

export function defaultFocusTasks() {
  return [
    { id: "t1", title: "Take 3 quiet breaths before unlocking your phone", pillar: "MIND", takeaway: "Mindful stillness resets attention before digital noise begins.", verseRef: "Surah 13:28", done: false, points: 20 },
    { id: "t2", title: "Complete one small promise you made to yourself", pillar: "INTEGRITY", takeaway: "Kept micro-commitments quietly rebuild self-trust.", verseRef: "Surah 17:34", done: false, points: 20 },
    { id: "t3", title: "Skip one impulse scroll by switching apps away", pillar: "MIND", takeaway: "Reducing friction around calm beats relying on willpower.", verseRef: "Surah 23:3", done: false, points: 20 },
    { id: "t4", title: "Pause 2 seconds before replying to a tricky message", pillar: "SPEECH", takeaway: "Brief space turns reaction into thoughtful response.", verseRef: "Surah 41:34", done: false, points: 20 },
    { id: "t5", title: "Set a calm stopping time for work screens tonight", pillar: "BALANCE", takeaway: "Rest protects tomorrow's clarity and emotional patience.", verseRef: "Surah 78:9", done: false, points: 20 }
  ];
}

export function defaultPrayers() {
  return [
    {
      id: "fajr",
      name: "Fajr",
      windowLabel: "Dawn",
      modernTip: "Start the morning with stillness before opening emails, news, or social feeds.",
      verseRef: "Surah 17:78 • 11:114",
      done: false
    },
    {
      id: "dhuhr",
      name: "Dhuhr",
      windowLabel: "Midday",
      modernTip: "Block 10 quiet minutes on your calendar to reset focus in the middle of the workday.",
      verseRef: "Surah 17:78 • 30:18",
      done: false
    },
    {
      id: "asr",
      name: "Asr",
      windowLabel: "Afternoon",
      modernTip: "Protect the late-afternoon anchor when fatigue makes distraction and reactivity loudest.",
      verseRef: "Surah 2:238 • 30:18",
      done: false
    },
    {
      id: "maghrib",
      name: "Maghrib",
      windowLabel: "Sunset",
      modernTip: "Mark the transition from work mode to family, rest, and gratitude.",
      verseRef: "Surah 11:114 • 30:17",
      done: false
    },
    {
      id: "isha",
      name: "Isha",
      windowLabel: "Night",
      modernTip: "Close the day with honesty and peace before screens pull you into late scrolling.",
      verseRef: "Surah 17:78 • 24:58",
      done: false
    }
  ];
}

export function defaultMustDos() {
  return [
    {
      id: "md_truth",
      title: "Practice honesty & truthfulness",
      pillar: "INTEGRITY",
      modernExample: "Share accurate numbers at work, disclose AI assistance when relevant, and skip exaggerations in updates or resumes.",
      verseRef: "Surah 9:119 • 2:42",
      resetTip: "",
      done: false
    },
    {
      id: "md_promises",
      title: "Keep promises, contracts & deadlines",
      pillar: "INTEGRITY",
      modernExample: "Deliver commitments on time; if a delay is unavoidable, message early and renegotiate clearly.",
      verseRef: "Surah 17:34 • 5:1",
      resetTip: "",
      done: false
    },
    {
      id: "md_fairness",
      title: "Act with justice & fairness",
      pillar: "INTEGRITY",
      modernExample: "Credit teammates properly, price goods/services transparently, and judge disputes on facts rather than bias.",
      verseRef: "Surah 4:135 • 16:90",
      resetTip: "",
      done: false
    },
    {
      id: "md_gratitude",
      title: "Pause for remembrance & gratitude",
      pillar: "MIND",
      modernExample: "Take two unhurried screen-free moments to remember God and genuinely thank someone who helped you.",
      verseRef: "Surah 14:7 • 13:28",
      resetTip: "",
      done: false
    },
    {
      id: "md_family",
      title: "Respect & care for parents & family",
      pillar: "SPEECH",
      modernExample: "Call or check in patiently with parents or relatives, listen without interrupting, and offer real support.",
      verseRef: "Surah 17:23-24 • 31:14",
      resetTip: "",
      done: false
    },
    {
      id: "md_giving",
      title: "Give & support people in need",
      pillar: "FINANCE",
      modernExample: "Set aside clean money, food, skills, or mentorship for someone who needs a lift—quietly, not for clout.",
      verseRef: "Surah 2:267 • 2:274",
      resetTip: "",
      done: false
    },
    {
      id: "md_kind_speech",
      title: "Use calm, respectful speech",
      pillar: "SPEECH",
      modernExample: "Keep texts, DMs, and meetings courteous; challenge weak ideas without belittling the person.",
      verseRef: "Surah 17:53 • 2:83",
      resetTip: "",
      done: false
    },
    {
      id: "md_clean_wealth",
      title: "Earn cleanly & avoid waste",
      pillar: "FINANCE",
      modernExample: "Spend with balance between excess and stinginess, finish leftovers, and earn only from transparent value.",
      verseRef: "Surah 25:67 • 4:29",
      resetTip: "",
      done: false
    },
    {
      id: "md_humility",
      title: "Walk with humility & forgive slights",
      pillar: "MIND",
      modernExample: "Own mistakes cleanly without defensive excuses, stay composed in traffic or threads, and let minor offenses go.",
      verseRef: "Surah 25:63 • 3:134",
      resetTip: "",
      done: false
    },
    {
      id: "md_verify",
      title: "Seek knowledge & verify facts",
      pillar: "BALANCE",
      modernExample: "Learn something useful today and double-check headlines, clips, or screenshots before sharing or reacting.",
      verseRef: "Surah 20:114 • 17:36",
      resetTip: "",
      done: false
    }
  ];
}

export function defaultMustAvoids() {
  return [
    {
      id: "ma_ego",
      title: "Worshipping ego, clout or status",
      pillar: "MIND",
      modernExample: "Modern example: Compromising values for likes, flexing purchases for validation, or treating money/fame as ultimate authority.",
      verseRef: "Surah 31:13 • 31:18",
      resetTip: "Mute vanity metrics for 24 hours and do one good deed nobody else will see.",
      done: false
    },
    {
      id: "ma_deception",
      title: "Lying, fraud or misleading spin",
      pillar: "INTEGRITY",
      modernExample: "Modern example: Faking reports or metrics, hiding product defects, fabricating excuses, or passing off unverified AI claims as fact.",
      verseRef: "Surah 83:1-3 • 16:105",
      resetTip: "Correct one inaccurate statement directly today, even if it feels uncomfortable.",
      done: false
    },
    {
      id: "ma_backbiting",
      title: "Backbiting, gossip or mockery",
      pillar: "SPEECH",
      modernExample: "Modern example: Venting about a coworker in side DMs, trading group-chat rumors, or mocking someone online.",
      verseRef: "Surah 49:11-12 • 104:1",
      resetTip: "Leave or mute the gossip thread and speak only what you would say calmly to their face.",
      done: false
    },
    {
      id: "ma_usury",
      title: "Taking/charging usury or exploitative profit",
      pillar: "FINANCE",
      modernExample: "Modern example: Charging predatory interest, profiting from desperate debt, or offering exploitative lending terms.",
      verseRef: "Surah 2:275-279 • 3:130",
      resetTip: "Review any lending or pricing terms you control to ensure they remain fair and non-exploitative.",
      done: false
    },
    {
      id: "ma_cheating",
      title: "Unfair taking, cheating or unpaid work",
      pillar: "FINANCE",
      modernExample: "Modern example: Padding expenses, pirating paid software/media, withholding freelancer pay, or logging unworked hours.",
      verseRef: "Surah 2:188 • 4:29",
      resetTip: "Pay or return what is owed promptly and audit one recurring charge or time log honestly.",
      done: false
    },
    {
      id: "ma_parents_neglect",
      title: "Harshness to parents or cutting family ties",
      pillar: "SPEECH",
      modernExample: "Modern example: Snapping out of stress, giving silent treatment, or repeatedly brushing off reasonable care and contact.",
      verseRef: "Surah 17:23 • 47:22-23",
      resetTip: "Send one sincere apology or calm 5-minute check-in message today without waiting for perfection.",
      done: false
    },
    {
      id: "ma_indecency",
      title: "Crossing modesty & digital purity boundaries",
      pillar: "BALANCE",
      modernExample: "Modern example: Explicit late-night browsing, inappropriate DMs, or private habits you would hide from people you respect.",
      verseRef: "Surah 24:30-31 • 17:32",
      resetTip: "Enable app/site limits tonight and keep your phone charging outside the bedroom.",
      done: false
    },
    {
      id: "ma_intoxicants",
      title: "Intoxicants or mind-numbing abuse",
      pillar: "BALANCE",
      modernExample: "Modern example: Alcohol, recreational drugs, or compulsive numbing that clouds judgment and causes neglected responsibilities.",
      verseRef: "Surah 5:90-91 • 2:219",
      resetTip: "Clear triggers from your immediate environment and replace stress escapes with a walk, water, and prayer.",
      done: false
    },
    {
      id: "ma_aggression",
      title: "Anger, bullying or harming others",
      pillar: "SPEECH",
      modernExample: "Modern example: Sending rage texts, intimidating someone junior, road rage, or escalating arguments to win.",
      verseRef: "Surah 3:134 • 42:40",
      resetTip: "Draft hot replies in notes first and wait 15 minutes plus 3 deep breaths before sending anything.",
      done: false
    },
    {
      id: "ma_waste_envy",
      title: "Waste, greed, hoarding or envy",
      pillar: "FINANCE",
      modernExample: "Modern example: Tossing edible food, status impulse-buying, doom-comparing lifestyles, or refusing to share when able.",
      verseRef: "Surah 17:26-27 • 102:1-2",
      resetTip: "Unfollow 3 comparison-heavy accounts and donate or plan a meal from what you already have.",
      done: false
    },
    {
      id: "ma_rumors",
      title: "Spreading unverified rumors or false blame",
      pillar: "INTEGRITY",
      modernExample: "Modern example: Forwarding viral outrage clips unchecked, jumping to worst-case accusations, or amplifying misinformation.",
      verseRef: "Surah 49:6 • 17:36",
      resetTip: "Verify from two primary sources before forwarding—or stay silent until facts are clear.",
      done: false
    },
    {
      id: "ma_corruption",
      title: "Bribery, favoritism or breaking trust",
      pillar: "INTEGRITY",
      modernExample: "Modern example: Accepting kickbacks, unfair hiring favors, leaking private screenshots, or sharing confidential work data.",
      verseRef: "Surah 8:27 • 2:188",
      resetTip: "Keep private conversations locked down and recuse yourself whenever a conflict of interest appears.",
      done: false
    }
  ];
}

export function defaultRamadanItems() {
  return [
    {
      id: "rm_suhoor",
      title: "Pre-dawn meal (Suhoor) & clear intention",
      pillar: "BALANCE",
      modernExample: "Wake before the white thread of dawn separates from the black, hydrate calmly, and eat enough to stay steady during work or study.",
      verseRef: "Surah 2:187",
      resetTip: "",
      done: false
    },
    {
      id: "rm_fast",
      title: "Observe today's fast (Siyam) with patience",
      pillar: "BALANCE",
      modernExample: "Abstain from food, drink, and sensual indulgence from dawn until sunset while keeping your energy composed through daily duties.",
      verseRef: "Surah 2:183",
      resetTip: "",
      done: false
    },
    {
      id: "rm_iftar",
      title: "Break fast at sunset with gratitude & moderation",
      pillar: "BALANCE",
      modernExample: "End the fast at nightfall without overeating or wasting food—begin simply with water and a calm pause of thanks.",
      verseRef: "Surah 2:187 • 7:31",
      resetTip: "",
      done: false
    },
    {
      id: "rm_exemption",
      title: "Honor Quranic mercy exemptions honestly",
      pillar: "BALANCE",
      modernExample: "If ill, traveling, or unable to fast, take the mercy God granted without guilt—plan make-up days or feed a person in need instead.",
      verseRef: "Surah 2:184–185",
      resetTip: "",
      done: false
    },
    {
      id: "rm_quran",
      title: "Read & reflect on the Quran (Tadabbur)",
      pillar: "MIND",
      modernExample: "Read even one page slowly with meaning in your language and note one clear guidance point to apply before tonight.",
      verseRef: "Surah 2:185 • 38:29",
      resetTip: "",
      done: false
    },
    {
      id: "rm_night_prayer",
      title: "Stand in quiet night prayer & remembrance",
      pillar: "MIND",
      modernExample: "Trade 15 minutes of late-night scrolling for calm recitation, prayer, and sincere personal supplication in the stillness of night.",
      verseRef: "Surah 73:2–4 • 17:79",
      resetTip: "",
      done: false
    },
    {
      id: "rm_guard_speech",
      title: "Guard tongue, temper & feeds while fasting",
      pillar: "SPEECH",
      modernExample: "Fast from arguments, sarcasm, gossip, and outrage clips too—let hunger soften your patience in chats, traffic, and meetings.",
      verseRef: "Surah 49:12 • 17:53",
      resetTip: "",
      done: false
    },
    {
      id: "rm_qadr",
      title: "Seek Laylatul Qadr with focused sincerity",
      pillar: "MIND",
      modernExample: "Especially in the final nights, clear distractions, ask forgiveness sincerely, and dedicate extra stillness to the Quran and prayer.",
      verseRef: "Surah 97:1–5",
      resetTip: "",
      done: false
    },
    {
      id: "rm_zakat_review",
      title: "Review wealth & calculate Zakat obligation",
      pillar: "FINANCE",
      modernExample: "Check savings, investments, and surplus income transparently in a sheet so your purifying charity (Zakat) is accurate and intentional.",
      verseRef: "Surah 2:110 • 9:103",
      resetTip: "",
      done: false
    },
    {
      id: "rm_zakat_give",
      title: "Pay Zakat or give charity quietly",
      pillar: "FINANCE",
      modernExample: "Direct purifying charity to those who truly need it—the poor, indebted, wayfarers, and vulnerable—without posting or seeking praise.",
      verseRef: "Surah 2:274 • 9:60",
      resetTip: "",
      done: false
    },
    {
      id: "rm_feed_needy",
      title: "Feed someone in need or share iftar",
      pillar: "FINANCE",
      modernExample: "Sponsor a meal, share groceries, or invite a neighbor/colleague to iftar simply for the sake of God, expecting nothing in return.",
      verseRef: "Surah 76:8–9 • 2:184",
      resetTip: "",
      done: false
    },
    {
      id: "rm_kinship",
      title: "Support relatives, orphans & struggling neighbors",
      pillar: "SPEECH",
      modernExample: "Check on family, orphans, or quiet neighbors who may feel stretched during Ramadan and offer practical help with dignity.",
      verseRef: "Surah 2:215 • 4:36",
      resetTip: "",
      done: false
    }
  ];
}

export function ensureChecklist(plan) {
  const safePlan = plan || {};
  return {
    ...safePlan,
    prayers: Array.isArray(safePlan.prayers) && safePlan.prayers.length ? safePlan.prayers : defaultPrayers(),
    mustDos: Array.isArray(safePlan.mustDos) && safePlan.mustDos.length ? safePlan.mustDos : defaultMustDos(),
    mustAvoids: Array.isArray(safePlan.mustAvoids) && safePlan.mustAvoids.length ? safePlan.mustAvoids : defaultMustAvoids(),
    ramadanItems: Array.isArray(safePlan.ramadanItems) && safePlan.ramadanItems.length ? safePlan.ramadanItems : defaultRamadanItems(),
    tasks: Array.isArray(safePlan.tasks) && safePlan.tasks.length ? safePlan.tasks : defaultFocusTasks(),
    resetFocusItems: Array.isArray(safePlan.resetFocusItems) ? safePlan.resetFocusItems : [],
    resetPlanSummary: typeof safePlan.resetPlanSummary === "string" ? safePlan.resetPlanSummary : ""
  };
}

export function calculateScore(prayers, mustDos, mustAvoids) {
  const pTotal = prayers.length;
  const pDone = prayers.filter((p) => Boolean(p.done)).length;
  const mTotal = mustDos.length;
  const mDone = mustDos.filter((m) => Boolean(m.done)).length;
  const aTotal = mustAvoids.length;
  const aBroken = mustAvoids.filter((a) => Boolean(a.done)).length;
  const needsReset = aBroken >= MUST_AVOID_RESET_THRESHOLD;

  const baseTotal = Math.max(1, pTotal + mTotal);
  const basePct = Math.floor(((pDone + mDone) * 100) / baseTotal);
  const penaltyPoints =
    aBroken * AVOID_SLIP_PENALTY_PCT + (needsReset ? RESET_TRIGGER_EXTRA_PENALTY_PCT : 0);
  const completionPercent = Math.max(
    0,
    Math.min(100, basePct - aBroken * 8 - (needsReset ? 15 : 0))
  );

  return {
    prayersDone: pDone,
    prayersTotal: pTotal,
    mustDosDone: mDone,
    mustDosTotal: mTotal,
    avoidBrokenCount: aBroken,
    avoidTotal: aTotal,
    penaltyPoints,
    completionPercent,
    needsReset
  };
}
