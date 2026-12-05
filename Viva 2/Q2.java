import java.util.Scanner;

/**
 * Question 2: Number Base Converter
 *
 * Reads a number written in any base from 2 to 16 and shows it in
 * decimal, binary, octal and hexadecimal, plus the number of 1 bits.
 *
 * Strategy:  input (any base) -> decimal -> every other base.
 * Decimal is the "middle step", so we only need two conversion methods.
 */
public class Q2 {

    public static void main(String[] args) {
        // Scanner reads what the user types on the keyboard
        Scanner input = new Scanner(System.in);

        // Read both inputs first (the sample outputs ask for the number
        // even when the base is wrong).
        System.out.print("Enter base (2-16): ");
        String baseText = input.nextLine().trim(); // read as text so bad input won't crash

        System.out.print("Enter number: ");
        String number = input.nextLine().trim(); // remove accidental outer spaces

        input.close();

        // ---------- Validation 1: base ----------
        int base;
        try {
            // Ordinary text-to-integer conversion of the base itself
            // (no radix argument, so it is not a forbidden base conversion)
            base = Integer.parseInt(baseText);
        } catch (NumberFormatException e) {
            // Runs if the base is not a whole number, e.g. "ten"
            System.out.println("Invalid base.");
            return;
        }

        if (base < 2 || base > 16) {
            System.out.println("Invalid base.");
            return;
        }

        // ---------- Validation 2: digits of the number ----------
        if (!isValidNumber(number, base)) {
            System.out.println("Invalid number for base " + base + ".");
            return;
        }

        // ---------- Validation 3: length of the number ----------
        if (number.length() > 12) {
            System.out.println("Number too long (maximum 12 digits).");
            return;
        }

        // ---------- Conversion ----------
        // long is needed: a 12-digit base-16 number is too big for int
        long decimal = toDecimal(number, base);

        // Convert once and keep it, because we also count its 1 bits
        String binary = fromDecimal(decimal, 2);

        // ---------- Output ----------
        System.out.println("Decimal: " + decimal);
        System.out.println("Binary: " + binary);
        System.out.println("Octal: " + fromDecimal(decimal, 8));
        System.out.println("Hexadecimal: " + fromDecimal(decimal, 16));
        System.out.println("Number of 1 bits: " + countChar(binary, '1'));
    }

    /**
     * Finds the numeric value of one digit character.
     *
     * Characters are stored as numbers in order, so subtracting works:
     *   '7' - '0' = 7
     *   'C' - 'A' = 2, then + 10 = 12
     *
     * @param c the character to check
     * @return 0 to 15, or -1 if c is not a hexadecimal digit
     */
    public static int digitValue(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';       // digits 0 to 9
        } else if (c >= 'A' && c <= 'F') {
            return c - 'A' + 10;  // uppercase A to F mean 10 to 15
        } else if (c >= 'a' && c <= 'f') {
            return c - 'a' + 10;  // lowercase is accepted too
        }

        return -1; // not a hexadecimal digit
    }

    /**
     * Checks that the text is not empty and that every character is a
     * legal digit in the given base. In base b, the legal digit values
     * are 0 to b-1 (so base 8 allows only 0 to 7).
     *
     * @param s    the number as text
     * @param base the base (2 to 16)
     * @return true if the number is valid for that base
     */
    public static boolean isValidNumber(String s, int base) {
        // An empty string is not a number
        if (s.length() == 0) {
            return false;
        }

        // Check the characters one by one
        for (int i = 0; i < s.length(); i++) {
            int value = digitValue(s.charAt(i));

            // -1 means not a digit at all; value >= base means too big
            if (value == -1 || value >= base) {
                return false; // one bad character is enough
            }
        }

        return true; // every character passed
    }

    /**
     * Converts a number in the given base to decimal.
     * Go from left to right: result = result * base + digit.
     *
     * Example: "1A3F" in base 16
     *   start             result = 0
     *   '1'   0 * 16 + 1  = 1
     *   'A'   1 * 16 + 10 = 26
     *   '3'   26 * 16 + 3 = 419
     *   'F'   419 * 16 + 15 = 6719
     *
     * @param s    a number already checked by isValidNumber()
     * @param base the base it is written in
     * @return the decimal value
     */
    public static long toDecimal(String s, int base) {
        long result = 0; // running total

        for (int i = 0; i < s.length(); i++) {
            // Move earlier digits one place left, then add the new digit
            result = result * base + digitValue(s.charAt(i));
        }

        return result;
    }

    /**
     * Converts a decimal number to the target base by dividing again
     * and again. Each remainder is one digit, found from RIGHT to LEFT.
     *
     * Example: 22 to base 2
     *   22 / 2 = 11 remainder 0
     *   11 / 2 = 5  remainder 1
     *    5 / 2 = 2  remainder 1
     *    2 / 2 = 1  remainder 0
     *    1 / 2 = 0  remainder 1
     *   Reading the remainders from bottom to top gives 10110.
     *
     * @param n    the decimal number (0 or more)
     * @param base the target base (2 to 16)
     * @return the number written in the target base
     */
    public static String fromDecimal(long n, int base) {
        // Special case: the loop below would not run for 0
        if (n == 0) {
            return "0";
        }

        // The position of each character is also its digit value
        String digits = "0123456789ABCDEF";
        String result = "";

        while (n > 0) {
            int remainder = (int) (n % base); // the next digit's value

            // Put the new digit in FRONT, so the order comes out correct
            result = digits.charAt(remainder) + result;

            n = n / base; // integer division removes that digit
        }

        return result;
    }

    /**
     * Counts how many times a character appears in a string.
     * Used here to count the '1' characters in the binary form.
     *
     * @param s      the string to search
     * @param target the character to count
     * @return the number of times target appears
     */
    public static int countChar(String s, char target) {
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == target) {
                count++; // found one more
            }
        }

        return count;
    }
}
