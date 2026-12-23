package com.aikoes.xogame;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.aikoes.xogame.model.Board;
import com.aikoes.xogame.model.ComputerPlayer;
import com.aikoes.xogame.model.Game;
import com.aikoes.xogame.model.GameStatus;
import com.aikoes.xogame.model.HumanPlayer;
import com.aikoes.xogame.model.Mark;
import com.aikoes.xogame.model.Move;
import com.aikoes.xogame.model.Player;

/**
 * Android UI for Tic-Tac-Toe.
 * Renders the board and forwards user actions to the reusable model (Game/Board/Player).
 * Contains no win-checking logic.
 */
public class MainActivity extends AppCompatActivity {

    private static final int MODE_TWO_PLAYERS = 0;
    private static final int MODE_VS_COMPUTER = 1;

    private final Button[][] cellButtons = new Button[Board.SIZE][Board.SIZE];
    private TextView statusText;
    private Spinner modeSpinner;
    private Game game;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        statusText = findViewById(R.id.statusText);
        modeSpinner = findViewById(R.id.modeSpinner);
        Button newGameButton = findViewById(R.id.newGameButton);

        setupModeSpinner();
        bindBoardButtons();

        newGameButton.setOnClickListener(v -> startNewGame());

        startNewGame();
    }

    private void setupModeSpinner() {
        String[] modes = new String[]{
                getString(R.string.mode_two_players),
                getString(R.string.mode_vs_computer)
        };
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, modes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        modeSpinner.setAdapter(adapter);
    }

    private void bindBoardButtons() {
        int[][] ids = {
                {R.id.cell00, R.id.cell01, R.id.cell02},
                {R.id.cell10, R.id.cell11, R.id.cell12},
                {R.id.cell20, R.id.cell21, R.id.cell22}
        };
        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                final int r = row;
                final int c = col;
                Button button = findViewById(ids[row][col]);
                button.setOnClickListener(v -> handleCellClick(r, c));
                cellButtons[row][col] = button;
            }
        }
    }

    /** Creates a new Game based on selected mode and refreshes the UI. */
    private void startNewGame() {
        Player playerX = new HumanPlayer("Player X", Mark.X);
        Player playerO = createOpponent();
        game = new Game(playerX, playerO);
        refreshBoard();
        updateStatus();
        maybeRunAutomaticMove();
    }

    private Player createOpponent() {
        if (modeSpinner.getSelectedItemPosition() == MODE_VS_COMPUTER) {
            return new ComputerPlayer("Computer", Mark.O);
        }
        return new HumanPlayer("Player O", Mark.O);
    }

    private void handleCellClick(int row, int col) {
        if (game.isGameOver() || game.getCurrentPlayer().isAutomatic()) {
            return;
        }
        boolean accepted = game.makeMove(row, col);
        if (!accepted) {
            return; // occupied/invalid cell: ignore safely
        }
        refreshBoard();
        updateStatus();

        if (!game.isGameOver() && game.getCurrentPlayer().isAutomatic()) {
            // Post so the human's mark is visible before the computer moves.
            statusText.post(this::maybeRunAutomaticMove);
        }
    }

    private void maybeRunAutomaticMove() {
        if (game.isGameOver() || !game.getCurrentPlayer().isAutomatic()) {
            return;
        }
        Move move = game.makeAutomaticMoveIfNeeded();
        if (move != null) {
            refreshBoard();
            updateStatus();
        }
    }

    /** Updates button labels from the model (single source of truth). */
    private void refreshBoard() {
        Board board = game.getBoard();
        int[][] winningLine = board.getWinningLine();

        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                Mark mark = board.getMark(row, col);
                Button button = cellButtons[row][col];
                button.setText(mark.symbol());
                button.setEnabled(!game.isGameOver() && mark == Mark.EMPTY);

                // Color X/O differently for a clearer, friendlier UI.
                if (mark == Mark.X) {
                    button.setTextColor(ContextCompat.getColor(this, R.color.x_color));
                } else if (mark == Mark.O) {
                    button.setTextColor(ContextCompat.getColor(this, R.color.o_color));
                } else {
                    button.setTextColor(ContextCompat.getColor(this, R.color.x_color));
                }

                boolean isWinningCell = isCellInWinningLine(row, col, winningLine);
                button.setBackgroundResource(isWinningCell ? R.drawable.bg_cell_win : R.drawable.bg_cell);
                // Ensure background drawable is used (Material tint can override it).
                button.setBackgroundTintList(null);
            }
        }
    }

    private boolean isCellInWinningLine(int row, int col, int[][] winningLine) {
        if (winningLine == null) {
            return false;
        }
        for (int[] cell : winningLine) {
            if (cell[0] == row && cell[1] == col) {
                return true;
            }
        }
        return false;
    }

    private void updateStatus() {
        statusText.setText(game.getStatusMessage());
        GameStatus status = game.getStatus();
        int colorRes;
        if (status == GameStatus.X_WON) {
            colorRes = R.color.x_color;
        } else if (status == GameStatus.O_WON) {
            colorRes = R.color.o_color;
        } else if (status == GameStatus.DRAW) {
            colorRes = R.color.draw_color;
        } else {
            // In progress: show current player's color.
            colorRes = (game.getCurrentPlayer().getMark() == Mark.X) ? R.color.x_color : R.color.o_color;
        }
        statusText.setTextColor(ContextCompat.getColor(this, colorRes));
    }
}
