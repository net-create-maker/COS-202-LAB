//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 8.3


import java.util.Arrays;
import java.util.Scanner;

public class LinearSearch {

    // Performs a linear search; returns the 0-based index or -1 if not found
    public static int indexOf(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i; // Return position immediately when found
            }
        }
        return -1; // Target does not exist in the array
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = { 14, 27, 8, 42, 19, 35, 61, 4 };

        System.out.println("Array: " + Arrays.toString(numbers));
        System.out.print("Enter a number to search for: ");
        int target = scanner.nextInt();

        int index = indexOf(numbers, target);

        if (index != -1) {
            System.out.println("Number " + target + " found at index " + index + " (position " + (index + 1) + ").");
        } else {
            System.out.println("Number " + target + " was not found in the array.");
        }

        scanner.close();
    }
}
