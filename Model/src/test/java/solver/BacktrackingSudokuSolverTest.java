package solver;

import org.junit.jupiter.api.Test;
import sudoku.model.exceptions.FillingBoardSudokuException;
import sudoku.model.models.SudokuBoard;
import sudoku.model.solver.BacktrackingSudokuSolver;

import static org.junit.jupiter.api.Assertions.assertThrows;

class BacktrackingSudokuSolverTest {

    @Test
    public void testInvalidSudokuExceptionForImpossibleBoard(){
        BacktrackingSudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board = new SudokuBoard(solver);
        int[][] impossibleToSolve =
                {
                        {1, 2, 3, 0, 0, 0, 0, 0, 0},
                        {4, 5, 6, 0, 0, 0, 0, 0, 0},
                        {7, 8, 0, 0, 0, 0, 0, 0, 9},
                        {0, 0, 0, 0, 0, 0, 0, 0, 0},
                        {0, 0, 0, 0, 0, 0, 0, 0, 0},
                        {0, 0, 0, 0, 0, 0, 0, 0, 0},
                        {0, 0, 0, 0, 0, 0, 0, 0, 0},
                        {0, 0, 0, 0, 0, 0, 0, 6, 0},
                        {0, 0, 9, 0, 0, 0, 0, 2, 0}
                };

        for (int y = 0; y < impossibleToSolve.length; y++) {
            for (int x = 0; x < impossibleToSolve[y].length; x++) {
                board.setField(x, y, impossibleToSolve[y][x]);
            }
        }
        assertThrows(FillingBoardSudokuException.class, () -> solver.solve(board));
    }

}