//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 3.6

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class ReportFile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try (PrintWriter writer = new PrintWriter("names.txt")) {
            for (int i = 1; i <= 5; i++) {
                System.out.print("Enter name " + i + ": ");
                String name = scanner.nextLine();
                writer.println(i + ". " + name);
            }
            System.out.println("Names saved to names.txt.");
        } catch (FileNotFoundException e) {
            System.out.println("Error: Could not create names.txt.");
        } finally {
            scanner.close();
        }
    }
}