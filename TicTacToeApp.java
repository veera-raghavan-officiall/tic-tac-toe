/**
 * TicTacToeApp UC5 - Validate User Move
 * 
 * This class implements validation logic to ensure that a move is 
 * within the 3x3 grid boundaries and the selected cell is empty.
 * 
 * @author Developer
 * @version 1.0
 */
public class TicTacToeApp {

    public static void main(String[] args) {
        // Sample 3x3 board from UC1
        char[][] board = {
            {'-', 'X', '-'},
            {'-', '-', '-'},
            {'-', '-', 'O'}
        };

        int testRow = 0;
        int testCol = 1;

        // Key Requirement: Row and column received -> validation performed
        if (isValidMove(board, testRow, testCol)) {
            System.out.println("Move accepted!");
        } else {
            System.out.println("Move rejected: Invalid index or cell already occupied.");
        }
    }

    /**
     * Key Concept: Defensive Programming & Boundary Checking
     * Validates if the move is legal.
     * 
     * @return boolean true if move is accepted, false if rejected
     */
    public static boolean isValidMove(char[][] board, int row, int col) {
        
        // Key Requirement: Row and column must be 0–2
        // Key Concept: Boundary Checking
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        // Key Requirement: Cell must be empty (marked with '-')
        // Key Concept: Conditional Logic
        if (board[row][col] != '-') {
            return false;
        }

        return true;
    }
}