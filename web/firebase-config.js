// Public Firebase client configuration for project "gen-lang-client-0559334770".
// Auth (Google Sign-In) and Cloud Firestore sync work immediately with apiKey, authDomain, and projectId.
export const firebaseConfig = {
  apiKey: "AIzaSyDCQa4AJfxTxdkoCbvt6CMF2Rz7nGnkEIs",
  authDomain: "gen-lang-client-0559334770.firebaseapp.com",
  projectId: "gen-lang-client-0559334770",
  storageBucket: "gen-lang-client-0559334770.firebasestorage.app",
  messagingSenderId: "256880387806",
  appId: "1:256880387806:web:8c7ffa6583f39a8868c44f"
};

// Matches the Android app's Firestore database ID exactly for instant two-way sync.
export const FIRESTORE_DATABASE_ID =
  "ai-studio-android-mizan-a7717c6d-68e7-4011-956e-a1dc79b2954f";

// Required for Web Ask Elwazn / AI Reset Plans (free-tier Gemini via Firebase AI Logic):
// In Firebase Console -> Project "gen-lang-client-0559334770" -> Project settings -> Your apps
// -> click "Add app (</>)" -> copy the Web appId (format: "1:256880387806:web:...").
// Only set RECAPTCHA_SITE_KEY if App Check is enforced for Web.
export const RECAPTCHA_SITE_KEY = "";
