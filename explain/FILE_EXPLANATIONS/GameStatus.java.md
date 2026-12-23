# GameStatus.java - File Explanation

**Path**: `app/src/main/java/com/aikoes/xogame/model/GameStatus.java`
**Package**: `com.aikoes.xogame.model`
**Role**: Enum representing the game state

## Enum Overview

```java
public enum GameStatus {
    IN_PROGRESS,
    X_WON,
    O_WON,
    DRAW;
```

Four possible states a Tic-Tac-Toe match can be in.

## Methods

### isGameOver()

```java
public boolean isGameOver()
```
Returns `true` when the game has reached a terminal state:
- `IN_PROGRESS` → `false`
- `X_WON` → `true`
- `O_WON` → `true`
- `DRAW` → `true`

```java
return this != IN_PROGRESS;
```

## Usage Context

- `Game.status` field holds the current GameStatus
- `Game.isGameOver()` delegates to `status.isGameOver()`
- `MainActivity.handleCellClick()` checks `game.isGameOver()` to block input
- `MainActivity.refreshBoard()` disables buttons when `game.isGameOver()`
- `MainActivity.updateStatus()` switches on status for color selection
- `Game.getStatusMessage()` switches on status for user messages

## State Transitions

```
IN_PROGRESS ──► X_WON   (when board.getWinningMark() == X)
IN_PROGRESS ──► O_WON   (when board.getWinningMark() == O)
IN_PROGRESS ──► DRAW    (when board.isFull() && no winner)
X_WON/O_WON/DRAW ──► IN_PROGRESS (via game.reset())
```

## Design Rationale

- **Type safety**: Enum prevents invalid status values
- **Self-documenting**: Method name `isGameOver()` clearly conveys terminal state check
- **Exhaustive switch**: Java enhanced switch covers all 4 states in `Game.getStatusMessage()`

## Dependencies

None (pure Java enum, no imports).