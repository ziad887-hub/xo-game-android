# Design Decisions

## Decision 1: Separated Model from UI

**Decision**: The model layer (`com.aikoes.xogame.model`) is pure Java with no Android imports.

**Why**: To keep game logic testable without an Android emulator. JUnit tests run directly on JVM without Robolectric.

**How**: Model classes import only `java.util.*` (ArrayList, List, Random, Arrays). MainActivity holds a `Game` reference and calls its methods.

**Trade-off**: UI layer depends on model; model has no dependency on UI — clean unidirectional dependency.

## Decision 2: Interface-Based Player Design

**Decision**: `Player` is an interface with `HumanPlayer` and `ComputerPlayer` implementations.

**Why**: Allows the `Game` class to work with both human and computer players without knowing their concrete types. The Game only checks `isAutomatic()`.

**How**: `Game.makeAutomaticMoveIfNeeded()` checks `currentPlayer.isAutomatic()`, then casts to `ComputerPlayer` to call `chooseMove(board)`.

**Trade-off**: Slightly more code than a simple boolean, but enables polymorphic player behavior.

## Decision 3: Game as Single Source of Truth

**Decision**: `Game` holds the Board and game state. UI only reads from `game.getBoard()` via `refreshBoard()`.

**Why**: Prevents UI from diverging from model state. All cell text, colors, and enabled states derive from the model.

**How**: `MainActivity.refreshBoard()` reads `board.getMark(row, col)` and `board.getWinningLine()` for every render.

**Trade-off**: UI re-renders all 9 cells on every move (negligible cost for 3x3 grid).

## Decision 4: Enum-Based Mark and Status

**Decision**: `Mark` is enum {X, O, EMPTY}; `GameStatus` is enum {IN_PROGRESS, X_WON, O_WON, DRAW}.

**Why**: Type-safe, self-documenting, prevents invalid state values. `Mark.other()` cleanly returns the opponent mark.

**How**: `Mark.symbol()` returns display string ("X", "O", ""). `GameStatus.isGameOver()` returns true for terminal states.

**Trade-off**: Enum comparison instead of string comparison — cleaner but requires understanding Java enums.

## Decision 5: Immutable Move Value Object

**Decision**: `Move` is final class with private fields and getters only (no setters).

**Why**: Ensures move coordinates cannot be changed after creation. Passed by value safely between classes.

**How**: Constructor sets `row` and `col`; `getRow()` / `getCol()` are read-only.

**Trade-off**: Must create new Move objects for each move — negligible cost for 3x3 board.

## Decision 6: Computer Player = Random Selection

**Decision**: `ComputerPlayer.chooseMove(board)` picks a random empty cell using `java.util.Random`.

**Why**: Keeps implementation simple. The focus is on OOP structure, not game AI.

**How**: Collects all empty cells in a List, picks one via `random.nextInt(size)`.

**Trade-off**: Computer plays randomly, not optimally. Easy to beat but meets project scope (Tic-Tac-Toe structure demonstration).

## Decision 7: Spinner for Mode Selection

**Decision**: Uses Android `Spinner` dropdown to choose between Two Players and VS Computer mode.

**Why**: Simple Android-native UI component, minimal code in `setupModeSpinner()`.

**How**: `modeSpinner.getSelectedItemPosition()` returns MODE_TWO_PLAYERS or MODE_VS_COMPUTER.

**Trade-off**: Less discoverable than radio buttons, but space-efficient.

## Decision 8: OnClickListener Lambdas

**Decision**: Cell buttons use lambda `v -> handleCellClick(r, c)` for click handling.

**Why**: Clean, concise Java 8+ lambda syntax.

**How**: `final int r = row; final int c = col;` then lambda closure captures these values.

**Trade-off**: Standard Android pattern; no downside.

## Decision 9: No Persistence/Save State

**Decision**: Game state is purely in-memory; no SharedPreferences or database.

**Why**: Simple app — no need to persist across device rotation or app restart.

**How**: `startNewGame()` creates fresh Game on each call.

**Trade-off**: Rotating device resets the game (acceptable for this scope).

## Decision 10: Background Tint Null for Material

**Decision**: `button.setBackgroundTintList(null)` after setting background resource.

**Why**: Material Button default tint can override custom background drawables. Setting tint to null ensures `bg_cell` / `bg_cell_win` drawables are visible.

**How**: Called in `refreshBoard()` after `setBackgroundResource(...)`.

**Trade-off**: Extra call per cell per render (negligible for 9 cells).