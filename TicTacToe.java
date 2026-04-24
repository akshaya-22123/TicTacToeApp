/**
 * TicTacToe
 * UC5 validates whether a move is inside the board boundaries
 * and whether the selected cell is empty.
 */
public class TicTacToe {

    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };

    public static void main(String[] args) {
        // Example test: row=1, col=1
        System.out.println(isValidMove(1, 1)); // should return true initially
    }

    // Checks if the given row and column are within bounds and if the cell is empty
    static boolean isValidMove(int row, int col) {
        // Check boundaries
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }
        // Check if cell is empty
        return board[row][col] == '-';
    }
}