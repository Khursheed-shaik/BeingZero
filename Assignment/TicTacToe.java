import java.util.Scanner;

public class TicTacToe{

    static char[][] grid = new char[3][3];
    static char turn = 'X';
    static String p1, p2;
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("         TIC TAC TOE GAME        ");
        System.out.println("=================================");

        System.out.print("Enter Player 1 name (X): ");
        p1 = input.nextLine();
        System.out.print("Enter Player 2 name (O): ");
        p2 = input.nextLine();

        showInstructions();

        boolean repeat;

        do {
            setupBoard();
            startMatch();

            System.out.print("Play again? (yes/no): ");
            repeat = input.next().equalsIgnoreCase("yes");
            input.nextLine();
        } while (repeat);

        System.out.println("Game Over. Thank you!");
    }

    // Show game rules
    static void showInstructions() {
        System.out.println("\nRules:");
        System.out.println("1. Board size is 3x3");
        System.out.println("2. " + p1 + " = X, " + p2 + " = O");
        System.out.println("3. Enter row and column (0 to 2)");
        System.out.println("Example: 0 1\n");
    }

    // Initialize board
    static void setupBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j] = '-';
            }
        }
        turn = 'X';
    }

    // Main game
    static void startMatch() {
        int totalMoves = 0;
        boolean finished = false;

        do {
            displayGrid();
            String currentName = (turn == 'X') ? p1 : p2;
            System.out.println(currentName + "'s turn (" + turn + ")");

            int r, c;

            while (true) {
                System.out.print("Enter row & column: ");
                r = input.nextInt();
                c = input.nextInt();

                if (isFreeCell(r, c)) {
                    grid[r][c] = turn;
                    break;
                } else {
                    System.out.println("Invalid position, try again!");
                }
            }

            totalMoves++;

            if (hasWon(turn)) {
                displayGrid();
                System.out.println(currentName + " is the winner!");
                finished = true;
            } else if (totalMoves == 9) {
                displayGrid();
                System.out.println("Match Draw!");
                finished = true;
            } else {
                turn = (turn == 'X') ? 'O' : 'X';
            }

        } while (!finished);
    }

    // Print board with indexes
    static void displayGrid() {
        System.out.println("\n   0   1   2");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print(" " + grid[i][j] + " ");
                if (j < 2) System.out.print("|");
            }
            System.out.println();
            if (i < 2) System.out.println("  ---+---+---");
        }
        System.out.println();
    }

    // Check valid move
    static boolean isFreeCell(int r, int c) {
        if (r < 0 || r > 2 || c < 0 || c > 2)
            return false;
        return grid[r][c] == '-';
    }

    // Check winner
    static boolean hasWon(char symbol) {

        for (int i = 0; i < 3; i++) {
            if (grid[i][0] == symbol && grid[i][1] == symbol && grid[i][2] == symbol)
                return true;
        }

        for (int j = 0; j < 3; j++) {
            if (grid[0][j] == symbol && grid[1][j] == symbol && grid[2][j] == symbol)
                return true;
        }

        if (grid[0][0] == symbol && grid[1][1] == symbol && grid[2][2] == symbol)
            return true;

        if (grid[0][2] == symbol && grid[1][1] == symbol && grid[2][0] == symbol)
            return true;

        return false;
    }
}
