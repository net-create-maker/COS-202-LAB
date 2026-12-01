//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 3.4
import java.util.Scanner;

public class BillFormatter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read Item 1
        System.out.print("Enter item 1 name: ");
        String item1 = scanner.nextLine();
        System.out.print("Enter item 1 price: ");
        double price1 = scanner.nextDouble();
        scanner.nextLine(); // Clear newline trap

        // Read Item 2
        System.out.print("Enter item 2 name: ");
        String item2 = scanner.nextLine();
        System.out.print("Enter item 2 price: ");
        double price2 = scanner.nextDouble();
        scanner.nextLine(); // Clear newline trap

        // Read Item 3
        System.out.print("Enter item 3 name: ");
        String item3 = scanner.nextLine();
        System.out.print("Enter item 3 price: ");
        double price3 = scanner.nextDouble();

        double total = price1 + price2 + price3;

        // Print formatted table
        System.out.println("\n---------------------------");
        System.out.printf("%-18s %8s%n", "Item", "Price");
        System.out.println("---------------------------");
        System.out.printf("%-18s $%7.2f%n", item1, price1);
        System.out.printf("%-18s $%7.2f%n", item2, price2);
        System.out.printf("%-18s $%7.2f%n", item3, price3);
        System.out.println("---------------------------");
        System.out.printf("%-18s $%7.2f%n", "TOTAL", total);
        System.out.println("---------------------------");

        scanner.close();
    }
}