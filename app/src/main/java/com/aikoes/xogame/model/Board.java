package com.aikoes.xogame.model;

import java.util.Arrays;

/**
 * Holds the 3x3 Tic-Tac-Toe board state.
 * This class contains no UI code.
 */
public class Board {
    public static final int SIZE = 3;

    private final Mark[][] cells;

    public Board() {
        this.cells = new Mark[SIZE][SIZE];
        reset();
    }

    /** Clears the board for a new game. */
    public void reset() {
        for (int row = 0; row < SIZE; row++) {
            Arrays.fill(cells[row], Mark.EMPTY);
        }
    }

    /** Returns the mark at the given position. */
    public Mark getMark(int row, int col) {
        validatePosition(row, col);
        return cells[row][col];
    }

    /** Returns true if the position is inside the board and empty. */
    public boolean isCellEmpty(int row, int col) {
        return isInside(row, col) && cells[row][col] == Mark.EMPTY;
    }

    /**
     * Places a mark on the board.
     *
     * @return true if the move was placed, false if the move was invalid
     */
    public boolean placeMark(Move move, Mark mark) {
        if (move == null || mark == null || mark == Mark.EMPTY) {
            return false;
        }
        int row = move.getRow();
        int col = move.getCol();
        if (!isCellEmpty(row, col)) {
            return false;
        }
        cells[row][col] = mark;
        return true;
    }

    /** Returns true when all cells are filled. */
    public boolean isFull() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (cells[row][col] == Mark.EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Returns the winning mark (X or O) if there is a winner, otherwise EMPTY.
     */
    public Mark getWinningMark() {
        int[][] line = getWinningLine();
        if (line == null) {
            return Mark.EMPTY;
        }
        return cells[line[0][0]][line[0][1]];
    }

    /**
     * Returns the winning line as 3 {row,col} pairs, or null if no winner.
     * Useful for UI highlighting.
     */
    public int[][] getWinningLine() {
        // Rows
        for (int r = 0; r < SIZE; r++) {
            if (isWinningTriple(cells[r][0], cells[r][1], cells[r][2])) {
                return new int[][]{{r, 0}, {r, 1}, {r, 2}};
            }
        }
        // Columns
        for (int c = 0; c < SIZE; c++) {
            if (isWinningTriple(cells[0][c], cells[1][c], cells[2][c])) {
                return new int[][]{{0, c}, {1, c}, {2, c}};
            }
        }
        // Diagonals
        if (isWinningTriple(cells[0][0], cells[1][1], cells[2][2])) {
            return new int[][]{{0, 0}, {1, 1}, {2, 2}};
        }
        if (isWinningTriple(cells[0][2], cells[1][1], cells[2][0])) {
            return new int[][]{{0, 2}, {1, 1}, {2, 0}};
        }
        return null;
    }

    /** Returns a snapshot copy of the board (for UI rendering / testing). */
    public Mark[][] snapshot() {
        Mark[][] copy = new Mark[SIZE][SIZE];
        for (int row = 0; row < SIZE; row++) {
            copy[row] = Arrays.copyOf(cells[row], SIZE);
        }
        return copy;
    }

    private boolean isWinningTriple(Mark a, Mark b, Mark c) {
        return a != Mark.EMPTY && a == b && b == c;
    }

    private boolean isInside(int row, int col) {
        return row >= 0 && row < SIZE && col >= 0 && col < SIZE;
    }

    private void validatePosition(int row, int col) {
        if (!isInside(row, col)) {
            throw new IllegalArgumentException("Position out of bounds: row=" + row + ", col=" + col);
        }
    }
}
