/**
 * TicTacToe
 * UC4 converts a user-entered slot number (1–9) into corresponding
 * row and column indices of a 2D array.
 */
public class TicTacToe {

    public static void main(String[] args) {
        int slot = 7; // example slot
        System.out.println("Row: " + getRowFromSlot(slot));
        System.out.println("Column: " + getColFromSlot(slot));
    }

    // Converts slot number into row index (0–2)
    static int getRowFromSlot(int slot) {
        return (slot - 1) / 3;  // integer division
    }

    // Converts slot number into column index (0–2)
    static int getColFromSlot(int slot) {
        return (slot - 1) % 3;  // modulo operation
    }
}