# Testing Explanation

## Test Framework

- **Framework**: JUnit 4 (junit:junit:4.13.2)
- **Test Class**: `ModelUnitTest` in `app/src/test/java/com/aikoes/xogame/model/ModelUnitTest.java`
- **Run Command**: `./gradlew test` (or `./gradlew testDebugUnitTest`)

## Test Coverage

### Test 1: `boardStartsEmpty`
- Creates `Board`, verifies all cells are EMPTY
- Verifies `isFull()` is false (board not full)
- Verifies `getWinningMark()` is EMPTY

### Test 2: `placeMarkAndRejectOccupied`
- Places X at (1,1) via `placeMark(new Move(1, 1), Mark.X)`
- Verifies `getMark(1, 1)` returns X
- Attempts to place O at (1,1) (occupied) and verifies rejection

### Test 3: `detectsRowWin`
- Creates game with HumanPlayer X and HumanPlayer O
- X and O alternate moves to form a row win
- Verifies `game.getStatus()` is X_WON and `isGameOver()` is true

### Test 4: `detectsColumnWin`
- Similar sequence forming a column win (X wins column)

### Test 5: `detectsDiagonalWin`
- Similar sequence forming a diagonal win (X wins diagonal)

### Test 6: `detectsDraw`
- Executes 9 moves in a pattern that fills the board without a winner
- Verifies `game.getStatus()` is DRAW and `isGameOver()` is true

### Test 7: `rejectsMoveAfterGameOver`
- Game reaches X_WON after row win
- Attempts another move (should be rejected, cell remains EMPTY)

### Test 8: `resetClearsGame`
- Creates game, makes moves, calls `game.reset()`
- Verifies status back to IN_PROGRESS, board empty, currentPlayer is playerX

### Test 9: `computerChoosesValidMove`
- Places X at (0,0) and O at (0,1)
- Creates ComputerPlayer with fixed Random(42)
- Calls `chooseMove(board)` - verifies move is not null and target cell is empty

### Test 10: `gameVsComputerCompletes`
- Game with HumanPlayer X and ComputerPlayer O (Random(1))
- Scripted X moves via array of coordinates
- Computer moves via `game.makeAutomaticMoveIfNeeded()`
- Verifies game eventually reaches game over

## Test Environment

- Tests run on JVM (no Android framework needed)
- Model package is pure Java, so tests run without Robolectric or Android emulator
- JUnit 4 assertions used (`assertEquals`, `assertTrue`, `assertFalse`, `assertNotNull`)

## Test Results Tracking

Test evidence is stored in `test-results/` (see test-results/SUMMARY.md).

## Testing Status

All model tests are unit tests that verify:
- Board initialization and placement
- Win detection (row, column, diagonal)
- Draw detection
- Move rejection (occupied cells, moves after game over)
- Reset behavior
- Computer player move selection
- Game completion vs computer

No UI tests (no instrumentation tests) - UI is verified by manual inspection only (documented limitation).

## Untested Areas

- MainActivity UI behavior (no instrumentation tests)
- Computer player randomness (no deterministic tests for all cases)
- Win highlighting in UI

## Test Command

```bash
./gradlew testDebugUnitTest
```

## No Paid Testing Tools

All testing uses free, open-source tools (JUnit 4).