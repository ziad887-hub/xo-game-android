# Frameworks and Libraries

## Android Framework (Primary)

- **Package**: `androidx.appcompat:appcompat:1.7.0`
- **Purpose**: Base Android application framework with AppCompatActivity, EdgeToEdge support
- **Key Classes Used**:
  - `AppCompatActivity` — base class for MainActivity
  - `EdgeToEdge.enable()` — enables edge-to-edge display
  - `findViewById()` — view lookup
  - `ContextCompat.getColor()` — color resource access

## Material Design Components (Material Library)

- **Package**: `com.google.android.material:material:1.12.0`
- **Purpose**: Material Design theming and components
- **Used Components**:
  - `Spinner` — dropdown for game mode selection
  - `Button` — standard Android button
  - `TextView` — for status and title display

## Layout Library

- **Package**: `androidx.constraintlayout:constraintlayout:2.2.0`
- **Purpose**: Layout management (though not actively used in this layout - uses LinearLayout/GridLayout)

## Testing Framework

- **Package**: `junit:junit:4.13.2`
- **Purpose**: Unit testing for model classes
- **Test Class**: `ModelUnitTest` in `app/src/test/java/`

## No External Libraries

- Project uses only standard AndroidX libraries and JUnit 4
- No third-party game libraries, AI libraries, or external services
- Pure Android SDK + Material Design components

## AndroidX Ecosystem

- `androidx.appcompat:appcompat:1.7.0` — app compatibility library
- `androidx.activity:activity:1.9.3` — activity management
- `com.google.android.material:material:1.12.0` — Material Design components
- `androidx.constraintlayout:constraintlayout:2.2.0` — constraint-based layout (not used in this project's layout)

## Version Management

- compileSdk = 35 (Android 13+)
- minSdk = 26 (Android 8.0)
- targetSdk = 35
- JavaVersion.VERSION_17 — modern Java features with backward compatibility

## No Custom Libraries

- All functionality implemented with standard Android components
- Model layer is completely framework-agnostic (pure Java)
- No custom view classes or custom drawing code