// Safe-DOM Web prayer reminders, 30-min Yes/No check-in, and daily email report UI.
import {
  CALC_METHODS,
  CITY_PRESETS,
  buildDailySummaryReport,
  buildMailtoUrl,
  calculatePrayerTimes,
  localizedPrayerName
} from "./prayer-times.js";

const STORAGE_KEY = "elwazn_web_prayer_prefs_v1";
const FOLLOWUP_DELAY_MS = 30 * 60 * 1000;

let activeTimers = [];

function loadPrefs(defaultEmail = "") {
  try {
    const raw = localStorage.getItem(STORAGE_KEY);
    if (raw) {
      const parsed = JSON.parse(raw);
      return {
        enabled: Boolean(parsed.enabled),
        followUpEnabled: parsed.followUpEnabled !== false,
        eodEnabled: parsed.eodEnabled !== false,
        eodHour: Number.isFinite(parsed.eodHour) ? parsed.eodHour : 21,
        methodId: CALC_METHODS[parsed.methodId] ? parsed.methodId : "MWL",
        lat: Number.isFinite(parsed.lat) ? parsed.lat : 21.4225,
        lng: Number.isFinite(parsed.lng) ? parsed.lng : 39.8262,
        locationLabel: typeof parsed.locationLabel === "string" && parsed.locationLabel.trim() ? parsed.locationLabel : "Mecca, SA",
        email: typeof parsed.email === "string" && parsed.email.trim() ? parsed.email.trim() : defaultEmail
      };
    }
  } catch (_) {}
  return {
    enabled: false,
    followUpEnabled: true,
    eodEnabled: true,
    eodHour: 21,
    methodId: "MWL",
    lat: 21.4225,
    lng: 39.8262,
    locationLabel: "Mecca, SA",
    email: defaultEmail
  };
}

function savePrefs(prefs) {
  try {
    localStorage.setItem(STORAGE_KEY, JSON.stringify(prefs));
  } catch (_) {}
}

function clearTimers() {
  activeTimers.forEach((id) => clearTimeout(id));
  activeTimers = [];
}

function makeEl(tag, className, text) {
  const node = document.createElement(tag);
  if (className) node.className = className;
  if (text !== undefined && text !== null) node.textContent = text;
  return node;
}

function sendBrowserNotification(title, body) {
  if (typeof Notification !== "undefined" && Notification.permission === "granted") {
    try {
      new Notification(title, { body });
    } catch (_) {}
  }
}

function showFollowUpBanner(prayerId, lang, onMarkDone, showToast) {
  const existing = document.getElementById("pr-followup-banner");
  if (existing) existing.remove();

  const pName = localizedPrayerName(lang, prayerId);
  const banner = makeEl("div", "pr-followup-banner");
  banner.id = "pr-followup-banner";
  banner.setAttribute("role", "alertdialog");
  banner.setAttribute("aria-label", `Did you pray ${pName}?`);

  banner.appendChild(makeEl("strong", "", `Did you pray ${pName}?`));
  banner.appendChild(makeEl("p", "", `Tap Yes to mark ${pName} done in your synced Elwazn checklist.`));

  const actions = makeEl("div", "pr-btn-row");
  const yesBtn = makeEl("button", "btn-primary", "Yes");
  yesBtn.type = "button";
  yesBtn.addEventListener("click", async () => {
    banner.remove();
    if (typeof onMarkDone === "function") {
      await onMarkDone(prayerId);
    }
    showToast(`${pName} logged as prayed.`);
  });

  const noBtn = makeEl("button", "btn-outline", "No");
  noBtn.type = "button";
  noBtn.addEventListener("click", () => {
    banner.remove();
    showToast(`No shame — you can still return to ${pName} when ready.`);
  });

  actions.appendChild(yesBtn);
  actions.appendChild(noBtn);
  banner.appendChild(actions);
  document.body.appendChild(banner);
}

export function createPrayerRemindersController(deps) {
  // deps: { getLang, getUserEmail, getProfile, getTodayPlan, getTodayAudit, getTodayKey, onMarkPrayerDone, showToast }
  let prefs = loadPrefs(deps.getUserEmail() || "");

  function reschedule() {
    clearTimers();
    if (!prefs.enabled) return;
    const now = Date.now();
    const lang = deps.getLang();
    const times = calculatePrayerTimes(new Date(), prefs.lat, prefs.lng, prefs.methodId);

    times.forEach((entry) => {
      const pName = localizedPrayerName(lang, entry.id);
      const delay = entry.timestamp - now;
      if (delay > 1000 && delay < 24 * 3600 * 1000) {
        const tId = setTimeout(() => {
          sendBrowserNotification(
            `It's ${pName} time`,
            `Take a quiet pause for ${pName} (${prefs.locationLabel}).`
          );
          deps.showToast(`It's ${pName} time (${prefs.locationLabel}).`);
          if (prefs.followUpEnabled) {
            const fId = setTimeout(() => {
              const plan = deps.getTodayPlan();
              const alreadyDone = Boolean(plan?.prayers?.some((p) => p.id === entry.id && p.done));
              if (!alreadyDone) {
                sendBrowserNotification(`Did you pray ${pName}?`, `Open Elwazn to mark Yes or No.`);
                showFollowUpBanner(entry.id, deps.getLang(), deps.onMarkPrayerDone, deps.showToast);
              }
            }, FOLLOWUP_DELAY_MS);
            activeTimers.push(fId);
          }
        }, delay);
        activeTimers.push(tId);
      }
    });

    if (prefs.eodEnabled) {
      const target = new Date();
      target.setHours(prefs.eodHour, 0, 0, 0);
      if (target.getTime() <= now + 1000) {
        target.setDate(target.getDate() + 1);
      }
      const eodDelay = target.getTime() - now;
      if (eodDelay < 25 * 3600 * 1000) {
        const eId = setTimeout(() => {
          const report = buildReport();
          sendBrowserNotification("Daily Progress Summary", report.shortPreview);
          deps.showToast("Daily summary ready — click Email Today's Summary in Settings or Audit.");
        }, eodDelay);
        activeTimers.push(eId);
      }
    }
  }

  function buildReport() {
    return buildDailySummaryReport(
      deps.getProfile(),
      deps.getTodayPlan(),
      deps.getTodayAudit(),
      deps.getTodayKey(),
      prefs.locationLabel
    );
  }

  function openEmailSummary() {
    const email = prefs.email || deps.getUserEmail() || "";
    const report = buildReport();
    const url = buildMailtoUrl(email, report.subject, report.body);
    window.location.href = url;
  }

  async function copySummary() {
    const report = buildReport();
    const full = `${report.subject}\n\n${report.body}`;
    try {
      await navigator.clipboard.writeText(full);
      deps.showToast("Today's progress report copied to clipboard.");
    } catch (_) {
      deps.showToast("Could not copy automatically — please use Email Today's Summary.");
    }
  }

  function syncDefaultEmail() {
    const userEmail = deps.getUserEmail();
    if (!prefs.email && userEmail) {
      prefs.email = userEmail;
      savePrefs(prefs);
      render();
    }
  }

  function render() {
    const mount = document.getElementById("prayer-reminders-settings-mount");
    if (!mount) return;
    while (mount.firstChild) mount.removeChild(mount.firstChild);

    const lang = deps.getLang();
    mount.appendChild(makeEl("h4", "pr-head-title", "Prayer Reminders & Daily Email"));
    mount.appendChild(
      makeEl("p", "pr-head-sub", "Location-based prayer alerts, a 30-min Yes/No check-in, and your evening progress report.")
    );

    // Enable reminders row
    const enableRow = makeEl("div", "pr-row");
    const enableLabelWrap = makeEl("div", "");
    enableLabelWrap.appendChild(makeEl("strong", "", "Prayer time reminders"));
    enableLabelWrap.appendChild(makeEl("p", "pr-note", "Browser notifications while Elwazn is open in this tab."));
    const enableSwitchLabel = makeEl("label", "switch");
    const enableInput = document.createElement("input");
    enableInput.type = "checkbox";
    enableInput.checked = prefs.enabled;
    enableInput.addEventListener("change", async () => {
      if (enableInput.checked && typeof Notification !== "undefined" && Notification.permission === "default") {
        try {
          await Notification.requestPermission();
        } catch (_) {}
      }
      prefs.enabled = enableInput.checked;
      savePrefs(prefs);
      reschedule();
      deps.showToast(prefs.enabled ? "Prayer reminders active in this tab." : "Prayer reminders paused.");
    });
    enableSwitchLabel.appendChild(enableInput);
    enableSwitchLabel.appendChild(makeEl("span", "slider"));
    enableRow.appendChild(enableLabelWrap);
    enableRow.appendChild(enableSwitchLabel);
    mount.appendChild(enableRow);

    // Location & prayer times box
    const box = makeEl("div", "pr-box");
    const locRow = makeEl("div", "pr-row");
    locRow.appendChild(makeEl("strong", "", `Location: ${prefs.locationLabel}`));
    const locBtn = makeEl("button", "btn-outline", "Use my location");
    locBtn.type = "button";
    locBtn.addEventListener("click", () => {
      if (!navigator.geolocation) {
        deps.showToast("Location unavailable — choose a city below.");
        return;
      }
      locBtn.disabled = true;
      navigator.geolocation.getCurrentPosition(
        (pos) => {
          locBtn.disabled = false;
          prefs.lat = pos.coords.latitude;
          prefs.lng = pos.coords.longitude;
          prefs.locationLabel = `${prefs.lat.toFixed(2)}°, ${prefs.lng.toFixed(2)}°`;
          savePrefs(prefs);
          reschedule();
          render();
          deps.showToast("Prayer times updated for your location.");
        },
        () => {
          locBtn.disabled = false;
          deps.showToast("Location denied — pick a city from the menu.");
        },
        { enableHighAccuracy: false, timeout: 8000 }
      );
    });
    locRow.appendChild(locBtn);
    box.appendChild(locRow);

    // City dropdown
    const citySelect = makeEl("select", "pr-select");
    citySelect.setAttribute("aria-label", "Choose city for prayer times");
    CITY_PRESETS.forEach((c) => {
      const opt = document.createElement("option");
      opt.value = c.name;
      opt.textContent = c.name;
      if (c.name === prefs.locationLabel) opt.selected = true;
      citySelect.appendChild(opt);
    });
    citySelect.addEventListener("change", () => {
      const picked = CITY_PRESETS.find((c) => c.name === citySelect.value);
      if (picked) {
        prefs.lat = picked.lat;
        prefs.lng = picked.lng;
        prefs.locationLabel = picked.name;
        savePrefs(prefs);
        reschedule();
        render();
      }
    });
    box.appendChild(citySelect);

    // Calculation method dropdown
    const methodSelect = makeEl("select", "pr-select");
    methodSelect.setAttribute("aria-label", "Calculation method");
    Object.values(CALC_METHODS).forEach((m) => {
      const opt = document.createElement("option");
      opt.value = m.id;
      opt.textContent = m.label;
      if (m.id === prefs.methodId) opt.selected = true;
      methodSelect.appendChild(opt);
    });
    methodSelect.addEventListener("change", () => {
      prefs.methodId = methodSelect.value;
      savePrefs(prefs);
      reschedule();
      render();
    });
    box.appendChild(methodSelect);

    // Live 5 prayer times strip
    const strip = makeEl("div", "pr-times-strip");
    const todayTimes = calculatePrayerTimes(new Date(), prefs.lat, prefs.lng, prefs.methodId);
    todayTimes.forEach((entry) => {
      const pill = makeEl("div", "pr-time-pill");
      pill.appendChild(makeEl("span", "", localizedPrayerName(lang, entry.id)));
      pill.appendChild(makeEl("strong", "", entry.formatted));
      strip.appendChild(pill);
    });
    box.appendChild(strip);
    mount.appendChild(box);

    // 30-min follow-up row
    const fuRow = makeEl("div", "pr-row");
    const fuLabel = makeEl("div", "");
    fuLabel.appendChild(makeEl("strong", "", "30-minute check-in"));
    fuLabel.appendChild(makeEl("p", "pr-note", "Ask “Did you pray?” with Yes / No buttons 30 min later."));
    const fuSwitch = makeEl("label", "switch");
    const fuInput = document.createElement("input");
    fuInput.type = "checkbox";
    fuInput.checked = prefs.followUpEnabled;
    fuInput.addEventListener("change", () => {
      prefs.followUpEnabled = fuInput.checked;
      savePrefs(prefs);
      reschedule();
    });
    fuSwitch.appendChild(fuInput);
    fuSwitch.appendChild(makeEl("span", "slider"));
    fuRow.appendChild(fuLabel);
    fuRow.appendChild(fuSwitch);
    mount.appendChild(fuRow);

    // Email summary input
    const emailInput = makeEl("input", "pr-email-input");
    emailInput.type = "email";
    emailInput.placeholder = "you@example.com";
    emailInput.value = prefs.email || deps.getUserEmail() || "";
    emailInput.setAttribute("aria-label", "Summary email address");
    emailInput.addEventListener("input", () => {
      prefs.email = emailInput.value.trim();
      savePrefs(prefs);
    });
    mount.appendChild(emailInput);

    // Actions row
    const btnRow = makeEl("div", "pr-btn-row");
    const emailBtn = makeEl("button", "btn-primary", "Email Today's Summary");
    emailBtn.type = "button";
    emailBtn.addEventListener("click", openEmailSummary);

    const copyBtn = makeEl("button", "btn-outline", "Copy Report");
    copyBtn.type = "button";
    copyBtn.addEventListener("click", copySummary);

    const testBtn = makeEl("button", "btn-ghost", "Test Notification");
    testBtn.type = "button";
    testBtn.addEventListener("click", async () => {
      if (typeof Notification !== "undefined" && Notification.permission === "default") {
        try {
          await Notification.requestPermission();
        } catch (_) {}
      }
      sendBrowserNotification("It's Dhuhr time", `Take a quiet pause (${prefs.locationLabel}).`);
      showFollowUpBanner("dhuhr", deps.getLang(), deps.onMarkPrayerDone, deps.showToast);
    });

    btnRow.appendChild(emailBtn);
    btnRow.appendChild(copyBtn);
    btnRow.appendChild(testBtn);
    mount.appendChild(btnRow);

    mount.appendChild(
      makeEl(
        "p",
        "pr-note",
        "Opens your email app pre-filled with today's full progress (no background mail server is connected)."
      )
    );
  }

  render();
  reschedule();

  return { render, reschedule, syncDefaultEmail, openEmailSummary, copySummary };
}
