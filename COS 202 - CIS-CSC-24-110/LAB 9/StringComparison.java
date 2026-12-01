//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 9.2

import java.util.Scanner;

public class StringComparison {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first word: ");
        String word1 = scanner.next();

        System.out.print("Enter second word: ");
        String word2 = scanner.next();

        // 1. Exact equality (case-sensitive)
        boolean isEqual = word1.equals(word2);
        System.out.println("\nEqual (case-sensitive): " + isEqual);

        // 2. Equality ignoring case
        boolean isEqualIgnoreCase = word1.equalsIgnoreCase(word2);
        System.out.println("Equal ignoring case:    " + isEqualIgnoreCase);

        // 3. Alphabetical order (using compareToIgnoreCase for true alphabetical
        // sorting)
        int comparison = word1.compareToIgnoreCase(word2);

        if (comparison < 0) {
            System.out.println("Alphabetical order:     \"" + word1 + "\" comes before \"" + word2 + "\".");
        } else if (comparison > 0) {
            System.out.println("Alphabetical order:     \"" + word2 + "\" comes before \"" + word1 + "\".");
        } else {
            System.out.println("Alphabetical order:     Both words have the same alphabetical position.");
        }

        scanner.close();
    }
}
