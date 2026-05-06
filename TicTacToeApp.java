import java.util.Random;

/**
 * TicTacToeApp UC7 - Computer Makes a Random Move (Easy Level)
 * 
 * This class automates the computer's turn by generating random 
 * slots until a valid move is found.
 * 
 * @author Developer
 * @version 1.0
 */
public class TicTacToeApp {

    public static void main(String[] args) {
        // Sample board state
        char[][] board = {
            {'X', '-', '-'},
            {'-', 'O', '-'},
            {'-', '-', '-'}
        };
        char computerSymbol = 'O';

        System.out.println("Computer is thinking...");
        
        // Flow: Computer turn -> random slot generated -> converted -> validated -> placed
        computerMove(board, computerSymbol);
        
        // Display result (reusing UC1 logic)
        displayBoard(board);
    }

    /**
     * Key Concept: Logic Reuse & Loop Until Valid
     * Manages the computer's turn logic.
     */
    public static void computerMove(char[][] board, char symbol) {
        Random rand = new Random();
        boolean placed = false;

        // Key Concept: Loop Until Valid
        while (!placed) {
            // Key Requirement: Generate slot 1–9
            int slot = rand.nextInt(9) + 1; 

            // Key Concept: Logic Reuse (Calling UC4 Utility Methods)
            int row = getRow(slot);
            int col = getColumn(slot);

            // Key Requirement: Ensure move validity (Calling UC5 Method)
            if (isValidMove(board, row, col)) {
                // Logic Reuse (Calling UC6 Method)
                placeMove(board, row, col, symbol);
                System.out.println("Computer placed '" + symbol + "' in slot " + slot);
                placed = true;
            }
        }
    }

    // --- Reused Utility Methods from UC4, UC5, and UC6 ---

    public static int getRow(int slot) { return (slot - 1) / 3; }
    
    public static int getColumn(int slot) { return (slot - 1) % 3; }

    public static boolean isValidMove(char[][] board, int row, int col) {
        return board[row][col] == '-';
    }

    public static void placeMove(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    public static void displayBoard(char[][] board) {
        for (char[] row : board) {
            for (char cell : row) System.out.print(cell + " ");
            System.out.println();
        }
    }
}