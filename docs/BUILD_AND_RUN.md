# Build and Run (Android)

## Prerequisites (available on this machine)
- Android SDK: `/home/aikoes/Android/Sdk`
- JDK 21: `/usr/lib/jvm/java-21-openjdk-amd64` (Gradle/AGP 8.7.3 build verified with JDK 21)

## Build debug APK
```bash
cd /home/aikoes/xo-game-android
JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64 ./gradlew :app:assembleDebug
```
Output: `app/build/outputs/apk/debug/app-debug.apk`

## Run unit tests
```bash
cd /home/aikoes/xo-game-android
JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64 ./gradlew :app:testDebugUnitTest
```

## Install on a connected device/emulator (when available)
```bash
cd /home/aikoes/xo-game-android
JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64 ./gradlew :app:installDebug
```
(Requires `adb` device/emulator; not executed in this session.)
