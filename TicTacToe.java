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
            } else if (isBoardFull()) {
                System.out.println("It's a draw!");
                gameOver = true;
            }
        }
        scanner.close();
    }

    // UC1: Initialize board
    static void initializeBoard() {
        for (int row = 0; row < 3; row++) {