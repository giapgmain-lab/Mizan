# Elwazn Web Companion

A responsive web app that syncs in real time with the **Elwazn Android app** using the same Firebase project (`gen-lang-client-0559334770`), Google Sign-In account, and named Cloud Firestore database (`ai-studio-android-mizan-a7717c6d-68e7-4011-956e-a1dc79b2954f`).

## Quick Setup

1. Open **Firebase Console** → project `gen-lang-client-0559334770` → **Project Settings** → **Your apps** → click **Add app (`</>`)** to register a Web app.
2. Copy the Web app's `apiKey` and `appId` into `web/firebase-config.js` (replacing `YOUR_FIREBASE_WEB_API_KEY` and `YOUR_FIREBASE_WEB_APP_ID`).
3. *(Optional for live Advisor AI replies on Web)* Register a reCAPTCHA Enterprise web site key and set `RECAPTCHA_SITE_KEY` in `web/firebase-config.js`.
4. Add your hosting domain (or `localhost`) under **Firebase Auth → Settings → Authorized domains**.

## Run Locally

```bash
npx serve web
```

## Deploy to Firebase Hosting

```bash
firebase deploy --only hosting
```

All changes (task check-offs, energy levels, EOD audits, accent themes, streaks, and Advisor messages) stay synchronized live with Elwazn on Android.
