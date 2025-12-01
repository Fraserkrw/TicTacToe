import java.util.Scanner;

public class TicTacToe { 
    public static void main(String[] args) {
        Game();
        System.out.println("Thanks for playing!");
    }

    public static void Game() {
        String[][] grid = new String[3][3];
        int player = 1;
        int startingPlayer = player;
        boolean won = false;
        boolean spacesAvailable = true;
        int rounds = 1;
        int[] choice = new int[2];
        setEmptyGrid(grid);
        while (!won && spacesAvailable) {
            Scanner in = new Scanner(System.in);
            System.out.println("Round "+ rounds + ":");
            printGrid(grid);
            playerMessage(player);
            String playerChoice = in.nextLine();
            inputChoice(playerChoice, grid, player, in);
            won = win(grid);
            spacesAvailable = spacesAvailable(grid);
            if (won && spacesAvailable) {
                printGrid(grid);
                winnerMessage(player);
                System.out.println("Play Again? Y/N");
                playerChoice = in.nextLine();
                if (playerChoice.equals("Y")) {
                    rounds = 0;
                    player=startingPlayer*-1;
                    startingPlayer = player;
                    won = false;
                    spacesAvailable = true;
                    setEmptyGrid(grid);
                } else {
                    break;
                }
            } else if (!spacesAvailable) {
                printGrid(grid);
                System.out.println("Tie! Game over.");
                System.out.println("Play Again? Y/N");
                playerChoice = in.nextLine();
                if (playerChoice.equals("Y")) {
                    rounds = 0;
                    player=startingPlayer*-1;
                    startingPlayer = player;
                    won = false;
                    spacesAvailable = true;
                    setEmptyGrid(grid);
                } else {
                    break;
                }
            }
            player = -player;
            rounds++;
        }
    }

    public static void inputChoice (String a, String[][] grid, int player, Scanner in) {
        if (a.matches("\\d,\\d")) {
            validateNumSize(a, grid, player, in);
        } else {
            while (a.matches("\\d,\\d") == false) {
                System.out.print("Please enter a valid input (#,#).");
                a = in.nextLine();
            }
            validateNumSize(a, grid, player, in);
        }
    }

    public static void playerMessage(int player) {
        if (player == 1) {
            System.out.print("X, make your move (row, col): ");
        } else if (player == -1) {
            System.out.print("O, make your move (row, col): ");
        }
    }

    public static void playerMove(int player, String[][] grid, int r, int c, Scanner in) {
        if (player == 1) { 
            grid[r][c] = "X";
        } else {
            grid[r][c] = "O";
        }

    }

    public static void winnerMessage(int player) {
        if (player == 1) {
            System.out.println("Player X Won! Game over.");
        } else {
            System.out.println("Player O Won! Game over");
        }
    }

    public static boolean win (String[][] grid) {
        boolean won = false;
        for (int row = 0; row < grid.length; row++) {
            if (grid[row][0] == grid[row][1] && grid[row][1] == grid[row][2] && grid[row][0] != " ") {
                won = true;
            }
        }
        for (int col = 0; col < grid[0].length; col++) {
            if (grid[0][col] == grid[1][col] && grid[1][col] == grid[2][col] && grid[0][col] != " ") {
                won = true;
            }
        }
        if (grid[0][0] == grid[1][1] && grid[1][1] == grid [2][2] && grid[0][0] != " ") {
            won = true;
        } else if (grid[0][2] == grid[1][1] && grid[1][1] == grid [2][0] && grid[0][2] != " ") {
            won = true;
        }
        return won;
    }

    public static boolean spacesAvailable(String[][] grid) {
        boolean spaceAvailable = false;
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                if (grid[row][col] == " ") {
                    spaceAvailable = true;
                }
            }
        }
        return spaceAvailable;
    }

    public static void printGrid(String[][] grid) {
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                System.out.print ("["+grid[row][col]+"]");
            }
            System.out.println();
        }
    }

    public static void validateNumSize(String a, String[][] grid, int player, Scanner in) {
        String row = a.substring(0, 1);
        int r = Integer.parseInt(row);
        String column = a.substring(2,3);
        int c = Integer.parseInt(column);
        if (r < 0 || r > 2 || c < 0 || c > 2 || grid[r][c] != " ") {
            while (r < 0 || r > 2 || c < 0 || c > 2 || grid[r][c] != " ") {
                System.out.println("Please enter a valid input.");
                playerMessage(player);
                String input = in.nextLine();
                row = input.substring(0,1);
                r = Integer.parseInt(row);
                column = input.substring(2,3);
                c = Integer.parseInt(column);
            }
            playerMove(player, grid, r, c, in);
        } else {
            playerMove(player, grid, r, c, in);
        }
    }
    
    public static void setEmptyGrid(String[][] grid) {
         for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                grid[row][col] = " ";
            }
        }
    }
}