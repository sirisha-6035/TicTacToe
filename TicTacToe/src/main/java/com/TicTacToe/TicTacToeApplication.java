package com.TicTacToe;

import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class TicTacToeApplication implements CommandLineRunner {

    public static void main(String[] args) {

        SpringApplication.run(TicTacToeApplication.class, args);
    }

    @Override
    public void run(String... args) {

        Scanner sc = new Scanner(System.in);

        char[][] board = new char[3][3];

        String player1, player2;

        System.out.println("===== TIC TAC TOE GAME =====");

        System.out.print("Enter Player 1 Name: ");
        player1 = sc.nextLine();

        System.out.print("Enter Player 2 Name: ");
        player2 = sc.nextLine();

        boolean playAgain = true;

        while (playAgain) {

            // Initialize Board
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    board[i][j] = ' ';
                }
            }

            char symbol = 'X';

            // Game starts
            while (true) {

                // Display Board
                System.out.println("\n-------------");

                for (int i = 0; i < 3; i++) {

                    System.out.print("| ");

                    for (int j = 0; j < 3; j++) {

                        System.out.print(board[i][j] + " | ");
                    }

                    System.out.println("\n-------------");
                }

                String currentPlayer =
                    (symbol == 'X') ? player1 : player2;

                System.out.println(currentPlayer +
                    "'s Turn (" + symbol + ")");

                System.out.print("Enter Row (1-3): ");
                int row = sc.nextInt();

                System.out.print("Enter Column (1-3): ");
                int col = sc.nextInt();

                // Validate position
                if (row < 1 || row > 3 ||
                    col < 1 || col > 3) {

                    System.out.println("Invalid Position! Try Again.");
                    continue;
                }

                row--;
                col--;

                // Check occupied position
                if (board[row][col] != ' ') {

                    System.out.println("Position Already Occupied!");
                    continue;
                }

                // Insert X or O
                board[row][col] = symbol;

                boolean win = false;

                // Check Rows
                for (int i = 0; i < 3; i++) {

                    if (board[i][0] == symbol &&
                        board[i][1] == symbol &&
                        board[i][2] == symbol) {

                        win = true;
                        break;
                    }
                }

                // Check Columns
                for (int j = 0; j < 3; j++) {

                    if (board[0][j] == symbol &&
                        board[1][j] == symbol &&
                        board[2][j] == symbol) {

                        win = true;
                        break;
                    }
                }

                // Check Diagonals
                if (board[0][0] == symbol &&
                    board[1][1] == symbol &&
                    board[2][2] == symbol) {

                    win = true;
                }

                if (board[0][2] == symbol &&
                    board[1][1] == symbol &&
                    board[2][0] == symbol) {

                    win = true;
                }

                // Display final board if game ends
                if (win) {

                    System.out.println("\nFinal Board:");

                    for (int i = 0; i < 3; i++) {

                        for (int j = 0; j < 3; j++) {
                            System.out.print(board[i][j] + " | ");
                        }

                        System.out.println();
                    }

                    System.out.println(currentPlayer + " Wins!");
                    break;
                }

                // Check Draw
                boolean draw = true;

                for (int i = 0; i < 3; i++) {

                    for (int j = 0; j < 3; j++) {

                        if (board[i][j] == ' ') {
                            draw = false;
                        }
                    }
                }

                if (draw) {

                    System.out.println("Match Draw!");
                    break;
                }

                // Switch Player
                if (symbol == 'X') {
                    symbol = 'O';
                } else {
                    symbol = 'X';
                }
            }

            System.out.println("\n1. Play Again");
            System.out.println("2. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            if (choice != 1) {
                playAgain = false;
            }
        }

        System.out.println("Thank You For Playing Tic Tac Toe!");
    }
}
