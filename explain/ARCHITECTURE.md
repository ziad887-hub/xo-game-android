# Architecture

## Layered Architecture

The project follows a clear separation between **Model** (pure logic) and **View** (Android UI). The Model has no Android dependencies; the View delegates to the Model.

```
+----------------------+       +----------------------+
|   Android UI Layer   |<----->|   Game Model Layer   |
|  (MainActivity + XML)  |       |  (Board, Game, etc.) |
+----------------------+       +----------------------+
```

### Model (Game Logic)

Pure Java classes, no Android framework imports. Responsibilities:

- **`Board`** — 3x3 cell grid, place/validate marks, detect winning lines, full-board checks.
- **`Game`** — orchestrates a match: players, turn order, status progression (IN_PROGRESS → X_WON/O_WON/DRAW), `makeMove()`, `makeAutomaticMoveIfNeeded()`, `reset()`.
- **`Player`** — interface with `getName()`, `getMark()`, `isAutomatic()`. Implementations:
  - **`HumanPlayer`** — moves come from UI click.
  - **`ComputerPlayer`** — random valid move selector (`chooseMove(Board)`).
- **`Mark`** — enum {X, O, EMPTY} with `symbol()` and `other()`.
- **`Move`** — immutable value object {row, col}.
- **`GameStatus`** — enum {IN_PROGRESS, X_WON, O_WON, DRAW} with `isGameOver()`.

### Dependency Flow (unidirectional)

```
MainActivity → Game → Board → (Mark, Move) → Player (Human/Computer)
```

The Android UI never contains game-rule code; it only forwards user clicks and updates visuals from the Model's state.

### Key Design Decisions

- **No circular dependencies**: Model cannot import android.*; UI cannot contain win-checking logic.
- **Single source of truth**: `game.getBoard()` is the authoritative board state; UI renders from it (`refreshBoard()`).
- **Automatic mode**: When the current player is a `ComputerPlayer`, the UI posts `maybeRunAutomaticMove()` after the human's move, which calls `game.makeAutomaticMoveIfNeeded()`.
- **Spinner-mediated mode selection**: UI chooses between two-player (both HumanPlayer) and VS Computer (HumanPlayer + ComputerPlayer with Mark.O).

### Architectural Diagram (text)

```
┌─────────────────────┐
│   activity_main.xml   │   (GridLayout of 9 Buttons, Spinner, TextViews)
└─────────┬───────────┘
          │
          ▼
+─────────────────────+
│    MainActivity.java  │   (onCreate → startNewGame → bindBoardButtons → handleCellClick → refreshBoard)
+─────────────────────┬─────────────────────
                      │
                      │ game.makeMove(row, col)
                      ▼
+─────────────────────┐
│      Game.java        │   (makeMove, makeAutomaticMoveIfNeeded, updateStatusAfterMove, switchTurn, reset, getStatusMessage)
└─────────────────────┬─────────────────────
                      │
                      │ board.placeMark(move, mark)
                      ▼
+─────────────────────┐
│      Board.java       │   (placeMark, isCellEmpty, getWinningLine, isFull, reset, getMark, getWinningMark, snapshot)
└─────────────────────┬─────────────────────
                      │
                      │ Mark.X / Mark.O / Mark.EMPTY
                      ▼
+─────────────────────┐
│      Player.java      │   (interface: getName, getMark, isAutomatic)
│   HumanPlayer.java   │   (isAutomatic = false)
│   ComputerPlayer.java│   (isAutomatic = true, chooseMove random)
└─────────────────────┘
```
