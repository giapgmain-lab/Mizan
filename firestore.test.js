const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

function makeProfile(uid, ts) {
  return {
    userId: uid,
    displayName: "Amina",
    onboardingCompleted: true,
    pillars: { mind: 3, integrity: 4, finance: 3, speech: 4, balance: 2 },
    journeyPercent: 28,
    currentStreak: 5,
    graceTokens: 2,
    selectedThemeId: "sage",
    unlockedBadges: ["first_spark", "3_day_momentum"],
    demoDataLoaded: true,
    createdAt: ts,
    updatedAt: ts,
  };
}

test("Unauthenticated user cannot read or write any Mizan documents", async () => {
  const unauth = testEnv.unauthenticatedContext().firestore();
  const ts = new Date(Date.now() - 1000);
  await assertFails(unauth.collection("users").doc(ALICE_UID).get());
  await assertFails(unauth.collection("users").doc(ALICE_UID).set(makeProfile(ALICE_UID, ts)));
  await assertFails(unauth.collection("users").doc(ALICE_UID).collection("daily_plans").get());
  await assertFails(unauth.collection("users").doc(ALICE_UID).collection("advisor_messages").get());
});

test("Owner can create, update, and read UserProfile; invalid updates and cross-user fail", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const ts = new Date(Date.now() - 5000);

  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).set(makeProfile(ALICE_UID, ts)));
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).get());

  // Valid partial update preserving createdAt
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      journeyPercent: 35,
      selectedThemeId: "amber",
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject ghost field
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject invalid theme
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      selectedThemeId: "neon_purple",
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject future timestamp
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      journeyPercent: 40,
      updatedAt: new Date(Date.now() + 60000),
    })
  );

  // Reject immutable createdAt change
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: new Date(Date.now() - 1000),
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Cross-user read/write denied
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).update({ displayName: "Hijack", updatedAt: ts }));
});

test("DailyPlan CRUD, list empty subcollection, and EodAudit validation", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const ts = new Date(Date.now() - 5000);

  // Empty subcollection list must succeed for owner
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("daily_plans").get());

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("daily_plans").doc("2026-12-30").set({
      userId: ALICE_UID,
      dateKey: "2026-12-30",
      tasks: [
        {
          id: "t1",
          title: "Two quiet breaths before unlocking phone",
          pillar: "MIND",
          takeaway: "Presence resets dopamine loops.",
          verseRef: "13:28",
          done: false,
          points: 20,
        },
      ],
      completionPercent: 0,
      energyLevel: "STEADY",
      demoSeeded: false,
      createdAt: ts,
      updatedAt: ts,
    })
  );

  // Reject @DocumentId field inside payload
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("daily_plans").doc("2026-12-29").set({
      id: "2026-12-29",
      userId: ALICE_UID,
      dateKey: "2026-12-29",
      tasks: [],
      completionPercent: 0,
      energyLevel: "STEADY",
      demoSeeded: false,
      createdAt: ts,
      updatedAt: ts,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("daily_plans").doc("2026-12-30").update({
      completionPercent: 100,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("eod_audits").doc("2026-12-30").set({
      userId: ALICE_UID,
      dateKey: "2026-12-30",
      mood: "STEADY",
      reflection: "Kept mornings calmer today.",
      completedCount: 4,
      missedCount: 1,
      completionPercent: 80,
      whatNailed: "Protected your focus block.",
      whatSlipped: "Skipped evening wind-down.",
      tomorrowTweak: "Plug phone outside bedroom at 10:30pm.",
      demoSeeded: false,
      createdAt: ts,
      updatedAt: ts,
    })
  );
});

test("AdvisorMessage create-only & PatternInsight CRUD", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const ts = new Date(Date.now() - 5000);

  const msgRef = aliceDb.collection("users").doc(ALICE_UID).collection("advisor_messages").doc("msg_1");
  await assertSucceeds(
    msgRef.set({
      userId: ALICE_UID,
      role: "user",
      text: "How do I handle a toxic coworker?",
      verseRef: "",
      createdAt: ts,
      updatedAt: ts,
    })
  );
  // Advisor messages are immutable
  await assertFails(msgRef.update({ text: "Edited", updatedAt: new Date(Date.now() - 1000) }));
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("advisor_messages").get());

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("insights").doc("WEEKLY").set({
      userId: ALICE_UID,
      period: "WEEKLY",
      strengths: "Consistency in Mind & Reflection.",
      dropOffPattern: "Energy dips mid-week.",
      nextFocus: "Lighter evening routines on Thursdays.",
      summary: "Strong baseline momentum with gentle pacing.",
      createdAt: ts,
      updatedAt: ts,
    })
  );
});

test("Atomic onboarding upsert works and clobbering createdAt on existing daily_plan fails", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const ts = new Date(Date.now() - 5000);
  const laterTs = new Date(Date.now() - 1000);
  const profileRef = aliceDb.collection("users").doc(ALICE_UID);
  const planRef = profileRef.collection("daily_plans").doc("2026-12-30");

  // Initial profile creation
  await assertSucceeds(
    profileRef.set({
      ...makeProfile(ALICE_UID, ts),
      onboardingCompleted: false,
    })
  );

  // Simulate atomic onboarding write creating daily_plans/2026-12-30 and flipping onboardingCompleted
  const batch = aliceDb.batch();
  batch.update(profileRef, {
    onboardingCompleted: true,
    pillars: { mind: 4, integrity: 3, finance: 3, speech: 5, balance: 2 },
    updatedAt: laterTs,
  });
  batch.set(planRef, {
    userId: ALICE_UID,
    dateKey: "2026-12-30",
    tasks: [
      { id: "t1", title: "Take 3 quiet breaths", pillar: "MIND", takeaway: "Reset.", verseRef: "Surah 13:28", done: false, points: 20 },
    ],
    completionPercent: 0,
    energyLevel: "STEADY",
    demoSeeded: false,
    createdAt: laterTs,
    updatedAt: laterTs,
  });
  await assertSucceeds(batch.commit());

  // Re-running set() with a new createdAt on an existing plan reproduces the race bug and MUST be denied
  await assertFails(
    planRef.set({
      userId: ALICE_UID,
      dateKey: "2026-12-30",
      tasks: [],
      completionPercent: 0,
      energyLevel: "STEADY",
      demoSeeded: false,
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Proper update() preserving createdAt succeeds
  await assertSucceeds(
    planRef.update({
      tasks: [
        { id: "t1", title: "Take 3 quiet breaths", pillar: "MIND", takeaway: "Reset.", verseRef: "Surah 13:28", done: true, points: 20 },
      ],
      completionPercent: 100,
      energyLevel: "ENERGIZED",
      demoSeeded: false,
      updatedAt: new Date(Date.now() - 250),
    })
  );
});

test("Daily checklist, negative reward reset mode, and EOD checklist counts validate properly", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const ts = new Date(Date.now() - 5000);
  const laterTs = new Date(Date.now() - 1000);
  const profileRef = aliceDb.collection("users").doc(ALICE_UID);
  const planRef = profileRef.collection("daily_plans").doc("2026-12-30");
  const auditRef = profileRef.collection("eod_audits").doc("2026-12-30");

  await assertSucceeds(
    profileRef.set({
      ...makeProfile(ALICE_UID, ts),
      resetModeActive: false,
      totalPenalties: 0,
      lastPenaltyDate: "",
    })
  );

  // Valid daily checklist plan with prayers, mustDos, mustAvoids, and reset state
  await assertSucceeds(
    planRef.set({
      userId: ALICE_UID,
      dateKey: "2026-12-30",
      tasks: [],
      completionPercent: 25,
      energyLevel: "STEADY",
      demoSeeded: false,
      prayers: [{ id: "fajr", name: "Fajr", windowLabel: "Dawn", modernTip: "Start calm.", verseRef: "17:78", done: true }],
      mustDos: [{ id: "md_truth", title: "Honesty", pillar: "INTEGRITY", modernExample: "Accurate work.", verseRef: "9:119", resetTip: "", done: true }],
      mustAvoids: [{ id: "ma_backbiting", title: "Gossip", pillar: "SPEECH", modernExample: "Side DMs.", verseRef: "49:12", resetTip: "Mute thread.", done: true }],
      resetModeActive: true,
      resetPenaltyApplied: true,
      penaltyPoints: 11,
      resetPlanSummary: "Return to your prayer anchors and pause reactive messaging.",
      resetFocusItems: ["Mute gossip threads", "Set phone outside bedroom"],
      createdAt: ts,
      updatedAt: ts,
    })
  );

  // Valid profile reset update
  await assertSucceeds(
    profileRef.update({
      journeyPercent: 17,
      currentStreak: 0,
      resetModeActive: true,
      totalPenalties: 1,
      lastPenaltyDate: "2026-12-30",
      updatedAt: laterTs,
    })
  );

  // Reject out-of-bounds penaltyPoints
  await assertFails(
    planRef.update({
      penaltyPoints: 150,
      updatedAt: laterTs,
    })
  );

  // Reject negative totalPenalties
  await assertFails(
    profileRef.update({
      totalPenalties: -1,
      updatedAt: laterTs,
    })
  );

  // Valid EOD audit with checklist counts
  await assertSucceeds(
    auditRef.set({
      userId: ALICE_UID,
      dateKey: "2026-12-30",
      mood: "LOW",
      reflection: "Triggered reset mode; tightening speech boundaries tomorrow.",
      completedCount: 1,
      missedCount: 4,
      completionPercent: 25,
      whatNailed: "Honest self-audit and Fajr prayer.",
      whatSlipped: "Multiple Must-Avoid boundaries crossed.",
      tomorrowTweak: "Mute group chats after 9pm.",
      demoSeeded: false,
      prayersDoneCount: 4,
      prayersTotal: 5,
      mustDosDoneCount: 6,
      mustDosTotal: 10,
      mustAvoidBrokenCount: 3,
      penaltyApplied: true,
      createdAt: ts,
      updatedAt: ts,
    })
  );

  // Reject out-of-bounds prayersDoneCount
  await assertFails(
    auditRef.update({
      prayersDoneCount: 99,
      updatedAt: laterTs,
    })
  );
});


