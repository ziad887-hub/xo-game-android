# Project Structure

## Source Tree

```
xo-game-android/
├── app/
│   ├── build.gradle.kts
│   ├── src/
│   │   ├── main/
│   │   │   ├── AndroidManifest.xml
│   │   │   ├── java/
│   │   │   │   └── com/aikoes/xogame/
│   │   │   │       ├── MainActivity.java
│   │   │   │       └── model/
│   │   │   │           ├── Game.java
│   │   │   │           ├── Board.java
│   │   │   │           ├── Player.java
│   │   │   │           ├── HumanPlayer.java
│   │   │   │           ├── ComputerPlayer.java
│   │   │   │           ├── Mark.java
│   │   │   │           ├── Move.java
│   │   │   │           └── GameStatus.java
│   │   │   └── res/
│   │   │       ├── layout/
│   │   │       │   └── activity_main.xml
│   │   │       ├── values/
│   │   │       │   ├── strings.xml
│   │   │       │   ├── colors.xml
│   │   │       │   └── themes.xml
│   │   │       ├── drawable/
│   │   │       │   ├── bg_screen.xml
│   │   │       │   ├── bg_board_card.xml
│   │   │       │   ├── bg_cell.xml
│   │   │       │   ├── bg_cell_win.xml
│   │   │       │   ├── ic_launcher_background.xml
│   │   │       │   └── ic_launcher_foreground.xml
│   │   │       ├── mipmap-anydpi-v26/
│   │   │       │   ├── ic_launcher.xml
│   │   │       │   └── ic_launcher_round.xml
│   │   └── test/
│   │       └── java/
│   │           └── com/aikoes/xogame/model/
│   │               └── ModelUnitTest.java
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
├── local.properties
├── README.md
├── docs/
│   ├── ARCHITECTURE.md
│   ├── BUILD_AND_RUN.md
│   ├── GOOGLE_PLAY_READINESS.md
│   ├── PROJECT_OVERVIEW.md
│   └── screenshots/README.md
├── test-results/
│   └── SUMMARY.md
├── keystore.properties.example
└── explain/                 (this directory)
    ├── README.md
    ├── PROJECT_OVERVIEW.md
    ├── PROJECT_STRUCTURE.md
    ├── ARCHITECTURE.md
    ├── EXECUTION_FLOW.md
    ├── DATA_FLOW.md
    ├── PROGRAMMING_LANGUAGES.md
    ├── FRAMEWORKS_AND_LIBRARIES.md
    ├── DEPENDENCIES.md
    ├── CONFIGURATION.md
    ├── SECURITY_IMPLEMENTATION.md
    ├── TESTING_EXPLANATION.md
    ├── PERFORMANCE_EXPLANATION.md
    ├── DESIGN_DECISIONS.md
    ├── KNOWN_LIMITATIONS.md
    ├── FILE_EXPLANATIONS/
    │   ├── MainActivity.java.md
    │   ├── Game.java.md
    │   ├── Board.java.md
    │   ├── Player.java.md
    │   ├── HumanPlayer.java.md
    │   ├── ComputerPlayer.java.md
    │   ├── Mark.java.md
    │   ├── Move.java.md
    │   └── GameStatus.java.md
    └── DIAGRAMS/
        └── architecture.txt
```

## Package Structure

```
com.aikoes.xogame
├── MainActivity              (UI layer)
└── model                     (Pure Java model layer)
    ├── Board
    ├── ComputerPlayer
    ├── Game
    ├── GameStatus
    ├── HumanPlayer
    ├── Mark
    ├── Move
    └── Player
```

## Resource Structure

```
res/
├── layout/
│   └── activity_main.xml
├── values/
│   ├── strings.xml
│   ├── colors.xml
│   └── themes.xml
├── drawable/
│   ├── bg_screen.xml
│   ├── bg_board_card.xml
│   ├── bg_cell.xml
│   ├── bg_cell_win.xml
│   ├── ic_launcher_background.xml
│   └── ic_launcher_foreground.xml
└── mipmap-anydpi-v26/
    ├── ic_launcher.xml
    └── ic_launcher_round.xml
```