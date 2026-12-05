import java.util.Scanner;
public class Q6
{
    // Array containing all month names
    static String[] MONTHS ={"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};

    // Array containing all weekday names
    static String[] DAYS ={"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};

    // 1. Check whether a year is a leap year
    public static boolean isLeapYear(int year)
    {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    // 2. Return the number of days in a month
    public static int daysInMonth(int month, int year)
    {
        switch (month)
        {
            case 2:
                // February has 29 days in a leap year
                return isLeapYear(year) ? 29 : 28;

            case 4:
            case 6:
            case 9:
            case 11:
                return 30;

            default:
                return 31;
        }
    }


    // 3. Validate the given date
    public static boolean isValidDate(int day, int month, int year)
    {
        // Check whether the year is within the allowed range
        if (year < 1901 || year > 2100)
            return false;

        // Check whether the month is valid
        if (month < 1 || month > 12)
            return false;

        // Check whether the day is valid for that month
        return day >= 1 && day <= daysInMonth(month, year);
    }


    // 4. Calculate the number of days since 1 January 1900
    // 1 January 1900 is considered day 0
    public static int daysSince1900(int day, int month, int year)
    {
        int days = 0;

        // Add the total days of all previous years
        for (int y = 1900; y < year; y++)
        {
            days += isLeapYear(y) ? 366 : 365;
        }

        // Add the total days of all previous months
        for (int m = 1; m < month; m++)
        {
            days += daysInMonth(m, year);
        }

        // Add the days before the given day
        return days + (day - 1);
    }


    // 5. Convert a day number back into day, month and year
    // Return an array containing {day, month, year}
    public static int[] dateFromDays(int days)
    {
        int year = 1900;

        // Handle dates before 1 January 1900
        while (days < 0)
        {
            year--;

            days += isLeapYear(year) ? 366 : 365;
        }

        // Subtract complete years
        while (days >= (isLeapYear(year) ? 366 : 365))
        {
            days -= isLeapYear(year) ? 366 : 365;
            year++;
        }

        int month = 1;

        // Subtract complete months
        while (days >= daysInMonth(month, year))
        {
            days -= daysInMonth(month, year);
            month++;
        }

        // Return the final date
        return new int[]{days + 1, month, year};
    }


    // 6. Return the weekday name
    // 1 January 1900 was Monday
    public static String dayName(int days)
    {
        return DAYS[Math.floorMod(days, 7)];
    }


    // 7. Convert HH:MM into minutes since midnight
    // Return -1 if the time is invalid
    public static int parseTime(String t)
    {
        // Check the length and colon position
        if (t == null || t.length() != 5 || t.charAt(2) != ':')
            return -1;

        // Check whether all other characters are digits
        for (int i = 0; i < 5; i++)
        {
            if (i == 2)
                continue;

            if (t.charAt(i) < '0' || t.charAt(i) > '9')
                return -1;
        }

        // Extract hours and minutes
        int hours = (t.charAt(0) - '0') * 10 + (t.charAt(1) - '0');

        int mins = (t.charAt(3) - '0') * 10 + (t.charAt(4) - '0');

        // Check the valid time range
        if (hours > 23 || mins > 59)
            return -1;

        // Convert hours and minutes into total minutes
        return hours * 60 + mins;
    }


    // 8. Convert minutes since midnight into HH:MM format
    public static String formatTime(int minutes)
    {
        int h = minutes / 60;
        int m = minutes % 60;

        // Add leading zero if necessary
        return (h < 10 ? "0" : "") + h + ":" + (m < 10 ? "0" : "") + m;
    }


    // 9. Format the UTC offset
    // Example: UTC+8, UTC-5, UTC+0
    public static String formatOffset(int offset)
    {
        return offset >= 0 ? "UTC+" + offset : "UTC" + offset;
    }

    // Additional helper method
    // Format the day with a leading zero
    static String formatDay(int d)
    {
        return (d < 10 ? "0" : "") + d;
    }

    // Additional helper method
    // Display a complete date and time
    static String describe(int days, int minutes, int offset)
    {
        int[] date = dateFromDays(days);

        return dayName(days) + ", " + formatDay(date[0]) + " " + MONTHS[date[1] - 1] + " " + date[2] + ", " + formatTime(minutes) + " (" + formatOffset(offset) + ")";
    }

    // Additional helper method
    // Read an integer within the specified range
    static int readInt(Scanner sc, String prompt, int min, int max, String error)
    {
        while (true)
        {
            System.out.print(prompt);

            String line = sc.nextLine().trim();

            try
            {
                int v = Integer.parseInt(line);

                if (v >= min && v <= max)
                    return v;
            }
            catch (NumberFormatException e)
            {
                // Continue to display the error message
            }

            System.out.println(error);
        }
    }


    // Additional helper method
    // Read and validate the departure day
    static int readDay(Scanner sc, int month, int year)
    {
        while (true)
        {
            System.out.print("Enter departure day: ");

            String line = sc.nextLine().trim();

            try
            {
                int d = Integer.parseInt(line);

                if (isValidDate(d, month, year))
                    return d;
            }
            catch (NumberFormatException e)
            {
                // Continue to display the error message
            }

            System.out.println(
                "Invalid day for " + MONTHS[month - 1] + " " + year
            );
        }
    }

    // Additional helper method
    // Read and validate departure time
    static int readTime(Scanner sc)
    {
        while (true)
        {
            System.out.print("Enter departure time (HH:MM): ");

            int t = parseTime(sc.nextLine().trim());

            if (t != -1)
                return t;

            System.out.println(
                "Invalid time. Use HH:MM (24-hour)"
            );
        }
    }


    // Main method
    public static void main(String[] args)
    {
        try (Scanner sc = new Scanner(System.in))
        {
            // Read departure month
            int month = readInt(sc, "Enter departure month (1-12): ", 1, 12, "Please enter a number between 1 and 12");

            // Read departure year
            int year = readInt(sc, "Enter departure year (1901-2100): ", 1901, 2100, "Please enter a year between 1901 and 2100");

            // Read departure day
            int day = readDay(sc, month, year);

            // Read departure time
            int depMinutes = readTime(sc);

            // Read flight duration
            int flightHours = readInt(sc, "Enter flight hours (0-48): ", 0, 48, "Please enter a number between 0 and 48");

            int flightMins = readInt(sc, "Enter flight minutes (0-59): ", 0, 59, "Please enter a number between 0 and 59");

            // Read departure UTC offset
            int depOffset = readInt(sc, "Enter departure UTC offset (-12 to 14): ", -12, 14, "Please enter a whole number between -12 and 14");

            // Read arrival UTC offset
            int arrOffset = readInt(sc, "Enter arrival UTC offset (-12 to 14): ", -12, 14, "Please enter a whole number between -12 and 14");

            // Convert departure date into days since 1 January 1900
            int depDays = daysSince1900(day, month, year);

            // Convert departure date and time into total minutes
            long total = (long) depDays * 1440 + depMinutes;

            // Add flight duration
            total += flightHours * 60 + flightMins;

            // Adjust the time according to the UTC offset difference
            total += (arrOffset - depOffset) * 60;

            // Convert total minutes into arrival day and time
            int arrDays = (int) Math.floorDiv(total, 1440L);
            int arrMinutes = (int) Math.floorMod(total, 1440L);

            // Display departure information
            System.out.println();
            System.out.println("Departure: " + describe(depDays, depMinutes, depOffset));

            // Display flight duration
            System.out.println("Flight time: " + flightHours + "h " + flightMins + "m");

            // Display arrival information
            System.out.println("Arrival: " + describe(arrDays, arrMinutes, arrOffset));

            // Compare departure and arrival calendar dates
            int diff = arrDays - depDays;

            if (diff == 0)
            {
                System.out.println( "Arrival is on the same calendar date.");
            }
            else if (diff > 0)
            {
                System.out.println("Arrival is " + diff + " calendar day(s) later.");
            }
            else
            {
                System.out.println("Arrival is " + (-diff) + " calendar day(s) earlier.");
            }
        }
    }
}
