package models;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import sudoku.model.exceptions.FillingBoardSudokuException;
import sudoku.model.models.SudokuBoard;
import sudoku.model.models.SudokuField;
import sudoku.model.solver.BacktrackingSudokuSolver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the integration between BacktrackingSudokuSolver and SudokuBoard.
 */
public class SudokuBoardSolverIntegrationTest {

    @Test
    @DisplayName("Verify that BacktrackingSudokuSolver solves an empty board into a valid Sudoku grid")
    void testSolverFillsBoardValidly() throws FillingBoardSudokuException {
        // Given a fresh SudokuBoard backed by BacktrackingSudokuSolver
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());

        // When solving the game
        board.solveGame();

        // Then the board must be completely filled (no zero values)
        for (int y = 0; y < SudokuBoard.BOARD_SIZE; y++) {
            for (int x = 0; x < SudokuBoard.BOARD_SIZE; x++) {
                SudokuField field = board.getField(x, y);
                assertNotNull(field, "Sudoku field at (" + x + ", " + y + ") should not be null");
                assertNotEquals(0, field.getValue(), "Sudoku field at (" + x + ", " + y + ") should be solved (non-zero)");
                assertTrue(field.getValue() >= 1 && field.getValue() <= 9, "Value must be between 1 and 9");
            }
        }

        // And the board state must pass all Sudoku row, column, and box uniqueness constraints
        assertTrue(board.isValidSudoku(), "The solved Sudoku board must be valid");
    }
}

