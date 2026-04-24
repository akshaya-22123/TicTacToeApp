import java.util.Random;
import java.util.Scanner;

public class TicTacToe {
    static char[][] board = new char[3][3];
    static char humanSymbol, computerSymbol;

    public static void main(String[] args) {
        initializeBoard();
        assignSymbols();
        printBoard();

        Scanner scanner = new Scanner(System.in);

        // Simple loop until board is full (no win-check yet)
        for (int turn = 0; turn < 9; turn++) {
            if (turn % 2 == 0) { // Human turn
                System.out.print("Enter a slot number (1–9): ");
                int slot = scanner.nextInt();
                int[] pos = mapSlotToPosition(slot);

                if (validateMove(pos[0], pos[1])) {
                    placeMove(pos[0], pos[1], humanSymbol);
                } else {
                    System.out.println("Invalid move! Try again.");
                    turn--; // retry same turn
                }
            } else { // Computer turn
                computerMove();
            }
            printBoard();
        }
        scanner.close();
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

    // UC7: Computer makes random valid move
    static void computerMove() {
        Random rand = new Random();
        int slot, row, col;

        while (true) {
            slot = rand.nextInt(9) + 1; // 1–9
            int[] pos = mapSlotToPosition(slot);
            row = pos[0];
            col = pos[1];

            if (validateMove(row, col)) {
                placeMove(row, col, computerSymbol);
                System.out.println("Computer placed at slot " + slot);
                break;
            }
        }
    }
}