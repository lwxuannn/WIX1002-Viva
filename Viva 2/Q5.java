//Q5 Cinema Seat Booking
import java.util.Scanner;

public class Q5CINEMA {

    // Main: set up the hall, then keep reading commands until EXIT
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        // 5 rows (A-E) x 8 seats
        //'.' = free, 'X' = booked
        char[][] hall = new char[5][8];
        for (int r = 0; r < hall.length; r++)
        {
            for (int c = 0; c < hall[r].length; c++) 
            {
                hall[r][c] = '.';
            }
        }

        double revenue = 0;
        boolean running = true;

        while (running) 
        {
            System.out.print("> ");
            if (!sc.hasNextLine())
            {
                break; // no more input
            }
            String line = sc.nextLine().trim();
            String[] parts = line.split("\\s+"); // split by spaces
            String cmd = parts[0].toUpperCase();  // commands are not case-sensitive

            // Each command checks its own number of arguments
            if (cmd.equals("BOOK") && parts.length == 2) {
                int seat = parseSeat(parts[1]);
                if (seat == -1)
                {
                    System.out.println("Invalid seat.");
                }
                else 
                {
                    int row = seat / 10;
                    int col = seat % 10;
                    if (bookSeat(hall, row, col))
                    {
                        double price = getPrice(row);
                        revenue += price;
                        System.out.printf("Seat %s booked. Price: RM%.2f%n",
                                seatName(row, col), price);
                    }
                    else 
                    {
                        System.out.println("Seat already booked.");
                    }
                }

            } 
            else if (cmd.equals("CANCEL") && parts.length == 2) 
            {
                int seat = parseSeat(parts[1]);
                if (seat == -1) 
                {
                    System.out.println("Invalid seat.");
                } 
                else 
                {
                    int row = seat / 10;
                    int col = seat % 10;
                    if (cancelSeat(hall, row, col))
                    {
                        double refund = getPrice(row) * 0.80; // 80% refund
                        revenue -= refund;
                        System.out.printf("Seat %s cancelled. Refund: RM%.2f%n",
                                seatName(row, col), refund);
                    }
                    else 
                    {
                        System.out.println("Seat is not booked.");
                    }
                }

            } 
            else if (cmd.equals("GROUP") && parts.length == 3)
            {
                int row = parseRow(parts[1]);
                int n = Integer.parseInt(parts[2]); // group size is always a whole number
                if (row == -1) 
                {
                    System.out.println("Invalid row.");
                } 
                else if (n < 2 || n > 8) 
                {
                    System.out.println("Invalid group size.");
                }
                else 
                {
                    int start = bookGroup(hall, row, n);
                    if (start == -1) 
                    {
                        System.out.println("No group seats available.");
                    } 
                    else 
                    {
                        double price = n * getPrice(row);
                        revenue += price;
                        System.out.printf("Booked seats %s-%s. Price: RM%.2f%n",
                                seatName(row, start), seatName(row, start + n - 1), price);
                    }
                }

            } 
            else if (cmd.equals("SHOW") && parts.length == 1)
            {
                printHall(hall);
                int total = hall.length * hall[0].length;
                System.out.println("Free seats: " + countFree(hall) + " of " + total);

            } 
            else if (cmd.equals("EXIT") && parts.length == 1)
            {
                System.out.printf("Total revenue: RM%.2f%n", revenue);
                System.out.println("Goodbye.");
                running = false;

            } 
            else 
            {
                // unknown command or wrong number of arguments
                System.out.println("Invalid command.");
            }
        }
        sc.close();
    }

    // Converts a row letter (A-E) to index 0-4, returns -1 if invalid
    public static int parseRow(String s) 
    {
        if (s.length() != 1)
        {
            return -1;
        }
        char letter = Character.toUpperCase(s.charAt(0)); // case-insensitive
        if (letter < 'A' || letter > 'E')
        {
            return -1;
        }
        return letter - 'A';
    }

    // Converts a seat code like "C4" into row * 10 + seat index (both start from 0)
    // Example: C4 -> row 2, col 3 -> 23
    public static int parseSeat(String s) 
    {
        if (s.length() != 2) {
            return -1;
        }
        int row = parseRow(s.substring(0, 1));
        char digit = s.charAt(1);
        if (row == -1 || digit < '1' || digit > '8')
        {
            return -1;
        }
        int col = digit - '1';
        return row * 10 + col;
    }

    // Price depends on the row: A,B = 25, C,D = 20, E = 15
    public static double getPrice(int row) 
    {
        if (row <= 1) 
        {
            return 25.00;
        }
        else if (row <= 3) 
        {
            return 20.00;
        }
        else
        {
            return 15.00;
        }
    }

    // Books one seat, returns false if it is already booked
    public static boolean bookSeat(char[][] hall, int row, int col) 
    {
        if (hall[row][col] == 'X')
        {
            return false;
        }
        hall[row][col] = 'X';
        return true;
    }

    // Cancels one seat, returns false if it is not booked
    public static boolean cancelSeat(char[][] hall, int row, int col) 
    {
        if (hall[row][col] == '.')
        {
            return false;
        }
        hall[row][col] = '.';
        return true;
    }

    // Finds the first run of n free seats (from the left) in the row and books them
    // Returns the first seat index, or -1 if there is no run
    public static int bookGroup(char[][] hall, int row, int n)
    {
        int count = 0; // how many free seats in a row so far
        for (int c = 0; c < hall[row].length; c++) 
        {
            if (hall[row][c] == '.')
            {
                count++;
            }
            else
            {
                count = 0; // run is broken by a booked seat
            }
            if (count == n) 
            {
                int start = c - n + 1;
                for (int i = start; i <= c; i++)
                {
                    hall[row][i] = 'X';
                }
                return start;
            }
        }
        return -1;
    }

    // Counts all free seats in the hall
    public static int countFree(char[][] hall)
    {
        int free = 0;
        for (int r = 0; r < hall.length; r++) 
        {
            for (int c = 0; c < hall[r].length; c++)
            {
                if (hall[r][c] == '.') 
                {
                    free++;
                }
            }
        }
        return free;
    }

    // Prints the seating plan with seat numbers on top and row letters on the left
    public static void printHall(char[][] hall)
    {
        System.out.println("   1 2 3 4 5 6 7 8");
        for (int r = 0; r < hall.length; r++) 
        {
            System.out.print((char) ('A' + r) + " ");
            for (int c = 0; c < hall[r].length; c++)
            {
                System.out.print(" " + hall[r][c]);
            }
            System.out.println();
        }
    }

    // Helper: turns row/col back into a seat name, e.g. (2,3) -> "C4"
    public static String seatName(int row, int col)
    {
        return "" + (char) ('A' + row) + (col + 1);
    }
}
