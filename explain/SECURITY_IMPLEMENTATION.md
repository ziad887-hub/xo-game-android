# Security Implementation

## Input Validation

### Model Layer Validation

**Board.isInside(row, col)** - Validates coordinates are within bounds:
```java
return row >= 0 && row < SIZE && col >= 0 && col < SIZE;
```

**Board.placeMark(move, mark)** - Validates move and mark:
- Rejects null move
- Rejects null or EMPTY mark
- Validates cell is empty (rejects occupied cells)

**Game constructor** - Validates players are not null:
```java
if (playerX == null || playerO == null) {
    throw new IllegalArgumentException("Players must not be null");
}
```

**Game constructor** - Validates player marks:
```java
if (playerX.getMark() != Mark.X || playerO.getMark() != Mark.O) {
    throw new IllegalArgumentException("Player X must use mark X and Player O must use mark O");
}
```

**HumanPlayer constructor** - Validates mark is not null or EMPTY:
```java
if (mark == null || mark == Mark.EMPTY) {
    throw new IllegalArgumentException("HumanPlayer mark must be X or O");
}
```

**ComputerPlayer constructor** - Validates mark similarly.

**Board.getMark(row, col)** - Validates position and throws IllegalArgumentException for out-of-bounds:
```java
if (!isInside(row, col)) {
    throw new IllegalArgumentException("Position out of bounds: row=" + row + ", col=" + col);
}
```

**Mark.other()** - Throws IllegalStateException if called on EMPTY.

### UI Input Handling

- Cell click handler `handleCellClick(row, col)` ignores clicks when game is over or when current player is automatic (computer)
- `game.makeMove(row, col)` already validates the move (returns false for invalid moves)
- Invalid moves are silently ignored (safe behavior)

## Security Principles Applied

1. **Defense in depth**: 
   - Model validates inputs (Board.placeMark, Game constructor, positions)
   - UI validates game state before forwarding clicks

2. **No SQL injection**: No database queries exist.

3. **No path traversal**: No file paths are used.

4. **No command injection**: No shell commands are executed.

5. **No insecure deserialization**: No serialization of untrusted data.

6. **No XSS**: No HTML rendering in the UI.

7. **No CSRF**: No network communication.

8. **No secrets**: No credentials, API keys, or tokens are stored or used.

## Android Security Configuration

**AndroidManifest.xml**:
- `android:allowBackup="true"` - Allows backup (could be modified for security)
- No permissions declared (game is offline, no permissions needed)

**Internet Access**: Not needed (offline game, no network calls).

## Data Security

- **No data persistence**: Game state is kept in memory only
- **No sensitive data**: No user data beyond the game itself

## Code Security Review

- The model is pure Java and can be unit tested without Android
- No reflection-based access to internal state
- All public methods have clear contracts

## Security Assessment Summary

| Security Aspect | Status |
|----------------|--------|
| Input Validation | IMPLEMENTED (model-level) |
| SQL Injection | NOT APPLICABLE (no database) |
| Path Traversal | NOT APPLICABLE (no file access) |
| Command Injection | NOT APPLICABLE (no shell) |
| XSS | NOT APPLICABLE (no HTML) |
| CSRF | NOT APPLICABLE (no network) |
| Secrets Exposure | NOT APPLICABLE (no secrets) |
| Local File Access | NOT APPLICABLE (no files) |
| Network Security | NOT APPLICABLE (no network) |

## Remaining Risks

- None identified for this offline, single-device application
- The application has no authentication/authorization requirements
- Model logic is correct as verified by unit tests