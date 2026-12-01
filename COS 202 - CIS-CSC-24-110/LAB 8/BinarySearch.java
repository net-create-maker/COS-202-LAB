//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 8.5


import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {

    // Performs binary search on a sorted array and prints comparison count
    public static int binarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        int comparisons = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisons++; // Count comparison against arr[mid]

            if (arr[mid] == target) {
                System.out.println("Comparisons made: " + comparisons);
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1; // Search right half
            } else {
                high = mid - 1; // Search left half
            }
        }

        System.out.println("Comparisons made: " + comparisons);
        return -1; // Target not found
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = { 45, 12, 89, 3, 27, 64, 19, 51, 8, 73, 36, 95 };

        // 1. Sort the array first (mandatory for binary search)
        System.out.println("Unsorted array: " + Arrays.toString(numbers));
        Arrays.sort(numbers);
        System.out.println("Sorted array:   " + Arrays.toString(numbers));

        // 2. Ask user for target value
        System.out.print("\nEnter a number to search for: ");
        int target = scanner.nextInt();

        // 3. Perform binary search and report outcome
        int index = binarySearch(numbers, target);

        if (index != -1) {
            System.out.println("Number " + target + " found at sorted index " + index + ".");
        } else {
            System.out.println("Number " + target + " was not found in the array.");
        }

        scanner.close();
    }
}
