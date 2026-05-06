/**
 * TicTacToeApp UC6 - Place Move on Board
 * 
 * This class handles updating the game board state by placing the 
 * current player's symbol in the specified row and column.
 * 
 * @author Developer
 * @version 1.0
 */
public class TicTacToeApp {

    public static void main(String[] args) {
        // Initial empty board from UC1
        char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
        };

        // Simulated move data from UC4 and UC2
        int targetRow = 1;
        int targetCol = 1;
        char symbol = 'X';

        System.out.println("Placing '" + symbol + "' at [" + targetRow + "][" + targetCol + "]...");

        // Key Requirement: Update board correctly
        placeMove(board, targetRow, targetCol, symbol);

        // Verify update
        System.out.println("Board Updated: Cell [1][1] is now " + board[1][1]);
    }

    /**
     * Key Concept: State Update & Array Indexing
     * Updates the 2D array with the given symbol.
     * 
     * @param board The 3x3 game board
     * @param row The row index (0-2)
     * @param col The column index (0-2)
     * @param symbol The player's symbol ('X' or 'O')
     */
    public static void placeMove(char[][] board, int row, int col, char symbol) {
        // Key Concept: Array Indexing
        // Directly modifies the state of the board object
        board[row][col] = symbol;
    }
}