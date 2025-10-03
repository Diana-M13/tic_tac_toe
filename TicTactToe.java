package tic_tac_toe;
import java.util.Random;
import java.util.Scanner;

/*
Tic-Tac-Toe game:
- Task: Track player moves, update the board, and switch turns.
- Players: Human ('X') vs AI ('O').
*/

public class TicTactToe {

    // 3x3 game board
    static char[][] gameBoard = new char[3][3];

    // Flag to check if the game has ended
    static boolean isGameEnded = false;

    // Initialize the game board with empty cells '_'
    static void initializeGameBoard() {
        System.out.println("Tic-Tac-Toe gameboard");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                gameBoard[i][j] = '_'; // empty cell
            }
        }
    }


    // Print the current state of the game board
    static void printGameBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(" " + gameBoard[i][j] + "  "); // display cell
            }
            System.out.println(); // new row
        }
    }


    // Highlight the winning combination on the board and announce the winner
    static public void changeGameBoard(int a, int b, int c, int d, int e, int f) {
        System.out.printf("The %s player won 🎉🎉🎉%n", gameBoard[a][b]);
        gameBoard[a][b] = '$'; // mark winning cells
        gameBoard[c][d] = '$';
        gameBoard[e][f] = '$';
        printGameBoard(); // print final board
        isGameEnded = true; // end game
    }


    // Check if the current player has won
    static void winner(char player) {
        // Check all rows and columns
        for (int i = 0; i < 3; i++) {
            if ((gameBoard[i][0] == player && gameBoard[i][1] == player && gameBoard[i][2] == player)) {
                changeGameBoard(i, 0, i, 1, i, 2); // row win
                return;
            }
            if ((gameBoard[0][i] == player && gameBoard[1][i] == player && gameBoard[2][i] == player)) {
                changeGameBoard(0, i, 1, i, 2, i); // column win
                return;
            }
        }

        // Check diagonals
        if (gameBoard[0][0] == player && gameBoard[1][1] == player && gameBoard[2][2] == player) {
            changeGameBoard(0, 0, 1, 1, 2, 2); // diagonal win
        } else if (gameBoard[0][2] == player && gameBoard[1][1] == player && gameBoard[2][0] == player) {
            changeGameBoard(0, 2, 1, 1, 2, 0); // other diagonal win
        }
    }

    // Get a valid input from the user (1-3), convert to index (0-2)
    static int getValidInput(Scanner scanner) {
        int value;
        while (true) {
            value = scanner.nextInt() - 1; // adjust to 0-based index
            if (value >= 0 && value < 3) break; // valid input
            System.out.println("Please choose a number between 1 and 3 ");
        }
        return value;
    }

    // Main game loop
    public static void main(String[] args) {
        initializeGameBoard(); // setup board
        printGameBoard();      // print initial empty board

        char humanPlayer = 'X'; // human symbol
        char AIplayer = 'O';    // AI symbol
        char currentPlayer = humanPlayer; // start with human

        Scanner scanner = new Scanner(System.in);
        Random randomCell = new Random();

        // Game loop continues until game ends
        while (!isGameEnded) {
            int row, column;

            if (currentPlayer == AIplayer) {
                // AI randomly chooses an empty cell
                do {
                    row = randomCell.nextInt(3);
                    column = randomCell.nextInt(3);
                } while (gameBoard[row][column] != '_');
                System.out.println("AI places " + AIplayer + " at (" + (row + 1) + " and " + (column + 1) + ")");
            } else {
                // Human input
                System.out.print("Your turn " + humanPlayer + " - Enter numbers (1-3)\nRow - ");
                row = getValidInput(scanner);

                System.out.print("Column - ");
                column = getValidInput(scanner);
            }

            // Check if chosen cell is empty
            if (gameBoard[row][column] == '_') {
                gameBoard[row][column] = currentPlayer; // place symbol
                winner(currentPlayer);                  // check win
                // Switch player for next turn
                currentPlayer = (currentPlayer == AIplayer) ? humanPlayer : AIplayer;
            } else {
                System.out.println("Cell is already taken!"); // invalid move
            }
        }
    }
}
