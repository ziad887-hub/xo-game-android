# Architecture - XO Android

## Layers
- **Model (`com.aikoes.xogame.model`)**: pure Java game rules/state (reusable, testable)
- **UI (`com.aikoes.xogame.MainActivity`)**: Android view/controller; renders state and forwards events
- **Android app config**: Manifest, resources, Gradle build

## Class diagram (Mermaid)
```mermaid
classDiagram
    direction TB

    class MainActivity {
      -Button[][] cellButtons
      -TextView statusText
      -Spinner modeSpinner
      -Game game
      +onCreate(Bundle)
      -setupModeSpinner() void
      -bindBoardButtons() void
      -startNewGame() void
      -createOpponent() Player
      -handleCellClick(int row,int col) void
      -maybeRunAutomaticMove() void
      -refreshBoard() void
      -updateStatus() void
    }

    class Game {
      -Board board
      -Player playerX
      -Player playerO
      -Player currentPlayer
      -GameStatus status
      +makeMove(int row,int col) boolean
      +makeAutomaticMoveIfNeeded() Move
      +reset() void
      +getStatusMessage() String
      +getBoard() Board
      +getCurrentPlayer() Player
      +getStatus() GameStatus
      +isGameOver() boolean
    }

    class Board {
      -Mark[][] cells
      +reset() void
      +getMark(int row,int col) Mark
      +isCellEmpty(int row,int col) boolean
      +placeMark(Move move, Mark mark) boolean
      +isFull() boolean
      +getWinningMark() Mark
    }

    class Player {
      <<interface>>
      +getName() String
      +getMark() Mark
      +isAutomatic() boolean
    }
    class HumanPlayer
    class ComputerPlayer {
      +chooseMove(Board board) Move
    }
    class Move {
      -int row
      -int col
      +getRow() int
      +getCol() int
    }
    class Mark {
      <<enumeration>>
      X
      O
      EMPTY
      +symbol() String
      +other() Mark
    }
    class GameStatus {
      <<enumeration>>
      IN_PROGRESS
      X_WON
      O_WON
      DRAW
      +isGameOver() boolean
    }

    MainActivity --> Game : controls
    MainActivity --> Player : creates/uses
    MainActivity --> HumanPlayer : creates
    MainActivity --> ComputerPlayer : creates
    Game *-- Board
    Game --> Player
    Game --> GameStatus
    Game --> Move
    Board --> Mark
    Board --> Move
    HumanPlayer ..|> Player
    ComputerPlayer ..|> Player
    ComputerPlayer --> Board
```

## OOP concepts
- **Encapsulation**: board cells / game state private; accessed via methods.
- **Interface + polymorphism**: `Player` implemented by `HumanPlayer` and `ComputerPlayer`.
- **Separation of concerns**: model has no Android UI code; Activity handles UI only.
- **Enums**: `Mark`, `GameStatus` for type-safe state.
