package com.aikoes.xogame.model;

/**
 * Abstraction for a Tic-Tac-Toe player.
 * Allows the game to work with different player types (human, computer).
 */
public interface Player {
    String getName();
    Mark getMark();

    /**
     * Whether this player provides moves automatically (no UI click needed).
     */
    boolean isAutomatic();
}
