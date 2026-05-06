/**
 * TicTacToeApp UC4 - Convert Slot Number to Board Index
 * 
 * This class provides mathematical mapping to convert a user-friendly
 * slot number (1-9) into zero-based row and column indices.
 * 
 * @author Developer
 * @version 1.0
 */
public class TicTacToeApp {

    public static void main(String[] args) {
        int slot = 5; // Example user input from UC3
        
        System.out.println("User selected slot: " + slot);
        
        // Key Requirement: Convert slot (1-9) to valid indices
        int row = getRow(slot);
        int col = getColumn(slot);
        
        System.out.println("Mapped to Board Index: [" + row + "][" + col + "]");
    }

    /**
     * Key Concept: Mathematical Mapping & Division
     * Calculates the row index using zero-based indexing.
     */
    public static int getRow(int slot) {
        // (slot - 1) converts 1-9 to 0-8 range
        return (slot - 1) / 3;
    }

    /**
     * Key Concept: Division and Modulo
     * Calculates the column index using the remainder.
     */
    public static int getColumn(int slot) {
        // (slot - 1) converts 1-9 to 0-8 range
        return (slot - 1) % 3;
    }
}