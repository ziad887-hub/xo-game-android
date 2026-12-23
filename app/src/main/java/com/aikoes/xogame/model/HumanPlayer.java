package com.aikoes.xogame.model;

/**
 * Represents a human player. Moves come from UI interaction.
 */
public class HumanPlayer implements Player {
    private final String name;
    private final Mark mark;

    public HumanPlayer(String name, Mark mark) {
        if (mark == null || mark == Mark.EMPTY) {
            throw new IllegalArgumentException("HumanPlayer mark must be X or O");
        }
        this.name = (name == null || name.isBlank()) ? "Player " + mark.name() : name.trim();
        this.mark = mark;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public Mark getMark() {
        return mark;
    }

    @Override
    public boolean isAutomatic() {
        return false;
    }
}
