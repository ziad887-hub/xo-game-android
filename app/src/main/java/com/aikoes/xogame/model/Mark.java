package com.aikoes.xogame.model;

/**
 * Represents the value of a cell on the Tic-Tac-Toe board.
 */
public enum Mark {
    X,
    O,
    EMPTY;

    /**
     * Returns the symbol to display in the UI.
     */
    public String symbol() {
        return this == EMPTY ? "" : name();
    }

    /**
     * Returns the opposite player mark.
     *
     * @return O if this is X, X if this is O
     * @throws IllegalStateException if called on EMPTY
     */
    public Mark other() {
        return switch (this) {
            case X -> O;
            case O -> X;
            case EMPTY -> throw new IllegalStateException("EMPTY has no opposite mark");
        };
    }
}
