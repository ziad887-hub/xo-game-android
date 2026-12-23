# Move.java - File Explanation

**Path**: `app/src/main/java/com/aikoes/xogame/model/Move.java`
**Package**: `com.aikoes.xogame.model`
**Role**: Immutable value object representing a board position

## Class Overview

```java
public final class Move
```

Declared `final` — cannot be subclassed. Fields are final — immutable after construction.

## Fields

| Field | Type | Visibility | Purpose |
|-------|------|------------|---------|
| `row` | `int` | `private final` | Board row (0-2) |
| `col` | `int` | `private final` | Board column (0-2) |

## Constructor

```java
public Move(int row, int col)
```

Sets `this.row = row` and `this.col = col`. No validation performed here — validation happens at `Board` level (`Board.placeMark` calls `Board.isCellEmpty`/`Board.isInside`).

## Methods

### getRow()

```java
public int getRow()
```
Returns row index (0-2).

### getCol()

```java
public int getCol()
```
Returns column index (0-2).

### toString()

```java
@Override
public String toString()
```
Returns `"Move[row=<row>, col=<col>]"` for debugging.

## Design Rationale

- **Immutable**: Once created, coordinates cannot change — prevents accidental mutation
- **Final class**: Cannot be extended — maintains immutability guarantee
- **No setters**: Read-only access via getters

## Usage Context

- `Board.placeMark(Move move, Mark mark)` — receives Move to place mark
- `ComputerPlayer.chooseMove(Board)` — returns Move
- `Game.makeMove(row, col)` — creates `new Move(row, col)` internally
- `Game.makeAutomaticMoveIfNeeded()` — receives Move back from computer

## Dependencies

None (pure Java, no imports).