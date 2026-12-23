# Board.java - File Explanation

**Path**: `app/src/main/java/com/aikoes/xogame/model/Board.java`
**Package**: `com.aikoes.xogame.model`
**Role**: Holds the 3x3 Tic-Tac-Toe grid state and detects wins

## Class Overview

```java
public class Board
```

Pure Java class, no Android dependencies. Stores game cell values and provides win detection.

## Fields

| Field | Type | Purpose |
|-------|------|---------|
| `SIZE` | `public static final int = 3` | Board dimension constant |
| `cells` | `private final Mark[][]` | 3x3 array of Mark values |

## Constructor

```java
public Board()
```
Creates `new Mark[SIZE][SIZE]` and calls `reset()` to initialize all cells to `Mark.EMPTY`.

## Methods

### reset()

```java
public void reset()
```
Fills each row with `Mark.EMPTY` via `Arrays.fill(cells[row], Mark.EMPTY)`.

### getMark(int, int)

```java
public Mark getMark(int row, int col)
```
**Returns**: Mark at position (X, O, or EMPTY)
**Validation**: Calls `validatePosition(row, col)` which throws `IllegalArgumentException` if out of bounds.

### isCellEmpty(int, int)

```java
public boolean isCellEmpty(int row, int col)
```
**Returns**: `true` if position is inside board AND cell is EMPTY
**Note**: Does NOT throw for out-of-bounds — safely returns false.

### placeMark(Move, Mark)

```java
public boolean placeMark(Move move, Mark mark)
```
**Returns**: `true` if placed, `false` if rejected

**Steps**:
1. Reject null move → return false
2. Reject null or EMPTY mark → return false
3. Extract `row = move.getRow()`, `col = move.getCol()`
4. Check `isCellEmpty(row, col)` — reject occupied cells
5. `cells[row][col] = mark`
6. return true

### isFull()

```java
public boolean isFull()
```
Iterates all 9 cells. Returns `true` only if no cell is `Mark.EMPTY`.

### getWinningMark()

```java
public Mark getWinningMark()
```
**Returns**: Winning mark (X or O), or `Mark.EMPTY` if no winner
**Logic**: Delegates to `getWinningLine()`. If a line exists, returns the mark at the first cell of that line.

### getWinningLine()

```java
public int[][] getWinningLine()
```

**Returns**: 3 `{row, col}` pairs for the winning line, or `null` if no winner
**Used by UI**: For highlighting the winning cells

**Algorithm** — checks 8 possible lines in fixed order:
1. **Rows** (r=0,1,2): `(r,0), (r,1), (r,2)`
2. **Columns** (c=0,1,2): `(0,c), (1,c), (2,c)`
3. **Diagonal \**: `(0,0), (1,1), (2,2)`
4. **Diagonal /**: `(0,2), (1,1), (2,0)`

Each line validated by `isWinningTriple(a, b, c)`.

### snapshot()

```java
public Mark[][] snapshot()
```
Returns a deep copy of the board (for UI rendering / testing safety).

### isWinningTriple(Mark, Mark, Mark) — private

```java
private boolean isWinningTriple(Mark a, Mark b, Mark c)
```
Returns `a != EMPTY && a == b && b == c` — three matching non-empty marks.

### isInside(int, int) — private

```java
private boolean isInside(int row, int col)
```
Bounds check: `row >= 0 && row < SIZE && col >= 0 && col < SIZE`.

### validatePosition(int, int) — private

```java
private void validatePosition(int row, int col)
```
Throws `IllegalArgumentException` if `!isInside(row, col)`. Used only by `getMark()`.

## Key Behaviors

- `placeMark` is idempotent-safe (rejects duplicate placements)
- `getWinningLine()` returns a newly allocated array each call
- Empty cells are `Mark.EMPTY`, not null — prevents NullPointerException

## Dependencies

- `java.util.Arrays` (for fill/copyOf)
- `Mark`, `Move` (same package)