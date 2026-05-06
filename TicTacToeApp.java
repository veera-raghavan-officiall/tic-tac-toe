import java.util.Scanner;

/**
 * TicTacToeApp UC3 - Accept User Slot Input
 * 
 * This class handles the interaction with the human player to 
 * receive a slot number selection for their move.
 * 
 * @author Developer
 * @version 1.0
 */
public class TicTacToeApp {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("--- Player Turn ---");
        
        // Key Requirement: Return the slot value
        int selectedSlot = getUserInput();
        
        System.out.println("You selected slot: " + selectedSlot);
    }

    /**
     * Key Concept: User Input Handling & Method Creation
     * Reads an integer from the console and returns it.
     * 
     * @return int The slot number entered by the user
     */
    public static int getUserInput() {
        // Key Requirement: Read integer input
        System.out.print("Enter a slot number (1-9) to place your mark: ");
        int slot = sc.nextInt();
        
        return slot;
    }
}