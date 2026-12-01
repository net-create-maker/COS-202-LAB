//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 5.4

import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        System.out.println("\nMultiplication Table for " + number);
        System.out.println("--------------------------");

        for (int i = 1; i <= 12; i++) {
            System.out.printf("%3d x %2d = %4d%n", number, i, number * i);
        }

        System.out.println("--------------------------");

        scanner.close();
    }
}
