//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 9.5

import java.util.Scanner;

public class WordAnalysis {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = scanner.nextLine().trim();

        if (sentence.isEmpty()) {
            System.out.println("No words were entered.");
        } else {
            String[] words = sentence.split("\\s+");

            String longestWord = "";
            for (String word : words) {
                if (word.length() > longestWord.length()) {
                    longestWord = word;
                }
            }

            System.out.println("\nNumber of words: " + words.length);
            System.out.println("Longest word:    " + longestWord);
            System.out.println("\n--- Words ---");
            for (String word : words) {
                System.out.println(word);
            }
        }

        scanner.close();
    }
}
