//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 8.6


import java.util.Random;

public class DiceFrequency {
    public static void main(String[] args) {
        Random rand = new Random();
        int totalRolls = 60;

        // Counting array of size 7 so indices 1..6 match dice faces directly (index 0
        // unused)
        int[] frequency = new int[7];

        System.out.println("Simulating " + totalRolls + " dice throws:");
        for (int i = 1; i <= totalRolls; i++) {
            int roll = rand.nextInt(6) + 1; // Generates a number from 1 to 6
            frequency[roll]++; // Increment the count for that face

            System.out.print(roll + " ");
            if (i % 15 == 0) {
                System.out.println(); // Format output into 4 neat rows of 15 rolls
            }
        }

        // Print the frequency table
        System.out.println("\n--- Dice Face Frequency ---");
        for (int face = 1; face <= 6; face++) {
            System.out.printf("Face %d: %2d times%n", face, frequency[face]);
        }
    }
}
