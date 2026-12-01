//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 4.5

import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter side 1: ");
        double a = scanner.nextDouble();

        System.out.print("Enter side 2: ");
        double b = scanner.nextDouble();

        System.out.print("Enter side 3: ");
        double c = scanner.nextDouble();

        // Check if sides are positive and satisfy the triangle inequality
        if (a > 0 && b > 0 && c > 0 && (a < b + c) && (b < a + c) && (c < a + b)) {
            if (a == b && b == c) {
                System.out.println("Valid triangle: Equilateral");
            } else if (a == b || b == c || a == c) {
                System.out.println("Valid triangle: Isosceles");
            } else {
                System.out.println("Valid triangle: Scalene");
            }
        } else {
            System.out.println("These side lengths do not form a valid triangle.");
        }

        scanner.close();
    }
}
