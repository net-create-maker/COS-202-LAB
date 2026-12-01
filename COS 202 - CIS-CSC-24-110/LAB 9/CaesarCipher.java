//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 9.7

import java.util.Scanner;

public class CaesarCipher {

    // Encrypts text by shifting letters forward by 'shift' positions
    public static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();

        // Normalize shift to handle values > 26 or negative shifts
        shift = ((shift % 26) + 26) % 26;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (Character.isUpperCase(ch)) {
                char shifted = (char) ('A' + (ch - 'A' + shift) % 26);
                result.append(shifted);
            } else if (Character.isLowerCase(ch)) {
                char shifted = (char) ('a' + (ch - 'a' + shift) % 26);
                result.append(shifted);
            } else {
                // Keep spaces, digits, and punctuation unchanged
                result.append(ch);
            }
        }

        return result.toString();
    }

    // Decrypts text by shifting backward by 'shift' positions
    public static String decrypt(String text, int shift) {
        return encrypt(text, -shift);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a message to encrypt: ");
        String message = scanner.nextLine();

        System.out.print("Enter shift value (e.g., 3): ");
        int shift = scanner.nextInt();

        String encrypted = encrypt(message, shift);
        String decrypted = decrypt(encrypted, shift);

        System.out.println("\n--- Caesar Cipher Results ---");
        System.out.println("Original:  " + message);
        System.out.println("Encrypted: " + encrypted);
        System.out.println("Decrypted: " + decrypted);

        scanner.close();
    }
}
