# HealthCare App

An offline Android healthcare service prototype built with Java and SQLite. This is a reconstructed portfolio version of an academic project, not the recovered original source code.

## Features
- Dashboard with doctor, medicine and laboratory services
- Appointment and lab test date selection
- Medicine requests with quantity validation
- Persistent local request history and cancellation
- Manually entered fictional lab report notes

## Technology
Java 17, Android SDK, native Android views, SQLiteOpenHelper, Gradle (Android Gradle Plugin 8.7.3).

## Run locally
1. Install Android Studio with Android SDK 35 and JDK 17.
2. Extract the project and open its root folder in Android Studio.
3. Use Gradle 8.9 (compatible with AGP 8.7.3). This archive does not bundle a Gradle wrapper; if needed, install Gradle 8.9 and run `gradle wrapper --gradle-version 8.9` in the root before syncing.
4. Sync Gradle, select an emulator or device running Android 6.0 or later, and click Run.

## Structure
- `MainActivity.java`: dashboard, forms, validation and history UI.
- `HealthDb.java`: SQLite schema, inserts, queries, cancellation and report notes.
- `AndroidManifest.xml`: app configuration.

## Database
`records`: id, type, item, person, detail, status, report, created. Data is stored in the app's private local database. No server or network permission is used.

## Manual test checklist
- Submit an appointment with a future date; verify history.
- Try a blank name and an invalid medicine quantity; verify rejection.
- Submit a medicine request and lab test request.
- Add a fictional lab report note and reopen the app to verify persistence.
- Cancel a request and verify its status persists.

## Limitations
Academic demonstration only. No actual healthcare provider, medicine delivery, payment, authentication, clinical report integration or medical advice. Use fictional names and data only. This reconstruction has not been compiled or device-tested in the generation environment.

## Portfolio
Hetvi Mistry — academic project reconstruction.
