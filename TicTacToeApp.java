import java.util.Random;

/**
 * TicTacToeApp UC2 - Toss to Decide First Player
 * 
 * This class handles the random selection of which player goes first
 * and assigns symbols ('X' or 'O') based on the result.
 * 
 * @author Developer
 * @version 1.0
 */
public class TicTacToeApp {

    // Game State Variables
    private static char playerSymbol;
    private static char computerSymbol;
    private static String currentPlayer;

    public static void main(String[] args) {
        
        System.out.println("--- Welcome to Tic-Tac-Toe ---");
        
        // Key Requirement: Randomly decide who starts
        performToss();

        // Key Requirement: Store current player information
        System.out.println("The toss result: " + currentPlayer + " starts first.");
        System.out.println("Player Symbol: " + playerSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
    }

    /**
     * Uses Random Number Generation and Conditional Logic to determine
     * the starting player and assign symbols (X or O).
     */
    private static void performToss() {
        Random random = new Random();
        
        // Key Concept: Random Number Generation (0 or 1)
        int toss = random.nextInt(2);

        // Key Requirement: Assign symbols accordingly
        if (toss == 0) {
            // Case: Human Player wins the toss
            currentPlayer = "User";
            playerSymbol = 'X';
            computerSymbol = 'O';
        } else {
            // Case: Computer wins the toss
            currentPlayer = "Computer";
            computerSymbol = 'X';
            playerSymbol = 'O';
        }
    }
}