# Execution Flow

## User Journey — From App Launch to Game State

### 1. App Launch (`MainActivity.onCreate`)
- `EdgeToEdge.enable(this)` — enables Edge-to-Edge display
- `setContentView(R.layout.activity_main)` — inflates the XML layout
- `findViewById(...)` — retrieves UI references: `statusText`, `modeSpinner`, `newGameButton`
- `setupModeSpinner()` — populates spinner with modes from strings.xml ("Two Players", "VS Computer")
- `bindBoardButtons()` — iterates 3x3 grid, finds each `cellXX` Button by ID, sets `OnClickListener` → `handleCellClick(row, col)`, stores reference in `cellButtons[row][col]`
- `startNewGame()` — called initially and on new game button press

### 2. Start New Game (`startNewGame`)
- Create `playerX = new HumanPlayer("Player X", Mark.X)`
- Determine opponent via `createOpponent()`:
  - If spinner position == MODE_VS_COMPUTER → `new ComputerPlayer("Computer", Mark.O)`
  - Else → `new HumanPlayer("Player O", Mark.O)`
- `game = new Game(playerX, playerO)` — constructs game; X always starts
- `refreshBoard()` — renders board from `game.getBoard()` state
- `updateStatus()` — sets `statusText` to current turn message and appropriate color
- `maybeRunAutomaticMove()` — if current player is automatic (computer), schedules computer move after human-visible delay

### 3. Cell Click (`handleCellClick(row, col)`)
- **Early exit**: if `game.isGameOver()` → ignore (game already finished)
- **Early exit**: if `game.getCurrentPlayer().isAutomatic()` → ignore (computer's turn)
- `game.makeMove(row, col)` — attempts to place current player's mark
  - If move rejected (occupied/invalid) → return safely
- `refreshBoard()` — updates all 9 cell button texts and colors from board state
- `updateStatus()` — updates status text and color based on game status
- If game not over and current player is automatic → post `maybeRunAutomaticMove()` to UI thread

### 4. Automatic Move (`maybeRunAutomaticMove`)
- If game over or current player not automatic → return
- `game.makeAutomaticMoveIfNeeded()` — delegates to `ComputerPlayer.chooseMove(board)`
  - If move != null → `refreshBoard()`, `updateStatus()`
- The `post(this::maybeRunAutomaticMove)` ensures the human sees their X/O before the computer responds

### 5. Refresh Board (`refreshBoard`)
- `game.getBoard()` — authoritative board snapshot
- `board.getWinningLine()` — if there's a winner, cells in the winning line are highlighted
- Iterate 3x3 grid:
  - `board.getMark(row, col)` → get Mark (X, O, or EMPTY)
  - `button.setText(mark.symbol())` — sets "X", "O", or empty string
  - `button.setEnabled(!game.isGameOver() && mark == Mark.ENABLED)` — disable game-over cells and filled cells
  - Color X/O differently using `ContextCompat.getColor(this, R.color.x_color / R.color.o_color)`
  - Apply win highlighting: `button.setBackgroundResource(isCellInWinningLine(...)` → `R.drawable.bg_cell_win` or `R.drawable.bg_cell`
  - `button.setBackgroundTintList(null)` — ensures background drawable is used (Material tint can override)

### 6. Update Status (`updateStatus`)
- `statusText.setText(game.getStatusMessage())` — sets message like "Player X's turn (X)", "Player X wins! (X)", "Player O wins! (O)", "It's a draw!"
- Determine text color based on `game.getStatus()`:
  - X_WON → `R.color.x_color`
  - O_WON → `R.color.o_color`
  - DRAW → `R.color.draw_color`
  - IN_PROGRESS → current player's color (X or O)
- `statusText.setTextColor(...)`

### 7. Computer Move Flow
1. `ComputerPlayer.chooseMove(board)` — gathers all empty cells, picks one at random via `Random.nextInt(available.size())`
2. `game.makeAutomaticMoveIfNeeded()` places the mark, updates status, switches turn
3. `refreshBoard()` and `updateStatus()` update the UI

## Key Invariants

- **Model-driven UI**: All button texts, enabled states, and colors derive from `game.getBoard()` — the model is the single source of truth.
- **Turn alternation**: After each successful `makeMove()`, `switchTurn()` flips `currentPlayer` between `playerX` and `playerO`.
- **Game over stops input**: Once `isGameOver()` is true, all cell buttons are disabled and further clicks are ignored.
- **X always starts**: `Game.reset()` always sets `currentPlayer = playerX`.
