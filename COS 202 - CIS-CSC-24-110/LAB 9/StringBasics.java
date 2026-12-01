//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 9.1


import java.util.Scanner;

public class StringBasics {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = scanner.nextLine();

        if (sentence.isEmpty()) {
            System.out.println("You entered an empty sentence.");
        } else {
            int length = sentence.length();
            char firstChar = sentence.charAt(0);
            char lastChar = sentence.charAt(length - 1);

            System.out.println("\n--- String Details ---");
            System.out.println("Length:          " + length);
            System.out.println("First character: '" + firstChar + "'");
            System.out.println("Last character:  '" + lastChar + "'");
            System.out.println("Uppercase:       " + sentence.toUpperCase());
            System.out.println("Lowercase:       " + sentence.toLowerCase());
        }

        scanner.close();
    }
}
