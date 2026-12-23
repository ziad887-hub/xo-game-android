# Google Play Readiness

## Current status (verified)
- Platform: **Android app (correct for Google Play)**.
- Build system: Gradle Android project (`com.aikoes.xogame`, minSdk 26, targetSdk 35).
- Verified locally:
  - `JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64 ./gradlew :app:testDebugUnitTest` -> BUILD SUCCESSFUL
  - `JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64 ./gradlew :app:assembleDebug` -> BUILD SUCCESSFUL
  - Debug APK produced: `app/build/outputs/apk/debug/app-debug.apk` (5.6M)

## What is still required before actual Play Store upload
1. **Signing for release**
   - Create an upload keystore (keep private; never commit).
   - Configure `signingConfigs` for release (prefer env/keystore.properties not committed).
2. **Build release AAB (required by Play)**
   - `./gradlew :app:bundleRelease` (after signing config) -> `.aab`.
3. **Versioning policy**
   - Increment `versionCode` for every upload; update `versionName` for users.
4. **Play Console setup**
   - App listing, icon/feature graphic, screenshots, contact details.
   - Content rating questionnaire, target audience, data safety form.
   - Privacy policy URL if required by app/features/category.
5. **Quality checks**
   - Test on real Android devices/emulators (small/large screens, rotation, dark mode).
   - Verify no crashes, accessibility basics, and policy compliance.
6. **Optional hardening before production**
   - Enable `minifyEnabled`/R8 for release and test.
   - Add instrumentation/UI tests if needed.

## Notes
- No secrets are stored in source. `local.properties` contains only local SDK path and is gitignored.
- Build uses local installed Android SDK and Gradle wrapper; no paid services.
