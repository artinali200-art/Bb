const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_sorani_123";
const BOB_UID = "bob_learner_456";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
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

test("Unauthenticated user cannot read or write any user data", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const now = new Date(Date.now() - 1000);

  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alice",
      totalXp: 0,
      streakDays: 1,
      preferredAccent: "US",
      speechRate: 1.0,
      createdAt: now,
      updatedAt: now,
    })
  );
  await assertFails(
    unauthDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("lessonProgress")
      .get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("savedCards").get()
  );
});

test("Owner can create and partially update UserProfile matching Kotlin payload", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 5000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Kurdish Learner",
      totalXp: 0,
      streakDays: 1,
      preferredAccent: "US",
      speechRate: 1.0,
      createdAt: created,
      updatedAt: created,
    })
  );

  // Update audio preferences (matches LearningProgressRepository.updateAudioPreferences)
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      preferredAccent: "UK",
      speechRate: 0.85,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject ghost/shadow field
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject immutable createdAt modification
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject invalid accent enum
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      preferredAccent: "FR",
      updatedAt: new Date(Date.now() - 500),
    })
  );
});

test("Owner can create, list, and update LessonProgress matching Kotlin repository", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 5000);

  // Empty collection list succeeds without undefined existing() property errors
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("lessonProgress")
      .get()
  );

  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("lessonProgress")
      .doc("a1_greetings")
      .set({
        userId: ALICE_UID,
        lessonId: "a1_greetings",
        levelId: "A1",
        bestScore: 85,
        attempts: 1,
        mastered: true,
        completedAt: created,
        updatedAt: created,
      })
  );

  // Partial update on retry
  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("lessonProgress")
      .doc("a1_greetings")
      .update({
        bestScore: 100,
        attempts: 2,
        mastered: true,
        updatedAt: new Date(Date.now() - 1000),
      })
  );

  // Reject tampered future timestamp
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("lessonProgress")
      .doc("a1_numbers_time")
      .set({
        userId: ALICE_UID,
        lessonId: "a1_numbers_time",
        levelId: "A1",
        bestScore: 90,
        attempts: 1,
        mastered: true,
        completedAt: new Date(Date.now() + 60000),
        updatedAt: new Date(Date.now() + 60000),
      })
  );
});

test("Owner can create, list, update, and delete SavedCard; @DocumentId id key rejected", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 5000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("savedCards").get()
  );

  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("savedCards")
      .doc("card_1")
      .set({
        userId: ALICE_UID,
        english: "Good morning",
        sorani: "بەیانیت باش",
        ipa: "/ɡʊd ˈmɔːrnɪŋ/",
        soraniPhonetic: "گود مۆرنینگ",
        levelId: "A1",
        notes: "Good morning! How are you?",
        reviewCount: 0,
        mastered: false,
        createdAt: created,
        updatedAt: created,
      })
  );

  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("savedCards")
      .doc("card_1")
      .update({
        mastered: true,
        reviewCount: 1,
        updatedAt: new Date(Date.now() - 1000),
      })
  );

  // Reject including @DocumentId `id` field
  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("savedCards")
      .doc("card_2")
      .set({
        id: "card_2",
        userId: ALICE_UID,
        english: "Hello",
        sorani: "سڵاو",
        ipa: "/həˈloʊ/",
        soraniPhonetic: "هەلۆ",
        levelId: "A1",
        notes: "",
        reviewCount: 0,
        mastered: false,
        createdAt: created,
        updatedAt: created,
      })
  );

  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("savedCards")
      .doc("card_1")
      .delete()
  );
});

test("Cross-user access is strictly denied across all collections", async () => {
  const created = new Date(Date.now() - 5000);
  await testEnv.withSecurityRulesDisabled(async (context) => {
    const db = context.firestore();
    await db.collection("users").doc(BOB_UID).set({
      userId: BOB_UID,
      displayName: "Bob",
      totalXp: 50,
      streakDays: 2,
      preferredAccent: "UK",
      speechRate: 1.0,
      createdAt: created,
      updatedAt: created,
    });
    await db
      .collection("users")
      .doc(BOB_UID)
      .collection("lessonProgress")
      .doc("a1_greetings")
      .set({
        userId: BOB_UID,
        lessonId: "a1_greetings",
        levelId: "A1",
        bestScore: 80,
        attempts: 1,
        mastered: true,
        completedAt: created,
        updatedAt: created,
      });
    await db
      .collection("users")
      .doc(BOB_UID)
      .collection("savedCards")
      .doc("bob_card")
      .set({
        userId: BOB_UID,
        english: "Thank you",
        sorani: "سوپاس",
        ipa: "/θæŋk juː/",
        soraniPhonetic: "ثانک یوو",
        levelId: "A1",
        notes: "",
        reviewCount: 0,
        mastered: false,
        createdAt: created,
        updatedAt: created,
      });
  });

  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(aliceDb.collection("users").doc(BOB_UID).get());
  await assertFails(
    aliceDb.collection("users").doc(BOB_UID).update({
      totalXp: 9999,
      updatedAt: new Date(Date.now() - 1000),
    })
  );
  await assertFails(
    aliceDb.collection("users").doc(BOB_UID).collection("lessonProgress").get()
  );
  await assertFails(
    aliceDb.collection("users").doc(BOB_UID).collection("savedCards").get()
  );
  await assertFails(
    aliceDb
      .collection("users")
      .doc(BOB_UID)
      .collection("savedCards")
      .doc("bob_card")
      .delete()
  );
});
