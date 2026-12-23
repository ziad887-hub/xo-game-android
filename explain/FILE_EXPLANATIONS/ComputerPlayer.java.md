# ComputerPlayer.java - File Explanation

**Path**: `app/src/main/java/com/aikoes/xogame/model/ComputerPlayer.java`
**Package**: `com.aikoes.xogame.model`
**Role**: Computer opponent — picks a random valid move

## Class Overview

```java
public class ComputerPlayer implements Player
```

Concrete implementation of `Player`. Provides automatic moves without UI interaction. Intentionally simple (random selection) — no minimax AI.

## Fields

| Field | Type | Visibility | Purpose |
|-------|------|------------|---------|
| `name` | `String` | `private final` | Player name |
| `mark` | `Mark` | `private final` | Player's mark (X or O) |
| `random` | `java.util.Random` | `private final` | RNG for move selection |

## Constructors

### Primary (2 args)

```java
public ComputerPlayer(String name, Mark mark)
```
Delegates to `(name, mark, new Random())`.

### Secondary (3 args)

```java
public ComputerPlayer(String name, Mark mark, Random random)
```

**Parameters**:
- `name`: Player name (trimmed; defaults to `"Computer (" + mark.name() + ")"` if blank)
- `mark`: Must be `Mark.X` or `Mark.O` (throws `IllegalArgumentException` otherwise)
- `random`: `java.util.Random` instance (defaults to `new Random()` if null)

## Method Implementations

### getName()

Returns trimmed player name.

### getMark()

Returns player's Mark enum value.

### isAutomatic()

Returns `true` — computer player provides moves automatically.

### chooseMove(Board)

```java
public Move chooseMove(Board board)
```

**Purpose**: Select a random empty cell
**Algorithm**:
1. Iterate all 3×3 cells (`Board.SIZE = 3`)
2. Collect cells where `board.isCellEmpty(row, col)` is true into `List<Move> available`
3. If `available.isEmpty()` → return `null` (no moves left)
4. Return `available.get(random.nextInt(available.size()))` — random selection

**Returns**: A random valid `Move`, or `null` if board is full

## Usage Context

Called by `Game.makeAutomaticMoveIfNeeded()` when `currentPlayer.isAutomatic()` is true.

## Testing Notes

Tested via `ModelUnitTest.computerChoosesValidMove()`:
- Creates board with some cells occupied
- Uses fixed `Random(42)` for deterministic output
- Verifies returned move targets an empty cell

Tested via `ModelUnitTest.gameVsComputerCompletes()`:
- ComputerPlayer O vs HumanPlayer X
- Scripted X moves interleaved with computer automatic moves
- Verifies game reaches completion

## Dependencies

- `java.util.ArrayList`
- `java.util.List`
- `java.util.Random`
- `com.aikoes.xogame.model.Board`
- `com.aikoes.xogame.model.Move`
- `com.aikoes.xogame.model.Mark`
- `com.aikoes.xogame.model.Player`