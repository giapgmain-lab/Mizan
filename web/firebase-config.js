// Populate apiKey and appId from Firebase Console -> Project Settings -> Register a Web App
// in project "gen-lang-client-0559334770" before running or deploying the web companion.
export const firebaseConfig = {
  apiKey: "YOUR_FIREBASE_WEB_API_KEY",
  authDomain: "gen-lang-client-0559334770.firebaseapp.com",
  projectId: "gen-lang-client-0559334770",
  storageBucket: "gen-lang-client-0559334770.firebasestorage.app",
  messagingSenderId: "256880387806",
  appId: "YOUR_FIREBASE_WEB_APP_ID"
};

// Matches the Android app's Firestore database ID exactly for instant two-way sync.
export const FIRESTORE_DATABASE_ID =
  "ai-studio-android-mizan-a7717c6d-68e7-4011-956e-a1dc79b2954f";

// Optional: reCAPTCHA Enterprise site key for Firebase AI Logic App Check on Web.
export const RECAPTCHA_SITE_KEY = "";
