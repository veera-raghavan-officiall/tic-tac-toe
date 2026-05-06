/**
 * TicTacToeApp UC9 - Check Winning Condition
 * 
 * This class implements the logic to determine if the current player
 * has achieved three in a row horizontally, vertically, or diagonally.
 * 
 * @author Developer
 * @version 1.0
 */
public class TicTacToeApp {

    public static void main(String[] args) {
        // Sample winning board state
        char[][] board = {
            {'X', 'X', 'X'},
            {'-', 'O', '-'},
            {'O', '-', '-'}
        };

        // Flow: After each move -> rows, columns, diagonals checked
        if (isWinner(board, 'X')) {
            System.out.println("Player X has won!");
        } else {
            System.out.println("No winner detected yet.");
        }
    }

    /**
     * Key Concept: Pattern Matching & Loop-Based Checks
     * Evaluates the board for any winning patterns for the given symbol.
     */
    public static boolean isWinner(char[][] board, char sym) {
        // 1. Key Concept: Loop-Based Checks (Rows and Columns)
        for (int i = 0; i < 3; i++) {
            // Check Rows
            if (board[i][0] == sym && board[i][1] == sym && board[i][2] == sym) {
                return true;
            }
            // Check Columns
            if (board[0][i] == sym && board[1][i] == sym && board[2][i] == sym) {
                return true;
            }
        }

        // 2. Key Concept: Logical Conditions (Diagonals)
        // Left-to-Right Diagonal
        if (board[0][0] == sym && board[1][1] == sym && board[2][2] == sym) {
            return true;
        }
        // Right-to-Left Diagonal
        if (board[0][2] == sym && board[1][1] == sym && board[2][0] == sym) {
            return true;
        }

        return false;
    }
}