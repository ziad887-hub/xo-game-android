package com.aikoes.xogame.model;

/**
 * Coordinates a Tic-Tac-Toe match: players, board, turn, and status.
 * Contains game rules/flow but no UI code.
 */
public class Game {
    private final Board board;
    private final Player playerX;
    private final Player playerO;
    private Player currentPlayer;
    private GameStatus status;

    public Game(Player playerX, Player playerO) {
        if (playerX == null || playerO == null) {
            throw new IllegalArgumentException("Players must not be null");
        }
        if (playerX.getMark() != Mark.X || playerO.getMark() != Mark.O) {
            throw new IllegalArgumentException("Player X must use mark X and Player O must use mark O");
        }
        this.board = new Board();
        this.playerX = playerX;
        this.playerO = playerO;
        this.currentPlayer = playerX; // X always starts
        this.status = GameStatus.IN_PROGRESS;
    }

    public Board getBoard() {
        return board;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public Player getPlayerX() {
        return playerX;
    }

    public Player getPlayerO() {
        return playerO;
    }

    public GameStatus getStatus() {
        return status;
    }

    public boolean isGameOver() {
        return status.isGameOver();
    }

    /**
     * Attempts to place the current player's mark at the given position.
     *
     * @return true if the move was accepted, false if rejected
     */
    public boolean makeMove(int row, int col) {
        if (isGameOver()) {
            return false;
        }
        Move move = new Move(row, col);
        boolean placed = board.placeMark(move, currentPlayer.getMark());
        if (!placed) {
            return false;
        }
        updateStatusAfterMove();
        if (!isGameOver()) {
            switchTurn();
        }
        return true;
    }

    /**
     * If the current player is automatic (computer), make its move.
     * Returns the move that was made, or null if no automatic move was made.
     */
    public Move makeAutomaticMoveIfNeeded() {
        if (isGameOver() || !currentPlayer.isAutomatic()) {
            return null;
        }
        if (!(currentPlayer instanceof ComputerPlayer computerPlayer)) {
            return null;
        }
        Move chosen = computerPlayer.chooseMove(board);
        if (chosen == null) {
            return null;
        }
        boolean placed = board.placeMark(chosen, currentPlayer.getMark());
        if (!placed) {
            return null;
        }
        updateStatusAfterMove();
        if (!isGameOver()) {
            switchTurn();
        }
        return chosen;
    }

    /** Resets the game for a new round. X always starts. */
    public void reset() {
        board.reset();
        currentPlayer = playerX;
        status = GameStatus.IN_PROGRESS;
    }

    public String getStatusMessage() {
        return switch (status) {
            case IN_PROGRESS -> currentPlayer.getName() + "'s turn (" + currentPlayer.getMark().symbol() + ")";
            case X_WON -> playerX.getName() + " wins! (X)";
            case O_WON -> playerO.getName() + " wins! (O)";
            case DRAW -> "It's a draw!";
        };
    }

    private void updateStatusAfterMove() {
        Mark winner = board.getWinningMark();
        if (winner == Mark.X) {
            status = GameStatus.X_WON;
        } else if (winner == Mark.O) {
            status = GameStatus.O_WON;
        } else if (board.isFull()) {
            status = GameStatus.DRAW;
        } else {
            status = GameStatus.IN_PROGRESS;
        }
    }

    private void switchTurn() {
        currentPlayer = (currentPlayer == playerX) ? playerO : playerX;
    }
}
