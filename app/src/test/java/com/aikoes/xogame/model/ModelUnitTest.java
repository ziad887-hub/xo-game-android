package com.aikoes.xogame.model;

import org.junit.Test;

import java.util.Random;

import static org.junit.Assert.*;

/**
 * JUnit4 tests for the reusable XO model (Android project).
 */
public class ModelUnitTest {

    @Test
    public void boardStartsEmpty() {
        Board board = new Board();
        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                assertEquals(Mark.EMPTY, board.getMark(r, c));
            }
        }
        assertFalse(board.isFull());
        assertEquals(Mark.EMPTY, board.getWinningMark());
    }

    @Test
    public void placeMarkAndRejectOccupied() {
        Board board = new Board();
        assertTrue(board.placeMark(new Move(1, 1), Mark.X));
        assertEquals(Mark.X, board.getMark(1, 1));
        assertFalse(board.placeMark(new Move(1, 1), Mark.O));
        assertEquals(Mark.X, board.getMark(1, 1));
    }

    @Test
    public void detectsRowWin() {
        Game game = new Game(new HumanPlayer("X", Mark.X), new HumanPlayer("O", Mark.O));
        assertTrue(game.makeMove(0, 0)); // X
        assertTrue(game.makeMove(1, 0)); // O
        assertTrue(game.makeMove(0, 1)); // X
        assertTrue(game.makeMove(1, 1)); // O
        assertTrue(game.makeMove(0, 2)); // X wins
        assertEquals(GameStatus.X_WON, game.getStatus());
        assertTrue(game.isGameOver());
    }

    @Test
    public void detectsColumnWin() {
        Game game = new Game(new HumanPlayer("X", Mark.X), new HumanPlayer("O", Mark.O));
        assertTrue(game.makeMove(0, 1)); // X
        assertTrue(game.makeMove(0, 0)); // O
        assertTrue(game.makeMove(1, 1)); // X
        assertTrue(game.makeMove(0, 2)); // O
        assertTrue(game.makeMove(2, 1)); // X wins col
        assertEquals(GameStatus.X_WON, game.getStatus());
    }

    @Test
    public void detectsDiagonalWin() {
        Game game = new Game(new HumanPlayer("X", Mark.X), new HumanPlayer("O", Mark.O));
        assertTrue(game.makeMove(0, 0)); // X
        assertTrue(game.makeMove(0, 1)); // O
        assertTrue(game.makeMove(1, 1)); // X
        assertTrue(game.makeMove(0, 2)); // O
        assertTrue(game.makeMove(2, 2)); // X wins diag
        assertEquals(GameStatus.X_WON, game.getStatus());
    }

    @Test
    public void detectsDraw() {
        Game game = new Game(new HumanPlayer("X", Mark.X), new HumanPlayer("O", Mark.O));
        int[][] moves = {
                {0, 0}, {0, 1}, {0, 2},
                {1, 2}, {1, 0}, {1, 1},
                {2, 1}, {2, 0}, {2, 2}
        };
        for (int[] m : moves) {
            assertTrue("Move should be accepted: " + m[0] + "," + m[1], game.makeMove(m[0], m[1]));
        }
        assertEquals(GameStatus.DRAW, game.getStatus());
        assertTrue(game.isGameOver());
    }

    @Test
    public void rejectsMoveAfterGameOver() {
        Game game = new Game(new HumanPlayer("X", Mark.X), new HumanPlayer("O", Mark.O));
        game.makeMove(0, 0); // X
        game.makeMove(1, 0); // O
        game.makeMove(0, 1); // X
        game.makeMove(1, 1); // O
        game.makeMove(0, 2); // X wins
        assertEquals(GameStatus.X_WON, game.getStatus());
        assertFalse(game.makeMove(2, 2));
        assertEquals(Mark.EMPTY, game.getBoard().getMark(2, 2));
    }

    @Test
    public void resetClearsGame() {
        Game game = new Game(new HumanPlayer("X", Mark.X), new HumanPlayer("O", Mark.O));
        game.makeMove(0, 0);
        game.makeMove(1, 1);
        game.reset();
        assertEquals(GameStatus.IN_PROGRESS, game.getStatus());
        assertEquals(Mark.X, game.getCurrentPlayer().getMark());
        assertEquals(Mark.EMPTY, game.getBoard().getMark(0, 0));
    }

    @Test
    public void computerChoosesValidMove() {
        Board board = new Board();
        board.placeMark(new Move(0, 0), Mark.X);
        board.placeMark(new Move(0, 1), Mark.O);
        ComputerPlayer cpu = new ComputerPlayer("CPU", Mark.X, new Random(42));
        Move move = cpu.chooseMove(board);
        assertNotNull(move);
        assertTrue(board.isCellEmpty(move.getRow(), move.getCol()));
    }

    @Test
    public void gameVsComputerCompletes() {
        Game game = new Game(new HumanPlayer("X", Mark.X), new ComputerPlayer("CPU", Mark.O, new Random(1)));
        int[] xRows = {0, 0, 1, 2, 2, 1, 2, 0, 1};
        int[] xCols = {0, 2, 0, 0, 2, 2, 1, 1, 1};
        int xi = 0;
        int guard = 0;
        while (!game.isGameOver() && guard < 20) {
            guard++;
            if (game.getCurrentPlayer().getMark() == Mark.X) {
                boolean moved = false;
                while (xi < xRows.length && !moved) {
                    moved = game.makeMove(xRows[xi], xCols[xi]);
                    xi++;
                }
                assertTrue("Scripted X move should be possible", moved);
            } else {
                Move m = game.makeAutomaticMoveIfNeeded();
                assertTrue("Computer should move or game should be over", m != null || game.isGameOver());
            }
        }
        assertTrue(game.isGameOver());
    }
}
