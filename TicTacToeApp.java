/**
 * TicTacToeApp UC10 - Detect Draw Condition
 * 
 * This class implements logic to check if the board is completely
 * filled, which signifies a draw if no winning condition is met.
 * 
 * @author Developer
 * @version 1.0
 */
public class TicTacToeApp {

    public static void main(String[] args) {
        // Sample full board state with no winner
        char[][] board = {
            {'X', 'O', 'X'},
            {'X', 'O', 'O'},
            {'O', 'X', 'X'}
        };

        // Flow: Board checked -> no empty cells -> draw declared
        if (isBoardFull(board)) {
            System.out.println("The board is full. It's a draw!");
        } else {
            System.out.println("Moves still available.");
        }
    }

    /**
     * Key Concept: Loop Traversal & Boolean Flags
     * Scans the 2D array for any remaining empty cells ('-').
     * 
     * @return boolean true if the board is full, false otherwise
     */
    public static boolean isBoardFull(char[][] board) {
        // Key Concept: Boolean Flags
        boolean full = true;

        // Key Concept: Loop Traversal (Nested Loops)
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                // Key Concept: Counting Logic (Checking for specific value)
                if (board[i][j] == '-') {
                    // If even one empty cell is found, it is not a draw
                    full = false;
                    break; 
                }
            }
        }
        return full;
    }
}