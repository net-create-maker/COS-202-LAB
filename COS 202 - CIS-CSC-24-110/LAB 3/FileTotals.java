//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 3.5
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileTotals {
    public static void main(String[] args) {
        File file = new File("scores.txt");

        try (Scanner fileScanner = new Scanner(file)) {
            int sum = 0;
            int count = 0;
            int largest = Integer.MIN_VALUE;

            while (fileScanner.hasNextInt()) {
                int score = fileScanner.nextInt();
                sum += score;
                count++;

                if (score > largest) {
                    largest = score;
                }
            }

            if (count > 0) {
                double average = (double) sum / count;

                System.out.println("Sum: " + sum);
                System.out.println("Largest: " + largest);
                System.out.printf("Average: %.2f%n", average);
            } else {
                System.out.println("No integers found in scores.txt.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("Java is looking here: " + file.getAbsolutePath());
        }
    }
}
