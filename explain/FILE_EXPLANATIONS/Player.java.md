# Player.java - File Explanation

**Path**: `app/src/main/java/com/aikoes/xogame/model/Player.java`
**Package**: `com.aikoes.xogame.model`
**Role**: Interface abstraction for Tic-Tac-Toe player types

## Interface Overview

```java
public interface Player
```

Pure Java interface defining the contract for all player types. This enables polymorphic behavior in `Game` without knowing concrete implementations.

## Interface Methods

### getName()

```java
public String getName()
```
Returns the player's name string.

### getMark()

```java
public Mark getMark()
```
Returns the player's Mark enum value (X or O).

### isAutomatic()

```java
public boolean isAutomatic()
```
Returns `true` if the player provides moves automatically (computer).

**Contract**: 
- `HumanPlayer` always returns `false`
- `ComputerPlayer` always returns `true`

## Polymorphic Usage in Game

The `Game` class uses `isAutomatic()` to decide whether to schedule computer moves:

```java
// In Game.makeAutomaticMoveIfNeeded():
if (isGameOver() || !currentPlayer.isAutomatic()) {
    return null;
}
// Then safely cast to ComputerPlayer
Move chosen = computerPlayer.chooseMove(board);
```

## Implementations

### HumanPlayer

- **Constructor**: `HumanPlayer(String name, Mark mark)`
- **Name**: Uses provided name or default `"Player " + mark.name()`
- **isAutomatic()**: returns `false` (moves come from UI)
- **Mark validation**: rejects null or EMPTY marks

### ComputerPlayer

- **Constructor**: `ComputerPlayer(String name, Mark mark)` or with `Random`
- **isAutomatic()**: returns `true`
- **chooseMove(Board)**: selects random empty cell

## Design Rationale

Using an interface instead of a boolean flag or class hierarchy:

1. **Clean separation**: All players (human/computer) implement the same contract
2. **Extensible**: New player types can be added without modifying `Game`
3. **Zero coupling**: `Game` only depends on the interface, not concrete classes

## Dependencies

- `Mark` (same package, import via implicit same-package access)
- `java.lang.String`, `java.lang.Boolean`