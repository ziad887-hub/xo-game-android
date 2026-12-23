# MainActivity.java - File Explanation

**Path**: `app/src/main/java/com/aikoes/xogame/MainActivity.java`
**Package**: `com.aikoes.xogame`
**Role**: Android Activity entry point, UI controller

## Class Overview

```java
public class MainActivity extends AppCompatActivity
```

Extends `AppCompatActivity` from AndroidX for backward-compatible material theming.

## Fields

| Field | Type | Purpose |
|-------|------|---------|
| `MODE_TWO_PLAYERS` | `int` | Constant 0 for spinner position |
| `MODE_VS_COMPUTER` | `int` | Constant 1 for spinner position |
| `cellButtons` | `Button[3][3]` | 2D array of cell button references |
| `statusText` | `TextView` | Status message display |
| `modeSpinner` | `Spinner` | Game mode dropdown |
| `game` | `Game` | Model instance (single source of truth) |

## Methods

### onCreate(Bundle)

```java
@Override
protected void onCreate(Bundle savedInstanceState)
```

**Purpose**: Activity initialization
**Steps**:
1. `super.onCreate(savedInstanceState)` - parent initialization
2. `EdgeToEdge.enable(this)` - enables edge-to-edge display
3. `setContentView(R.layout.activity_main)` - inflates XML layout
4. `findViewById(...)` - retrieves `statusText`, `modeSpinner`, `newGameButton`
5. `setupModeSpinner()` - populates mode dropdown
6. `bindBoardButtons()` - finds all 9 cell buttons, sets click listeners
7. `newGameButton.setOnClickListener(v -> startNewGame())` - new game handler
8. `startNewGame()` - initializes first game

**Parameters**: `savedInstanceState` - unused (no state restoration)

### setupModeSpinner()

```java
private void setupModeSpinner()
```

**Purpose**: Initialize the game mode dropdown
**Steps**:
1. Creates string array from resources: `R.string.mode_two_players`, `R.string.mode_vs_computer`
2. Creates `ArrayAdapter` with simple spinner item layout
3. Sets dropdown view resource
4. Assigns adapter to `modeSpinner`

### bindBoardButtons()

```java
private void bindBoardButtons()
```

**Purpose**: Link XML button IDs to Java array and set click handlers
**Data Structure**: `int[3][3] ids` mapping row/col to `R.id.cellXX`
**Loop**: Nested for-loop over 3x3 grid
**For each cell**:
1. Capture `row` and `col` as final variables for lambda
2. `findViewById(ids[row][col])` → Button
3. `button.setOnClickListener(v -> handleCellClick(r, c))`
4. Store in `cellButtons[row][col]`

### startNewGame()

```java
private void startNewGame()
```

**Purpose**: Reset game state and UI for a new match
**Steps**:
1. `playerX = new HumanPlayer("Player X", Mark.X)` - X is always human
2. `playerO = createOpponent()` - O depends on mode
3. `game = new Game(playerX, playerO)` - constructs Game (X starts)
4. `refreshBoard()` - renders board from model
5. `updateStatus()` - sets status text/color
6. `maybeRunAutomaticMove()` - triggers computer move if applicable

### createOpponent()

```java
private Player createOpponent()
```

**Purpose**: Create Player O based on spinner selection
**Logic**:
```java
if (modeSpinner.getSelectedItemPosition() == MODE_VS_COMPUTER) {
    return new ComputerPlayer("Computer", Mark.O);
}
return new HumanPlayer("Player O", Mark.O);
```

### handleCellClick(int, int)

```java
private void handleCellClick(int row, int col)
```

**Purpose**: Process human player cell click
**Parameters**: `row` (0-2), `col` (0-2)
**Flow**:
1. **Early exit**: `if (game.isGameOver()) return` - ignore clicks after game ends
2. **Early exit**: `if (game.getCurrentPlayer().isAutomatic()) return` - ignore if computer's turn
3. `boolean accepted = game.makeMove(row, col)` - attempt move
4. If `!accepted` return (invalid/occupied)
4. `refreshBoard()` - update cell visuals
5. `updateStatus()` - update status text
6. If game not over and current player is automatic → `statusText.post(this::maybeRunAutomaticMove)`

### maybeRunAutomaticMove()

```java
private void maybeRunAutomaticMove()
```

**Purpose**: Execute computer move if it's computer's turn
**Flow**:
1. **Early exit**: `if (game.isGameOver() || !game.getCurrentPlayer().isAutomatic()) return`
2. `Move move = game.makeAutomaticMoveIfNeeded()` - delegates to Game
3. If `move != null` → `refreshBoard()`, `updateStatus()`

### refreshBoard()

```java
private void refreshBoard()
```

**Purpose**: Synchronize all 9 cell buttons with model state
**Flow**:
1. `Board board = game.getBoard()` - get authoritative board
2. `int[][] winningLine = board.getWinningLine()` - get winning cells (if any)
3. **Nested loop** over 3x3 grid:
   - `Mark mark = board.getMark(row, col)` - get cell state
   - `Button button = cellButtons[row][col]` - get button reference
   - `button.setText(mark.symbol())` - "X", "O", or ""
   - `button.setEnabled(!game.isGameOver() && mark == Mark.EMPTY)` - disable filled/game-over
   - Set text color: X→x_color, O→o_color, empty→x_color (default)
   - `isCellInWinningLine(row, col, winningLine)` - check if part of win
   - `button.setBackgroundResource(isWinningCell ? R.drawable.bg_cell_win : R.drawable.bg_cell)`
   - `button.setBackgroundTintList(null)` - force custom background over Material tint

### isCellInWinningLine(int, int, int[][])

```java
private boolean isCellInWinningLine(int row, int col, int[][] winningLine)
```

**Purpose**: Check if a cell coordinate is in the winning line
**Logic**: Iterates `winningLine` array (3 pairs), returns true if matches

### updateStatus()

```java
private void updateStatus()
```

**Purpose**: Update status TextView with current game message and color
**Flow**:
1. `statusText.setText(game.getStatusMessage())` - message from model
2. Switch on `game.getStatus()`:
   - X_WON → x_color
   - O_WON → o_color
   - DRAW → draw_color
   - IN_PROGRESS → current player's color (X or O)
3. `statusText.setTextColor(ContextCompat.getColor(this, colorRes))`

## Android Lifecycle Notes

- No `onSaveInstanceState` / `onRestoreInstanceState` - game resets on rotation
- No background threads - all work on UI thread (negligible cost)
- `statusText.post(this::maybeRunAutomaticMove)` ensures human move renders before computer responds

## Dependencies

Imports:
- `android.os.Bundle`, `android.widget.*` (Button, TextView, Spinner)
- `androidx.activity.EdgeToEdge`, `androidx.appcompat.app.AppCompatActivity`, `androidx.core.content.ContextCompat`
- All model classes from `com.aikoes.xogame.model.*`

## Testing

No automated UI tests for MainActivity. Manual testing verified:
- Two-player mode: alternating clicks work
- VS Computer mode: computer responds after human move
- New Game button resets correctly
- Win/draw highlighting visible