/**
 * TicTacToeApp UC1 - Display Empty Board
 * 
 * This class initializes a 3x3 character array representing the game board,
 * populates it with '-' symbols, and prints it to the console.
 * 
 * @author Developer
 * @version 1.0
 */
public class TicTacToeApp {

    public static void main(String[] args) {
        // Key Requirement: Create a 3x3 character array
        char[][] board = new char[3][3];

        // Key Requirement: Initialize all cells with '-'
        initializeBoard(board);

        // Key Requirement: Print the board clearly
        displayBoard(board);
    }

    /**
     * Fills the 2D array with hyphens to represent an empty state.
     */
    private static void initializeBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    /**
     * Iterates through the 2D array and prints the board with spacing.
     */
    private static void displayBoard(char[][] board) {
        System.out.println("--- Tic-Tac-Toe Board ---");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                // Print each cell followed by a space for clarity
                System.out.print(board[i][j] + " ");
            }
            // New line after each row
            System.out.println();
        }
    }
}