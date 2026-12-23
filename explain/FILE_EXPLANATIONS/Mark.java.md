# Mark.java - File Explanation

**Path**: `app/src/main/java/com/aikoes/xogame/model/Mark.java`
**Package**: `com.aikoes.xogame.model`
**Role**: Enum representing cell values (X, O, EMPTY)

## Enum Overview

```java
public enum Mark {
    X,
    O,
    EMPTY;
```

Three possible cell states in Tic-Tac-Toe.

## Methods

### symbol()

```java
public String symbol()
```
**Returns**: Display string for UI
- `X` → `"X"`
- `O` → `"O"`
- `EMPTY` → `""` (empty string)

Used by `MainActivity.refreshBoard()` for button text.

### other()

```java
public Mark other()
```
**Returns**: Opposite mark
- `X` → `O`
- `O` → `X`
- `EMPTY` → throws `IllegalStateException("EMPTY has no opposite mark")`

**Usage**: Could be used for AI logic or determining opponent; currently not used in codebase but available for extensibility.

## Design Notes

- Using `enum` provides type safety — impossible to create invalid Mark values
- `symbol()` cleanly maps to UI display
- `other()` prevents accidentally calling on EMPTY (throws meaningful exception)
- Enum constants are implicitly `public static final`

## Usage Context

- `Board.cells` stores `Mark[][]`
- `Player.getMark()` returns Mark
- `Game.makeMove()` uses `currentPlayer.getMark()`
- `MainActivity.refreshBoard()` uses `mark.symbol()` and color logic based on Mark

## Dependencies

None (pure Java enum, no imports).