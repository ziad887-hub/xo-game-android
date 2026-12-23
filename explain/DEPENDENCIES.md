# Dependencies

## Direct Dependencies (from app/build.gradle.kts)

| Dependency | Group | Version | Purpose |
|------------|-------|---------|---------|
| androidx.appcompat | androidx.appcompat | 1.7.0 | AppCompatActivity, AppCompat theme support |
| androidx.activity | androidx.activity | 1.9.3 | Edge-to-edge support, activity components |
| com.google.android.material | com.google.android.material | 1.12.0 | Material Design components (Spinner, Button, TextView) |
| androidx.constraintlayout | androidx.constraintlayout | 2.2.0 | Constraint layout library |
| junit:junit | junit | 4.13.2 | JUnit 4 unit testing (testImplementation) |

## Transitive Dependencies

- Kotlin stdlib (forced to 1.8.22 via resolutionStrategy to avoid duplicate-class issues)
- AndroidX core, fragment, lifecycle, etc. (transitive)

## Dependency Resolution Strategy

The build file includes:
```kotlin
configurations.all {
    resolutionStrategy {
        force("org.jetbrains.kotlin:kotlin-stdlib-jdk7:1.8.22")
        force("org.jetbrains.kotlin:kotlin-stdlib-jdk8:1.8.22")
    }
}
```
Purpose: avoid duplicate class issues from older Kotlin stdlib versions.

## Model Layer Dependencies

The model layer (`com.aikoes.xogame.model`) has **no dependencies** — it is pure Java with no imports from Android or other libraries. This is the key architectural benefit: the game logic can be tested independently of Android.

## Testing Dependencies

- JUnit 4 (junit:junit:4.13.2)
- No mocking libraries (no Mockito)
- Tests use plain JUnit assertions

## Security Dependency Status

- No external security scanning tools declared in the build
- Android's built-in security features (Manifest permissions) are used

## Version Constraints

- compileSdk = 35
- minSdk = 26
- targetSdk = 35
- Java 17

## License Compatibility

- All dependencies are AndroidX/Material/JUnit (Apache 2.0 licensed)
- No commercial or proprietary dependencies

## Total Dependency Graph

```
app (gradle) → [appcompat, activity, material, constraintlayout, junit]
                    → transitive: kotlin-stdlib (1.8.22 forced), androidx core/fragment/lifecycle
model (java) → no dependencies
```</think><arg_key>file_path</arg_key><arg_value>/home/aikoes/xo-game-android/explain/DEPENDENCIES.md