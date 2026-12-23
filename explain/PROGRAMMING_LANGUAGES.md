# Programming Languages

## Primary Language: Java

- **Version**: Java 17 (compile and target compatibility)
- **Role**: 
  - **Model Layer**: Pure Java implementation of Tic-Tac-Toe game logic (`com.aikoes.xogame.model` package)
  - **Android UI Layer**: Java for Android components (`MainActivity.java`, Android SDK classes)

## Secondary Language: XML

- **Purpose**: Android UI layout definition
- **File**: `activity_main.xml` in `res/layout/`
- **Content**: LinearLayout structure with TextViews, Spinner, Button, and GridLayout for 3x3 board

## No Other Languages Used

- The project is 100% Java-based with XML configuration
- No Kotlin, JavaScript, Python, or other languages present
- All logic resides in the `com.aikoes.xogame.model` package with no Android framework dependencies

## Compilation

- Android Gradle Plugin handles Java compilation
- Source compatibility: JavaVersion.VERSION_17
- Target compatibility: JavaVersion.VERSION_17
- Bytecode generation follows standard Java 17 bytecode

## Language Features Used

- **Object-Oriented Programming**: Classes, interfaces, enums, final classes
- **Functional Programming**: Lambda expressions not used; method references not used
- **Immutability**: `Move` class is immutable (final with private constructor)
- **Static Analysis**: Code follows Java conventions, no obvious violations
- **Error Handling**: IllegalArgumentException for invalid player states, IllegalArgumentException for out-of-bounds positions