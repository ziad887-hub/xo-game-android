package com.aikoes.xogame.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Simple computer player that picks a random valid move.
 * Kept intentionally simple so the focus stays on OOP structure.
 */
public class ComputerPlayer implements Player {
    private final String name;
    private final Mark mark;
    private final Random random;

    public ComputerPlayer(String name, Mark mark) {
        this(name, mark, new Random());
    }

    public ComputerPlayer(String name, Mark mark, Random random) {
        if (mark == null || mark == Mark.EMPTY) {
            throw new IllegalArgumentException("ComputerPlayer mark must be X or O");
        }
        this.name = (name == null || name.isBlank()) ? "Computer (" + mark.name() + ")" : name.trim();
        this.mark = mark;
        this.random = random == null ? new Random() : random;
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
        return true;
    }

    /**
     * Chooses a random empty cell. Returns null if no moves are available.
     */
    public Move chooseMove(Board board) {
        List<Move> available = new ArrayList<>();
        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                if (board.isCellEmpty(row, col)) {
                    available.add(new Move(row, col));
                }
            }
        }
        if (available.isEmpty()) {
            return null;
        }
        return available.get(random.nextInt(available.size()));
    }
}
