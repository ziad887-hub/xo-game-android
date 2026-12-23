package com.aikoes.xogame.model;

/**
 * Immutable value object representing a move position on the board.
 */
public final class Move {
    private final int row;
    private final int col;

    public Move(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    @Override
    public String toString() {
        return "Move[row=" + row + ", col=" + col + "]";
    }
}
