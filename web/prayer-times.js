// Pure offline astronomical prayer-time calculator + daily summary email builder for Elwazn Web.

export const CALC_METHODS = {
  MWL: { id: "MWL", label: "Muslim World League", fajrAngle: 18.0, ishaAngle: 17.0, ishaMinutes: null },
  ISNA: { id: "ISNA", label: "ISNA (North America)", fajrAngle: 15.0, ishaAngle: 15.0, ishaMinutes: null },
  KARACHI: { id: "KARACHI", label: "Karachi (South Asia)", fajrAngle: 18.0, ishaAngle: 18.0, ishaMinutes: null },
  EGYPT: { id: "EGYPT", label: "Egyptian General Authority", fajrAngle: 19.5, ishaAngle: 17.5, ishaMinutes: null },
  UMM_AL_QURA: { id: "UMM_AL_QURA", label: "Umm al-Qura (Makkah)", fajrAngle: 18.5, ishaAngle: null, ishaMinutes: 90 }
};

export const CITY_PRESETS = [
  { name: "Mecca, SA", lat: 21.4225, lng: 39.8262 },
  { name: "Dhaka, BD", lat: 23.8103, lng: 90.4125 },
  { name: "London, UK", lat: 51.5074, lng: -0.1278 },
  { name: "New York, US", lat: 40.7128, lng: -74.0060 },
  { name: "Toronto, CA", lat: 43.6532, lng: -79.3832 },
  { name: "Karachi, PK", lat: 24.8607, lng: 67.0011 },
  { name: "Jakarta, ID", lat: -6.2088, lng: 106.8456 },
  { name: "Istanbul, TR", lat: 41.0082, lng: 28.9784 },
  { name: "Cairo, EG", lat: 30.0444, lng: 31.2357 },
  { name: "Dubai, AE", lat: 25.2048, lng: 55.2708 },
  { name: "Kuala Lumpur, MY", lat: 3.1390, lng: 101.6869 },
  { name: "Tehran, IR", lat: 35.6892, lng: 51.3890 }
];

const PRAYER_META = [
  { id: "fajr", name: "Fajr" },
  { id: "dhuhr", name: "Dhuhr" },
  { id: "asr", name: "Asr" },
  { id: "maghrib", name: "Maghrib" },
  { id: "isha", name: "Isha" }
];

const d2r = (d) => (d * Math.PI) / 180;
const r2d = (r) => (r * 180) / Math.PI;
const dsin = (d) => Math.sin(d2r(d));
const dcos = (d) => Math.cos(d2r(d));
const dtan = (d) => Math.tan(d2r(d));
const dasin = (x) => r2d(Math.asin(Math.max(-1, Math.min(1, x))));
const dacos = (x) => r2d(Math.acos(Math.max(-1, Math.min(1, x))));
const datan2 = (y, x) => r2d(Math.atan2(y, x));
const darccot = (x) => r2d(Math.atan(1 / x));

function fixAngle(a) {
  const r = a - 360 * Math.floor(a / 360);
  return r < 0 ? r + 360 : r;
}

function fixHour(a) {
  const r = a - 24 * Math.floor(a / 24);
  return r < 0 ? r + 24 : r;
}

function julianDate(year, month, day) {
  let y = year;
  let m = month;
  if (m <= 2) {
    y -= 1;
    m += 12;
  }
  const a = Math.floor(y / 100);
  const b = 2 - a + Math.floor(a / 4);
  return Math.floor(365.25 * (y + 4716)) + Math.floor(30.6001 * (m + 1)) + day + b - 1524.5;
}

function sunPosition(jd) {
  const d = jd - 2451545.0;
  const g = fixAngle(357.529 + 0.98560028 * d);
  const q = fixAngle(280.459 + 0.98564736 * d);
  const l = fixAngle(q + 1.915 * dsin(g) + 0.020 * dsin(2 * g));
  const e = 23.439 - 0.00000036 * d;
  const ra = datan2(dcos(e) * dsin(l), dcos(l)) / 15.0;
  const eqt = q / 15.0 - fixHour(ra);
  const decl = dasin(dsin(e) * dsin(l));
  return { decl, eqt };
}

function computeMidDay(jd, timeFraction) {
  return fixHour(12.0 - sunPosition(jd + timeFraction).eqt);
}

function computeSunAngleTime(jd, latitude, angleDeg, timeFraction, directionCcw) {
  const { decl } = sunPosition(jd + timeFraction);
  const noon = computeMidDay(jd, timeFraction);
  const cosH = (-dsin(angleDeg) - dsin(decl) * dsin(latitude)) / (dcos(decl) * dcos(latitude));
  if (cosH < -1 || cosH > 1) return Number.NaN;
  const t = dacos(cosH) / 15.0;
  return noon + (directionCcw ? -t : t);
}

function computeAsr(jd, latitude, factor, timeFraction) {
  const { decl } = sunPosition(jd + timeFraction);
  const angle = -darccot(factor + dtan(Math.abs(latitude - decl)));
  return computeSunAngleTime(jd, latitude, angle, timeFraction, false);
}

function formatHourMinute(date) {
  const h = date.getHours();
  const m = String(date.getMinutes()).padStart(2, "0");
  const period = h >= 12 ? "PM" : "AM";
  const h12 = h % 12 === 0 ? 12 : h % 12;
  return `${h12}:${m} ${period}`;
}

export function calculatePrayerTimes(dateObj, latitude, longitude, methodId = "MWL") {
  const method = CALC_METHODS[methodId] || CALC_METHODS.MWL;
  const year = dateObj.getFullYear();
  const month = dateObj.getMonth() + 1;
  const day = dateObj.getDate();

  const jd = julianDate(year, month, day) - longitude / (15.0 * 24.0);
  const dhuhrBase = computeMidDay(jd, 0.5);
  const sunset = computeSunAngleTime(jd, latitude, 0.833, 0.75, false);
  const fajr = computeSunAngleTime(jd, latitude, method.fajrAngle, 0.208, true);
  const asr = computeAsr(jd, latitude, 1.0, 0.625);
  const isha = method.ishaMinutes != null
    ? sunset + method.ishaMinutes / 60.0
    : computeSunAngleTime(jd, latitude, method.ishaAngle ?? 17.0, 0.75, false);

  const noonLocal = new Date(year, dateObj.getMonth(), day, 12, 0, 0, 0);
  const tzOffsetHours = -noonLocal.getTimezoneOffset() / 60.0;
  const shift = tzOffsetHours - longitude / 15.0;

  const rawHours = [
    fixHour(fajr + shift),
    fixHour(dhuhrBase + shift + 2.0 / 60.0),
    fixHour(asr + shift),
    fixHour(sunset + shift + 1.0 / 60.0),
    fixHour(isha + shift)
  ];
  const fallbackHours = [5.0, 12.5, 16.0, 18.5, 20.0];

  return PRAYER_META.map((meta, idx) => {
    const raw = rawHours[idx];
    const safeHour = Number.isFinite(raw) ? raw : fallbackHours[idx];
    const hourInt = Math.max(0, Math.min(23, Math.floor(safeHour)));
    const minuteInt = Math.min(59, Math.max(0, Math.floor((safeHour - hourInt) * 60 + 0.5)));
    const dt = new Date(year, dateObj.getMonth(), day, hourInt, minuteInt, 0, 0);
    return {
      id: meta.id,
      name: meta.name,
      timestamp: dt.getTime(),
      formatted: formatHourMinute(dt)
    };
  });
}

export function localizedPrayerName(lang, prayerId) {
  const dict = {
    en: { fajr: "Fajr", dhuhr: "Dhuhr", asr: "Asr", maghrib: "Maghrib", isha: "Isha" },
    bn: { fajr: "ফজর", dhuhr: "যোহর", asr: "আসর", maghrib: "মাগরিব", isha: "ইশা" },
    ar: { fajr: "الفجر", dhuhr: "الظهر", asr: "العصر", maghrib: "المغرب", isha: "العشاء" },
    ur: { fajr: "فجر", dhuhr: "ظہر", asr: "عصر", maghrib: "مغرب", isha: "عشاء" },
    id: { fajr: "Subuh", dhuhr: "Dzuhur", asr: "Ashar", maghrib: "Maghrib", isha: "Isya" },
    ms: { fajr: "Subuh", dhuhr: "Zohor", asr: "Asar", maghrib: "Maghrib", isha: "Isyak" },
    fa: { fajr: "صبح", dhuhr: "ظهر", asr: "عصر", maghrib: "مغرب", isha: "عشا" }
  };
  const key = String(prayerId || "").toLowerCase();
  return (dict[lang] && dict[lang][key]) || dict.en[key] || prayerId;
}

export function buildDailySummaryReport(profile, plan, audit, dateKey, locationLabel = "") {
  const prayers = Array.isArray(plan?.prayers) ? plan.prayers : [];
  const mustDos = Array.isArray(plan?.mustDos) ? plan.mustDos : [];
  const mustAvoids = Array.isArray(plan?.mustAvoids) ? plan.mustAvoids : [];

  const prayersDone = prayers.filter((p) => p.done).length;
  const mustDosDone = mustDos.filter((m) => m.done).length;
  const avoidSlips = mustAvoids.filter((a) => a.done);
  const completionPct = Number(plan?.completionPercent || 0);
  const journeyPct = Number(profile?.journeyPercent || 0);
  const streak = Number(profile?.currentStreak || 0);

  const subject = `Elwazn Daily Progress Report — ${dateKey} (${completionPct}%)`;
  const lines = [
    "Elwazn — Daily Progress Summary",
    `Date: ${dateKey}`,
    locationLabel ? `Location: ${locationLabel}` : null,
    profile?.displayName ? `Name: ${profile.displayName}` : null,
    "",
    "OVERVIEW",
    `• Daily Completion: ${completionPct}%`,
    `• Journey Progress: ${journeyPct}%`,
    `• Current Streak: ${streak} day(s)`,
    `• Prayers Completed: ${prayersDone} / ${prayers.length || 5}`,
    `• Daily Must-Dos: ${mustDosDone} / ${mustDos.length || 10}`,
    `• Must-Avoid Slips: ${avoidSlips.length} / ${mustAvoids.length || 12}`,
    "",
    "PRAYERS",
    ...(prayers.length
      ? prayers.map((p) => `${p.done ? "[x]" : "[ ]"} ${p.name}${p.windowLabel ? ` (${p.windowLabel})` : ""}`)
      : ["No prayer items loaded yet."]),
    "",
    "DAILY OBLIGATIONS",
    ...(mustDos.length
      ? mustDos.map((m) => `${m.done ? "[x]" : "[ ]"} ${m.title}`)
      : ["No obligation items loaded yet."]),
    "",
    "BOUNDARIES TO PROTECT",
    ...(avoidSlips.length === 0
      ? ["✓ Zero slips logged today."]
      : avoidSlips.map((s) => `! Slipped: ${s.title}`))
  ];

  if (audit) {
    lines.push("", "END-OF-DAY REFLECTION");
    if (audit.mood) lines.push(`Energy: ${audit.mood}`);
    if (audit.whatNailed) lines.push(`What went well: ${audit.whatNailed}`);
    if (audit.whatSlipped) lines.push(`What slipped: ${audit.whatSlipped}`);
    if (audit.tomorrowTweak) lines.push(`Tomorrow's focus: ${audit.tomorrowTweak}`);
    if (audit.reflection) lines.push(`Note: ${audit.reflection}`);
  }

  lines.push("", "— Sent from Elwazn (Quran-grounded daily balance)");
  return {
    subject,
    body: lines.filter((l) => l !== null).join("\n"),
    shortPreview: `Prayers: ${prayersDone}/${prayers.length || 5} • Must-Do: ${mustDosDone}/${mustDos.length || 10} • Slips: ${avoidSlips.length} • Journey: ${journeyPct}%`
  };
}

export function buildMailtoUrl(email, subject, body) {
  const cleanEmail = String(email || "").trim();
  const params = new URLSearchParams({ subject, body });
  return `mailto:${encodeURIComponent(cleanEmail)}?${params.toString().replace(/\+/g, "%20")}`;
}
