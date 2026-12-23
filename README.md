# XO (Tic-Tac-Toe) - Android (Java) OOP Project

Android version of the XO (Tic-Tac-Toe) game, built in **Java only** for an Object-Oriented Programming course.

## What this is
- Android app (minSdk 26, targetSdk 35)
- GUI: Android XML layout + Material buttons
- Core game logic: reusable OOP model (`Board`, `Game`, `Player`, etc.)
- Modes: 2 Players, or Vs Computer (O)

## Project structure
- `app/src/main/java/com/aikoes/xogame/model/` - game logic (no Android/UI code)
- `app/src/main/java/com/aikoes/xogame/MainActivity.java` - Android UI/controller
- `app/src/main/res/layout/activity_main.xml` - UI layout
- `docs/` - workflow, data flow, architecture diagram
- `test-results/` - test evidence

## Build (verified)
This project was verified with the local Android SDK at `/home/aikoes/Android/Sdk` and JDK 21.

```bash
cd /home/aikoes/xo-game-android
JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64 ./gradlew :app:testDebugUnitTest
JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64 ./gradlew :app:assembleDebug
```

Debug APK output:
- `app/build/outputs/apk/debug/app-debug.apk`

## Google Play upload readiness
- This is now an **Android app project** (correct platform for Play).
- A **debug APK** builds successfully.
- For actual Google Play upload you still need a **signed release AAB** (`.aab`) and Play Console assets (listing, screenshots, content rating, signing setup). See `docs/GOOGLE_PLAY_READINESS.md`.
