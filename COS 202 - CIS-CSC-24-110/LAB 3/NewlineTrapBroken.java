//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 3.3

import java.util.Scanner;

public class NewlineTrapBroken {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // Consume the leftover newline character

        System.out.print("Enter your full name: ");
        String fullName = scanner.nextLine();

        System.out.println("Age: " + age + ", Name: " + fullName);
        scanner.close();
    }
}