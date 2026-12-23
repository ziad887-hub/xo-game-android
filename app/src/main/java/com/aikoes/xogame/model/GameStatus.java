package com.aikoes.xogame.model;

/**
 * Represents the current state of a Tic-Tac-Toe game.
 */
public enum GameStatus {
    IN_PROGRESS,
    X_WON,
    O_WON,
    DRAW;

    public boolean isGameOver() {
        return this != IN_PROGRESS;
    }
}
