# Project Overview

## Project: XO Game (Tic-Tac-Toe) Android App

- **Package:** `com.aikoes.xogame`
- **Language:** Java (model) + Java (Android UI)
- **Target:** Android 8.0 (API 26) and newer, compile/target SDK 35
- **Framework:** Android SDK, AndroidX AppCompat, Material Design components (Button, Spinner, TextView), XML layouts
- **Testing:** JUnit 4 (local unit tests, `ModelUnitTest`)

## Structure

```
app/src/main/java/com/aikoes/xogame/
├── MainActivity.java        (Android UI entry point)
└── model/                   (pure Java game logic, no Android imports)
    ├── Game.java
    ├── Board.java
    ├── Player.java
    ├── HumanPlayer.java
    ├── ComputerPlayer.java
    ├── Move.java
    ├── Mark.java
    └── GameStatus.java
app/src/main/res/
├── layout/activity_main.xml
├── values/ (strings, colors, themes)
└── drawable/ (backgrounds, win highlight)
app/src/test/java/com/aikoes/xogame/model/ModelUnitTest.java
```

The model (`com.aikoes.xogame.model`) is pure Java and has no Android dependencies. The UI layer (`MainActivity` and XML resources) has no game-logic code.
