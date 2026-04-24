import java.util.Random;
import java.util.Scanner;

public class TicTacToe {
    // Shared game state
    static char[][] board = new char[3][3];
    static char humanSymbol, computerSymbol;
    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    public static void main(String[] args) {
        initializeBoard();
        assignSymbols();
        printBoard();

        Scanner scanner = new Scanner(System.in);

        // Continuous loop until win or draw
        while (!gameOver) {
            if (isHumanTurn) {
                System.out.print("Enter a slot number (1–9): ");
                int slot = scanner.nextInt();
                int[] pos = mapSlotToPosition(slot);

                if (validateMove(pos[0], pos[1])) {
                    placeMove(pos[0], pos[1], humanSymbol);
                    isHumanTurn = false;
                } else {
                    System.out.println("Invalid move! Try again.");
                    continue; // retry same turn
                }
            } else {
                computerMove();
                isHumanTurn = true;
            }

            printBoard();

            // UC9: Check winning condition
            if (hasWon(humanSymbol)) {
                System.out.println("Human wins!");
                gameOver = true;
            } else if (hasWon(computerSymbol)) {
                System.out.println("Computer wins!");
                gameOver = true;
            } else if (isDraw()) { // UC10: Detect draw
                System.out.println("It's a draw!");
                gameOver = true;
            }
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

    // UC9: Check winning condition
    static boolean hasWon(char symbol) {
        // Rows
        for (int row = 0; row < 3; row++) {
            if (board[row][0] == symbol && board[row][1] == symbol && board[row][2] == symbol) {
                return true;
            }
        }
        // Columns
        for (int col = 0; col < 3; col++) {
            if (board[0][col] == symbol && board[1][col] == symbol && board[2][col] == symbol) {
                return true;
            }
        }
        // Diagonals
        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) {
            return true;
        }
        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol) {
            return true;
        }
        return false;
    }

    // UC10: Detect draw condition
    static boolean isDraw() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (board[row][col] == '-') {
                    return false; // still empty cells
                }
            }
        }
        return true; // no empty cells → draw
    }
}