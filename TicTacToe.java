import java.util.Scanner;

/**
 * TicTacToe
 * Covers UC1–UC6:
 * UC1: Initialize and print board
 * UC2: Toss and assign symbols
 * UC3: Read user slot input
 * UC4: Map slot to row/column
 * UC5: Validate move
 * UC6: Place move on board
 */
public class TicTacToe {

    static char[][] board = new char[3][3];
    static char humanSymbol, computerSymbol;

    public static void main(String[] args) {
        initializeBoard();
        printBoard();

        assignSymbols();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a slot number (1–9): ");
        int slot = scanner.nextInt();

        int[] position = mapSlotToPosition(slot);
        if (validateMove(position[0], position[1])) {
            placeMove(position[0], position[1], humanSymbol);
        } else {
            System.out.println("Invalid move! Try again.");
        }

        printBoard();
    }

    // UC1: Initialize board
    static void initializeBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = '-';
            }
        }
    }

    // UC1: Print board
    static void printBoard() {
        System.out.println("-------------");
        for (int row = 0; row < 3; row++) {
            System.out.print("| ");
            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col] + " | ");
            }
            System.out.println();
            System.out.println("-------------");
        }
    }

    // UC2: Toss and assign symbols
    static void assignSymbols() {
        if (Math.random() < 0.5) {
            humanSymbol = 'X';
            computerSymbol = 'O';
            System.out.println("Human plays as X, Computer as O.");
        } else {
            humanSymbol = 'O';
            computerSymbol = 'X';
            System.out.println("Human plays as O, Computer as X.");
        }
    }

    // UC4: Map slot number (1–9) to row/col
    static int[] mapSlotToPosition(int slot) {
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        return new int[]{row, col};
    }

    // UC5: Validate move
    static boolean validateMove(int row, int col) {
        if (row < 0 || row >= 3 || col < 0 || col >= 3) {
            return false;
        }
        return board[row][col] == '-';
    }

    // UC6: Place move
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
}