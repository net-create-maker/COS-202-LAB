//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 8.1

import java.util.Scanner;

public class ArrayBasics {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[10];

        // 1. Read 10 integers from the user
        System.out.println("Enter 10 integers:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        // 2. Initialize sum, max, and min using the first element
        int sum = 0;
        int max = numbers[0];
        int min = numbers[0];

        for (int num : numbers) {
            sum += num;
            if (num > max) {
                max = num;
            }
            if (num < min) {
                min = num;
            }
        }

        // 3. Calculate average using double division
        double average = (double) sum / numbers.length;

        // 4. Count how many values are strictly above the average
        int aboveAverageCount = 0;
        for (int num : numbers) {
            if (num > average) {
                aboveAverageCount++;
            }
        }

        // 5. Print all results
        System.out.println("\n--- Array Statistics ---");
        System.out.println("Sum: " + sum);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
        System.out.println("Values above average: " + aboveAverageCount);

        scanner.close();
    }
}
