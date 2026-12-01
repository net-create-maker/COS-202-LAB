//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 8.7

import java.util.Scanner;

public class Matrix {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] matrix = new int[3][3];

        // 1. Read 3x3 matrix from user
        System.out.println("Enter the elements of a 3x3 matrix:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Element [" + i + "][" + j + "]: ");
                matrix[i][j] = scanner.nextInt();
            }
        }

        // 2. Print the matrix
        System.out.println("\n--- Matrix ---");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }

        // 3. Calculate and print the sum of each row
        System.out.println("\n--- Row Sums ---");
        for (int i = 0; i < 3; i++) {
            int rowSum = 0;
            for (int j = 0; j < 3; j++) {
                rowSum += matrix[i][j];
            }
            System.out.println("Row " + (i + 1) + " sum: " + rowSum);
        }

        // 4. Calculate and print the sum of each column
        System.out.println("\n--- Column Sums ---");
        for (int j = 0; j < 3; j++) {
            int colSum = 0;
            for (int i = 0; i < 3; i++) {
                colSum += matrix[i][j];
            }
            System.out.println("Column " + (j + 1) + " sum: " + colSum);
        }

        // 5. Calculate and print the sum of the main diagonal (top-left to
        // bottom-right)
        int mainDiagonalSum = 0;
        for (int i = 0; i < 3; i++) {
            mainDiagonalSum += matrix[i][i];
        }
        System.out.println("\n--- Main Diagonal Sum ---");
        System.out.println("Main diagonal sum: " + mainDiagonalSum);

        scanner.close();
    }
}
