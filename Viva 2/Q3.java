import java.util.Scanner;

public class Q3Minesweeper {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and cols: ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        sc.nextLine(); // consume the leftover newline

        //Validate the order if rows and dimensions each from 1 - 10
        if (rows < 1 || rows > 10 || cols < 1 || cols > 10) {
            System.out.println("Invalid dimensions.");
            return;
        }

        //User enter map
        System.out.println("Enter map:");
        char[][] map = new char[rows][cols];  //define map as 2D array
        boolean valid = true;
        for (int i = 0; i < rows; i++) {
            String row = sc.nextLine();
            if (isValidRow(row, cols)) {   //check validity of map entered
                map[i] = row.toCharArray();  //convert and store map for each row from string to char
            } else {
                valid = false;
            }
        }
        if (!valid) {
            System.out.println("Invalid map.");
            return;  //end the method
        }

        char[][] board = buildBoard(map, rows, cols);
        System.out.println("Board:");
        displayBoard(board, rows, cols);  //print board

        int mines = countMines(map, rows, cols);
        if (mines == 0) {
            System.out.println("No mines found.");
            return;  //end method
        }

        System.out.println("Total mines: " + mines);
        System.out.println("Safe cells with no adjacent mines: "
                + countZeroCells(board, rows, cols));

        if (mines == rows * cols) {
            System.out.println("Every cell is a mine.");
        } else {
            displayMostDangerous(board, rows, cols);
        }
    }

    //Method to check map validity
    public static boolean isValidRow(String row, int cols) {
        if (row.length() != cols) {    //check if length of map typed match rows and columns entered
            return false;
        }
        for (int i = 0; i < cols; i++) {  //check characters one by one
            if (row.charAt(i) != '*' && row.charAt(i) != '.') {
                return false;
            }
        }
        return true;
    }

    //Method to count mines around each cells
    public static int countAdjacent(char[][] map, int rows, int cols, int r, int c) {
        int count = 0;
        for (int i = r - 1; i <= r + 1; i++) {
            for (int j = c - 1; j <= c + 1; j++) {
                boolean inside = i >= 0 && i < rows && j >= 0 && j < cols;  //check if i and j are within the grid
                boolean self = (i == r && j == c);  //checkif it is centre cell or it's neighbour
                if (inside && !self && map[i][j] == '*') {
                    count++;
                }
            }
        }
        return count;
    }

    //Method to transvert map to board
    public static char[][] buildBoard(char[][] map, int rows, int cols) {
        char[][] board = new char[rows][cols];  //declare board as 2D array
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (map[i][j] == '*') {
                    board[i][j] = '*';  //a mine stay as *
                } else {
                    board[i][j] = (char) ('0' + countAdjacent(map, rows, cols, i, j));  //cell stores number of mines around it
                }
            }
        }
        return board;
    }

    //Method to print board
    public static void displayBoard(char[][] board, int rows, int cols) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (j > 0) {
                    System.out.print(" ");
                }
                System.out.print(board[i][j]);
            }
            System.out.println();  //move on to next row
        }
    }

    //Method to calculate number of mines in a map
    public static int countMines(char[][] map, int rows, int cols) {
        int count = 0;  //initialize count
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (map[i][j] == '*') {
                    count++;
                }
            }
        }
        return count;
    }

    //Method to calculate safe cell in a board
    public static int countZeroCells(char[][] board, int rows, int cols) {
        int count = 0;  //initialize count
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (board[i][j] == '0') {
                    count++;
                }
            }
        }
        return count;
    }

    // Method that only called when at least one safe cell exists
    public static void displayMostDangerous(char[][] board, int rows, int cols) {
        int max = -1;
        int maxRow = 0;
        int maxCol = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (board[i][j] != '*' && board[i][j] - '0' > max) {  //ensure it is safe cell and compare its number with max
                    max = board[i][j] - '0';  //turn max from digit character to integer
                    maxRow = i;
                    maxCol = j;
                }
            }
        } 
        System.out.println("Most dangerous safe cell: row " + (maxRow + 1)
                + ", column " + (maxCol + 1) + " (" + max + " adjacent mine(s))");
    }
}
