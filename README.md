# Covid Care

A simple Android app for basic COVID-19 support flows (statistics, self-assessment, suspected case support, red-zone info, general guidance). 

## 📌 Project Overview

- Application ID: `com.example.om`
- Language: Java
- Minimum SDK: 16
- Target SDK: 30
- Firebase backend for persistence (`firebase-database` + `firebase-auth` exists in Gradle)
- Material navigation drawer UI with feature entries

## 🚀 Core Flow

1. `MainActivity` shows a drawer menu with sections:
   - Statistics (`statstics` activity)
   - Self Test (`test` activity)
   - Help / Suspected case submission (`Help` activity)
   - Information (`information` activity)
   - Red-zone Info (`red_zone` activity)

2. `test` activity collects user details, symptoms and risk data, validates phone, writes to Firebase under `user/{contact}`.
3. `Help` activity collects suspected person details + contact and writes to Firebase under `user/{suspectedName}`.
4. Data model classes:
   - `UserHelperClass`
   - `SuspectHelp`

## 🧩 Dependencies (in `app/build.gradle`)

- `androidx.appcompat:appcompat` 1.2.0
- `androidx.constraintlayout:constraintlayout` 2.0.4
- `androidx.drawerlayout:drawerlayout` 1.1.1
- `com.google.firebase:firebase-auth` 20.0.0
- `com.google.firebase:firebase-database` 19.5.1
- `com.google.android.material:material` alpha 1.3.0
- `androidx.navigation:navigation-fragment-ktx` 2.3.1
- `androidx.navigation:navigation-ui-ktx` 2.3.1
- old support: `com.android.support:design:28.0.0` (mixed AndroidX + support)

## 🛠️ Setup

1. Clone:
   ```bash
   git clone <repo-url>
   cd om
   ```

2. Ensure `google-services.json` is in `app/` (already present here but check Firebase project config).
3. Open in Android Studio.
4. Sync Gradle.
5. Run on emulator or physical device.

## ⚙️ Firebase Configuration

- Add an Android app in Firebase with package `com.example.om`
- Download and place `google-services.json` in `app/`
- Enable Realtime Database rules for dev (at minimum `read` and `write` as true), then harden for production.

## 📱 Screens by Activity

- `MainActivity` - Navigation drawer (slow and simple menu).
- `statstics` - stubbed screen (likely intended to show live data counts).
- `test` - symptom survey and user info form.
- `Help` - suspected COVID case support info submission.
- `information` - static COVID guidance page.
- `red_zone` - static red zone map or guidelines page.

## ✅ What Works

- Firebase data persistence for user cases.
- Form validation for required fields and phone number format.
- State-separated screens via explicit activity intents.
- Drawer navigation with back button handling.

## ⚠️ Known Issues (from code review)

- `test` activity sets the same `yes/no` radio variables repeatedly; logic currently overwrites each question and does not preserve state per symptom.
- No user-friendly success/failure handling for network errors during Firebase write.
- Using `startActivity(new Intent(getApplicationContext(), test.class));` after submit reopens same screen; should clear fields or navigate.
- `Help` uses child key by suspected name (non-unique) and not sanitized.
- Mixed AndroidX + old support design dependencies can cause build warnings.

## 🧪 Build & Run

- Android Studio: Run app directly.
- CLI:
  ```bash
  ./gradlew clean assembleDebug
  ```

## 🛡️ Improvement Ideas

- Fix symptom boolean mapping in `test`.
- Add a `ViewModel + LiveData` layer and `RecyclerView` for listing submitted records.
- Add proper user authentication (phone or email sign-in) with `FirebaseAuth`.
- Add network check and offline DB queue support.
- Improve UI in `statstics`, `information`, and `red_zone`.

## 📝 Notes

- This is a small-scale COVID utility app; revise all health claims before production deployment.
- Keep all personal data handling in line with local privacy regulations when adding real patient data.
