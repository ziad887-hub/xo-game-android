# Game.java - File Explanation

**Path**: `app/src/main/java/com/aikoes/xogame/model/Game.java`
**Package**: `com.aikoes.xogame.model`
**Role**: Game controller — coordinates players, board, turn order, and game status

## Class Overview

```java
public class Game
```

Pure Java class with no Android dependencies. This is the central orchestrator of game flow.

## Fields

| Field | Type | Visibility | Purpose |
|-------|------|------------|---------|
| `board` | `Board` | `private final` | The 3x3 game board |
| `playerX` | `Player` | `private final` | Player using Mark.X |
| `playerO` | `Player` | `private final` | Player using Mark.O |
| `currentPlayer` | `Player` | `private` | Whose turn it is |
| `status` | `GameStatus` | `private` | Current game state |

## Constructor

```java
public Game(Player playerX, Player playerO)
```

**Purpose**: Initialize a new game
**Validation**:
1. Both players must not be null → `IllegalArgumentException`
2. `playerX.getMark()` must be `Mark.X`, `playerO.getMark()` must be `Mark.O` → `IllegalArgumentException`
3. Creates `new Board()`
4. Sets `currentPlayer = playerX` — **X always starts**
5. Sets `status = GameStatus.IN_PROGRESS`

## Methods (Public)

### getBoard()

```java
public Board getBoard()
```
Returns the authoritative board instance. Used by UI for rendering.

### getCurrentPlayer()

```java
public Player getCurrentPlayer()
```
Returns the player whose turn it is.

### getPlayerX() / getPlayerO()

```java
public Player getPlayerX()
public Player getPlayerO()
```
Return the respective player instances.

### getStatus()

```java
public GameStatus getStatus()
```
Returns current `GameStatus` enum.

### isGameOver()

```java
public boolean isGameOver()
```
Returns `status.isGameOver()` — true when game is X_WON, O_WON, or DRAW.

### makeMove(int, int)

```java
public boolean makeMove(int row, int col)
```

**Purpose**: Place current player's mark at position
**Parameters**: `row` (0-2), `col` (0-2)
**Returns**: `true` if move accepted, `false` if rejected

**Steps**:
1. `if (isGameOver()) return false` — game already over
2. `Move move = new Move(row, col)` — create immutable value object
3. `board.placeMark(move, currentPlayer.getMark())` — attempt placement
4. If `!placed` return false (occupied or invalid)
5. `updateStatusAfterMove()` — check win/draw/in-progress
6. If `!isGameOver()` → `switchTurn()` — flip to other player
7. return true

### makeAutomaticMoveIfNeeded()

```java
public Move makeAutomaticMoveIfNeeded()
```

**Purpose**: If current player is automatic (computer), make its move
**Returns**: The `Move` made, or `null` if no automatic move made

**Steps**:
1. `if (isGameOver() || !currentPlayer.isAutomatic()) return null`
2. `if (!(currentPlayer instanceof ComputerPlayer computerPlayer)) return null`
3. `Move chosen = computerPlayer.chooseMove(board)` — get AI move
4. If `chosen == null` return null
5. `board.placeMark(chosen, currentPlayer.getMark())` — place AI mark
6. `updateStatusAfterMove()`
7. If `!isGameOver()` → `switchTurn()`
8. return chosen

### reset()

```java
public void reset()
```

**Purpose**: Reset game to initial state
**Steps**:
1. `board.reset()` — clear all cells
2. `currentPlayer = playerX` — X always starts
3. `status = GameStatus.IN_PROGRESS`

### getStatusMessage()

```java
public String getStatusMessage()
```

**Purpose**: Human-readable status string for UI
**Returns**:
- `IN_PROGRESS`: `"${name}'s turn (${mark.symbol()})"`
- `X_WON`: `"${playerX.name} wins! (X)"`
- `O_WON`: `"${playerO.name} wins! (O)"`
- `DRAW`: `"It's a draw!"`

## Methods (Private)

### updateStatusAfterMove()

```java
private void updateStatusAfterMove()
```
**Steps**:
1. `Mark winner = board.getWinningMark()`
2. If X → `status = GameStatus.X_WON`
3. If O → `status = GameStatus.O_WON`
4. If board.isFull() → `status = GameStatus.DRAW`
5. Else → `status = GameStatus.IN_PROGRESS`

### switchTurn()

```java
private void switchTurn()
```
Flips `currentPlayer` between `playerX` and `playerO`.

## Key Invariants

- X always starts (constructor sets `currentPlayer = playerX`)
- Turn alternates after every successful non-terminal move
- Game is frozen after `isGameOver()` returns true (all moves rejected)
- Model has no Android imports — testable with plain JUnit

## Dependencies

Imports none (pure Java). References:
- `com.aikoes.xogame.model.Board`
- `com.aikoes.xogame.model.Move`
- `com.aikoes.xogame.model.Player`
- `com.aikoes.xogame.model.Mark`
- `com.aikoes.xogame.model.GameStatus`
- `com.aikoes.xogame.model.ComputerPlayer` (via instanceof check)