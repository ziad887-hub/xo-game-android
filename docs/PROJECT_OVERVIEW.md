# Project Overview - XO Android

## Goal
Port the XO (Tic-Tac-Toe) OOP project to a native Android app (Java-only) so it can be built as an Android app (and prepared for Play Store release).

## Reuse of OOP model
The model layer was reused from the desktop version with package rename only:
- `Mark`, `GameStatus`, `Move`, `Board`, `Player`, `HumanPlayer`, `ComputerPlayer`, `Game`
- No Android/UI imports in model classes (separation of concerns preserved)

## User workflow
1. User opens the app (MainActivity launcher).
2. UI shows title, status, mode selector, 3x3 board, "New Game".
3. User taps an empty cell.
4. `MainActivity` forwards the move to `Game`.
5. `Game` validates/applies move via `Board`, updates status/turn.
6. `MainActivity` re-renders board/status from model.
7. In "Vs Computer (O)" mode, `MainActivity` triggers `Game.makeAutomaticMoveIfNeeded()` after a human move.
8. Game ends on win/draw; cells disabled until "New Game".

## Data flow
```text
[User taps cell Button]
  -> MainActivity.handleCellClick(row,col)
     -> Game.makeMove(row,col)
        -> Board.placeMark(Move, Mark)
        -> Game.updateStatusAfterMove() / switchTurn()
     <- accepted/rejected
  -> MainActivity.refreshBoard()  (reads Board.getMark)
  -> MainActivity.updateStatus()  (reads Game.getStatusMessage)

[If computer turn]
  -> MainActivity.maybeRunAutomaticMove()
     -> Game.makeAutomaticMoveIfNeeded()
        -> ComputerPlayer.chooseMove(Board)
        -> Board.placeMark() + status/turn update
  -> refreshBoard() + updateStatus()
```

## Platform note (important)
- Desktop Swing version: not uploadable to Google Play.
- This Android version: correct platform/build type for Play (Gradle Android app). Debug APK builds.
- Release Play upload still needs signing + AAB + Play Console listing (see GOOGLE_PLAY_READINESS.md).
