# HumanPlayer.java - File Explanation

**Path**: `app/src/main/java/com/aikoes/xogame/model/HumanPlayer.java`
**Package**: `com.aikoes.xogame.model`
**Role**: Represents a human player (UI-driven)

## Class Overview

```java
public class HumanPlayer implements Player
```

Concrete implementation of `Player` interface. Moves come from human UI interaction (button clicks).

## Constructor

```java
public HumanPlayer(String name, Mark mark)
```

**Parameters**:
- `name`: String identifier (e.g., "Player X" or custom name)
- `mark`: Must be `Mark.X` or `Mark.O` (rejects null/EMPTY)

**Validation**:
- Throws `IllegalArgumentException` if `mark == null` or `mark == Mark.EMPTY`

## Method Implementations

### getName()

```java
public String getName()
```
Returns `name` with trimming. If blank, uses `"Player " + mark.name()`.

## getMark()

```java
public Mark getMark()
```
Returns the player's Mark enum value.

## isAutomatic()

```java
public boolean isAutomatic()
```
Returns `false` — human players require UI interaction.

## Usage Context

Used by `Game` to determine:
1. Whether to skip UI click handling (`if (currentPlayer.isAutomatic()) return`)
2. Whether to schedule automatic moves (`statusText.post(this::maybeRunAutomaticMove)`)
3. Which player gets to move next (alternating via `switchTurn()`)

## Dependencies

- `com.aikoes.xogame.model.Player` (interface)
- `com.aikoes.xogame.model.Mark`
- `java.lang.String`