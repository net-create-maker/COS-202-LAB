//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 9.8

import java.util.Scanner;

public class LetterFrequency {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] counts = new int[26]; // Index 0 = 'A', 1 = 'B', ..., 25 = 'Z'

        System.out.println("Enter a paragraph:");
        String paragraph = scanner.nextLine();

        int totalLetters = 0;

        // 1. Count occurrences of each letter (ignoring case, spaces, digits, and
        // punctuation)
        for (int i = 0; i < paragraph.length(); i++) {
            char ch = Character.toUpperCase(paragraph.charAt(i));

            if (ch >= 'A' && ch <= 'Z') {
                counts[ch - 'A']++;
                totalLetters++;
            }
        }

        // 2. Print the frequency table for all 26 letters
        System.out.println("\n--- Letter Frequency Table ---");
        System.out.printf("%-8s | %-8s | %-10s%n", "Letter", "Count", "Percentage");
        System.out.println("--------------------------------");

        for (int i = 0; i < 26; i++) {
            char letter = (char) ('A' + i);
            double percentage = (totalLetters > 0) ? (counts[i] * 100.0 / totalLetters) : 0.0;
            System.out.printf("%-8c | %-8d | %6.2f%%%n", letter, counts[i], percentage);
        }

        System.out.println("--------------------------------");
        System.out.println("Total letters counted: " + totalLetters);

        scanner.close();
    }
}
