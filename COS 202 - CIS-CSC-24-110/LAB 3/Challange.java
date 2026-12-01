//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 3.7

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Challange {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);
        System.out.print("Enter the filename to read (e.g., scores.txt): ");
        String fileName = userInput.nextLine().trim();
        userInput.close();

        File file = new File(fileName);

        // 1. Check if the file exists before trying to read it
        if (!file.exists() || file.isDirectory()) {
            System.out.println("Friendly Notice: The file '" + fileName + "' could not be found.");
            System.out.println("Please check the file name and ensure it is in your project folder.");
            return; // Exit cleanly without crashing
        }

        // 2. Read the file safely using try-with-resources
        try (Scanner fileScanner = new Scanner(file)) {
            int sum = 0;
            int count = 0;
            int largest = Integer.MIN_VALUE;

            while (fileScanner.hasNext()) {
                if (fileScanner.hasNextInt()) {
                    int score = fileScanner.nextInt();
                    sum += score;
                    count++;

                    if (score > largest) {
                        largest = score;
                    }
                } else {
                    fileScanner.next(); // Safely skip any non-integer text
                }
            }

            if (count > 0) {
                double average = (double) sum / count;
                System.out.println("Sum: " + sum);
                System.out.println("Largest: " + largest);
                System.out.printf("Average: %.2f%n", average);
            } else {
                System.out.println("The file '" + fileName + "' is empty or contains no valid integers.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("Friendly Notice: Unable to open '" + fileName + "'. Exiting safely.");
        }
    }
}
