import java.util.Scanner;

/**
 * Question 1: Shift and Flip Cipher
 *
 * Encryption has two phases:
 *   Phase 1 (Shift): move every letter and digit FORWARD by the key.
 *   Phase 2 (Flip) : reverse the characters inside every word.
 *
 * Decryption undoes the phases in the opposite order:
 *   first flip every word again, then shift every character BACKWARD.
 */
public class Q1 {

    public static void main(String[] args) {
        // Scanner reads what the user types on the keyboard
        Scanner input = new Scanner(System.in);

        // Read all three inputs first (the sample outputs ask for all
        // three even when one of the earlier inputs is wrong).
        System.out.print("Mode: ");
        String mode = input.nextLine().trim(); // trim() removes spaces at both ends

        System.out.print("Key: ");
        String keyText = input.nextLine().trim(); // read as text so bad input won't crash

        System.out.print("Message: ");
        String message = input.nextLine(); // NOT trimmed: spaces are part of the message

        input.close();

        // ---------- Validation 1: mode ----------
        // equalsIgnoreCase() makes "encrypt", "Encrypt" and "ENCRYPT" all valid
        boolean isEncrypt = mode.equalsIgnoreCase("ENCRYPT");
        boolean isDecrypt = mode.equalsIgnoreCase("DECRYPT");

        if (!isEncrypt && !isDecrypt) {
            System.out.println("Invalid mode.");
            return; // return inside main ends the program
        }

        // ---------- Validation 2: key ----------
        int key;
        try {
            key = Integer.parseInt(keyText); // convert the text to an integer
        } catch (NumberFormatException e) {
            // Runs if the user typed something like "abc" or "2.5"
            System.out.println("Invalid key.");
            return;
        }

        if (!isValidKey(key)) {
            System.out.println("Invalid key.");
            return;
        }

        // ---------- Validation 3: message ----------
        // If nothing is left after trimming, it was empty or only spaces
        if (message.trim().isEmpty()) {
            System.out.println("Invalid message.");
            return;
        }

        // ---------- All inputs are valid: do the work ----------
        if (isEncrypt) {
            System.out.println("Encrypted: " + encrypt(message, key));
        } else {
            System.out.println("Decrypted: " + decrypt(message, key));
        }
    }

    /**
     * Checks whether the key is in the allowed range.
     *
     * @param key the key entered by the user
     * @return true if the key is from 1 to 25
     */
    public static boolean isValidKey(int key) {
        return key >= 1 && key <= 25;
    }

    /**
     * Shifts ONE character forward or backward.
     *
     * Idea (example with an uppercase letter, key 3, character 'Y'):
     *   1. Turn the letter into a position 0-25:  'Y' - 'A' = 24
     *   2. Add the shift and wrap with % 26:      (24 + 3) % 26 = 1
     *   3. Turn the position back into a letter:  'A' + 1 = 'B'
     *
     * Going backward by k is the same as going forward by (26 - k).
     * This avoids negative numbers, because % in Java can give a
     * negative result when the left side is negative.
     *
     * @param c       the character to shift
     * @param key     the key (1 to 25)
     * @param forward true to encrypt, false to decrypt
     * @return the shifted character (symbols and spaces are unchanged)
     */
    public static char shiftChar(char c, int key, boolean forward) {
        if (c >= 'A' && c <= 'Z') {
            // Uppercase letters wrap around within 26 letters
            int shift = forward ? key : 26 - key;
            return (char) ('A' + (c - 'A' + shift) % 26);
        } else if (c >= 'a' && c <= 'z') {
            // Lowercase letters work the same way, starting from 'a'
            int shift = forward ? key : 26 - key;
            return (char) ('a' + (c - 'a' + shift) % 26);
        } else if (c >= '0' && c <= '9') {
            // Digits use only the LAST digit of the key (13 -> 3, 20 -> 0)
            int digitKey = key % 10;
            int shift = forward ? digitKey : 10 - digitKey;
            return (char) ('0' + (c - '0' + shift) % 10);
        }

        // Anything else (space, '!', '?', etc.) stays as it is
        return c;
    }

    /**
     * Phase 1 for encryption: shifts every character FORWARD.
     *
     * @param str the original text
     * @param key the key
     * @return the shifted text
     */
    public static String caesarShift(String str, int key) {
        String result = ""; // build the answer one character at a time

        for (int i = 0; i < str.length(); i++) {
            result += shiftChar(str.charAt(i), key, true); // true = forward
        }

        return result;
    }

    /**
     * Undoes Phase 1: shifts every character BACKWARD.
     *
     * @param str the shifted text
     * @param key the key
     * @return the original text
     */
    public static String caesarUnshift(String str, int key) {
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            result += shiftChar(str.charAt(i), key, false); // false = backward
        }

        return result;
    }

    /**
     * Phase 2: reverses the characters of every word, while words stay
     * in the same order and every space stays in the same place.
     *
     * Method: keep a variable "word" holding the current word REVERSED.
     * Each new character is put in FRONT of it, so "abc" is built as
     * "a" -> "ba" -> "cba". When we meet a space, the word has ended,
     * so we add it to the result, add the space, and start a new word.
     * This also handles several spaces in a row correctly.
     *
     * @param str the text to flip
     * @return the text with every word reversed
     */
    public static String reverseWords(String str) {
        String result = ""; // the final answer
        String word = "";   // the current word, stored in reverse

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);

            if (c == ' ') {
                result += word + ' '; // finish the word, then keep the space
                word = "";            // reset for the next word
            } else {
                word = c + word;      // adding in FRONT reverses the order
            }
        }

        // The last word has no space after it, so add it here
        result += word;

        return result;
    }

    /**
     * Full encryption: Phase 1 (shift), then Phase 2 (flip).
     *
     * @param message the plain message
     * @param key     the key
     * @return the ciphertext
     */
    public static String encrypt(String message, int key) {
        String shifted = caesarShift(message, key);
        return reverseWords(shifted);
    }

    /**
     * Full decryption: undo Phase 2 first, then undo Phase 1.
     * Reversing a word twice gives the original word, so the same
     * reverseWords() method can undo the flip.
     *
     * @param cipher the ciphertext
     * @param key    the key
     * @return the original message
     */
    public static String decrypt(String cipher, int key) {
        String unflipped = reverseWords(cipher);
        return caesarUnshift(unflipped, key);
    }
}
