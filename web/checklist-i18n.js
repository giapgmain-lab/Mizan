import { CHECKLIST_I18N_A } from "./checklist-i18n-a.js";
import { CHECKLIST_I18N_B } from "./checklist-i18n-b.js";

const CHECKLIST_I18N = { ...CHECKLIST_I18N_A, ...CHECKLIST_I18N_B };

export function localizePillarLabel(pillarId, fallback, lang) {
  const key = String(pillarId || "MIND").toUpperCase();
  return CHECKLIST_I18N[lang]?.pillars?.[key] || fallback;
}

export function localizeEnergyLabel(energyCode, fallback, lang) {
  const key = String(energyCode || "STEADY").toUpperCase();
  return CHECKLIST_I18N[lang]?.energy?.[key] || fallback;
}

export function localizePrayerItem(item, lang) {
  const entry = CHECKLIST_I18N[lang]?.prayers?.[item?.id];
  if (!entry) return item;
  return {
    ...item,
    name: entry[0] || item.name,
    windowLabel: entry[1] || item.windowLabel,
    modernTip: entry[2] || item.modernTip
  };
}

export function localizeTaskItem(item, lang) {
  const key = item?.id?.includes("_") ? `t${(Number(String(item.id).split("_").pop()) || 0) + 1}` : item?.id;
  const entry = CHECKLIST_I18N[lang]?.tasks?.[item?.id] || CHECKLIST_I18N[lang]?.tasks?.[key];
  if (!entry) return item;
  return {
    ...item,
    title: entry[0] || item.title,
    takeaway: entry[1] || item.takeaway
  };
}

export function localizeMustDoItem(item, lang) {
  const entry = CHECKLIST_I18N[lang]?.mustDos?.[item?.id];
  if (!entry) return item;
  return {
    ...item,
    title: entry[0] || item.title,
    modernExample: entry[1] || item.modernExample
  };
}

export function localizeMustAvoidItem(item, lang) {
  const entry = CHECKLIST_I18N[lang]?.mustAvoids?.[item?.id];
  if (!entry) return item;
  return {
    ...item,
    title: entry[0] || item.title,
    modernExample: entry[1] || item.modernExample,
    resetTip: entry[2] || item.resetTip
  };
}

export function localizeChecklistUi(key, fallback, lang) {
  return CHECKLIST_I18N[lang]?.ui?.[key] || fallback;
}
