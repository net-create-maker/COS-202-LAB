//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 5.2

import java.util.Scanner;

public class SumAndAverage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int count = 0;
        double sum = 0;
        double highest = Double.NEGATIVE_INFINITY;
        double lowest = Double.POSITIVE_INFINITY;

        System.out.println("Enter marks (enter -1 to finish):");

        while (true) {
            System.out.print("Mark: ");
            double mark = scanner.nextDouble();

            if (mark == -1) {
                break; // Exit loop without including -1 in calculations
            }

            sum += mark;
            count++;

            if (mark > highest) {
                highest = mark;
            }

            if (mark < lowest) {
                lowest = mark;
            }
        }

        if (count > 0) {
            double average = sum / count;

            System.out.println("\n--- Results ---");
            System.out.println("Count: " + count);
            System.out.printf("Sum: %.2f%n", sum);
            System.out.printf("Average: %.2f%n", average);
            System.out.printf("Highest: %.2f%n", highest);
            System.out.printf("Lowest: %.2f%n", lowest);
        } else {
            System.out.println("\nNo marks were entered.");
        }

        scanner.close();
    }
}
