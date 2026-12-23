# Data Flow

## Overview

Data flows unidirectionally: **User Input → Model → UI Update**. The Model never calls the UI. The UI queries the Model after each state change.

```
┌──────────────┐     User Click      ┌──────────────┐
│   Android    │  ─────────────────► │   Game       │
│   UI Layer   │                     │   (makeMove) │
│  (MainActivity)                     └──────┬───────┘
└──────────────┘                            │
        ▲                                   │
        │         game.getBoard()           │
        │◄──────────────────────────────────┘
        │
        │  refreshBoard() / updateStatus()
        │
        ▼
┌──────────────┐
│   XML UI     │   (Button text, colors, enabled state)
│  (activity_  │
│  main.xml)   │
└──────────────┘
```

## Data Structures

### Board State (`Board.java`)
- `Mark[][] cells` — 3x3 array of Mark enum values (X, O, EMPTY)
- Accessed via:
  - `getMark(row, col)` — read-only
  - `placeMark(move, mark)` — mutates state, returns boolean success
  - `snapshot()` — returns deep copy `Mark[][]` for UI rendering / testing
  - `getWinningLine()` — returns `int[3][2]` of winning coordinates or null
  - `getWinningMark()` — returns winning Mark or EMPTY

### Game State (`Game.java`)
- `Board board` — reference to shared board
- `Player playerX`, `playerO` — the two players (immutable after construction)
- `Player currentPlayer` — whose turn it is (X or O)
- `GameStatus status` — IN_PROGRESS, X_WON, O_WON, DRAW
- Methods:
  - `makeMove(row, col)` — validates, places, updates status, switches turn
  - `makeAutomaticMoveIfNeeded()` — if currentPlayer is ComputerPlayer, calls its chooseMove
  - `getStatusMessage()` — human-readable string for UI
  - `reset()` — clears board, resets currentPlayer to playerX, status to IN_PROGRESS

### Player Identity (`Player.java` + implementations)
- Interface: `getName()`, `getMark()`, `isAutomatic()`
- `HumanPlayer`: `isAutomatic() = false`
- `ComputerPlayer`: `isAutomatic() = true`, `chooseMove(Board)` returns random valid Move

### Value Objects
- `Mark` — enum with `symbol()` (returns "X", "O", or ""), `other()` (returns opposite)
- `Move` — immutable {row, col} with getters and toString
- `GameStatus` — enum with `isGameOver()`

## UI-to-Model Data Mapping

| UI Element | Model Source | Update Trigger |
|------------|--------------|----------------|
| `cellButtons[r][c].text` | `board.getMark(r,c).symbol()` | `refreshBoard()` |
| `cellButtons[r][c].enabled` | `!game.isGameOver() && mark == EMPTY` | `refreshBoard()` |
| `cellButtons[r][c].textColor` | `mark == X ? x_color : o_color` | `refreshBoard()` |
| `cellButtons[r][c].background` | `isCellInWinningLine ? bg_cell_win : bg_cell` | `refreshBoard()` |
| `statusText.text` | `game.getStatusMessage()` | `updateStatus()` |
| `statusText.textColor` | based on `game.getStatus()` | `updateStatus()` |

## Computer Move Data Flow

```
MainActivity.handleCellClick()
    │
    ▼ (after human move placed)
game.makeMove(row, col)
    │
    ├─► board.placeMark(move, currentPlayer.mark)
    │
    ├─► updateStatusAfterMove() → board.getWinningMark() / board.isFull()
    │
    ├─► if not game over → switchTurn()
    │
    └─► returns true
    │
    ▼
refreshBoard() + updateStatus()
    │
    ▼ (if currentPlayer.isAutomatic)
statusText.post(maybeRunAutomaticMove)
    │
    ▼
maybeRunAutomaticMove()
    │
    ▼
game.makeAutomaticMoveIfNeeded()
    │
    ├─► computerPlayer.chooseMove(board) → Move
    │
    ├─► board.placeMark(move, currentPlayer.mark)
    │
    ├─► updateStatusAfterMove()
    │
    ├─► if not game over → switchTurn()
    │
    └─► returns Move (or null)
    │
    ▼
refreshBoard() + updateStatus()
```

## No Circular Data Flow

- **Model never pushes to UI** — UI polls model after each interaction
- **Model never holds UI references** — zero Android imports in model package
- **UI holds model references** — `Game game` field in `MainActivity`

## Persistence

- No database or persistent storage — game state exists only in memory during the Activity lifecycle
- `onSaveInstanceState` not implemented — rotating device resets the game (acceptable for this simple app)
- Test data: `ModelUnitTest` creates fresh `Game`, `Board`, `Player` instances for each test case
