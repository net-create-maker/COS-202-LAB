//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 8.4


import java.util.Arrays;
import java.util.Random;

public class Sorting {

    // 1. Bubble Sort: repeatedly steps through the list, swapping adjacent elements
    // if out of order
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            // Optimization: stop early if no swaps occurred (already sorted)
            if (!swapped) {
                break;
            }
        }
    }

    // 2. Selection Sort: repeatedly finds the minimum element and puts it at the
    // beginning
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            // Swap the found minimum element with the first unsorted element
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    // Helper method to test and compare all three sorting approaches on a dataset
    public static void testDataset(String label, int[] original) {
        int[] arrBubble = Arrays.copyOf(original, original.length);
        int[] arrSelection = Arrays.copyOf(original, original.length);
        int[] arrJava = Arrays.copyOf(original, original.length);

        long startBubble = System.nanoTime();
        bubbleSort(arrBubble);
        long timeBubble = System.nanoTime() - startBubble;

        long startSelection = System.nanoTime();
        selectionSort(arrSelection);
        long timeSelection = System.nanoTime() - startSelection;

        long startJava = System.nanoTime();
        Arrays.sort(arrJava);
        long timeJava = System.nanoTime() - startJava;

        boolean matchesJava = Arrays.equals(arrBubble, arrJava) && Arrays.equals(arrSelection, arrJava);

        System.out.println("=== " + label + " ===");
        System.out.println("Original:       " + Arrays.toString(original));
        System.out.println("Bubble Sort:    " + Arrays.toString(arrBubble) + " (" + timeBubble + " ns)");
        System.out.println("Selection Sort: " + Arrays.toString(arrSelection) + " (" + timeSelection + " ns)");
        System.out.println("Arrays.sort:    " + Arrays.toString(arrJava) + " (" + timeJava + " ns)");
        System.out.println("All outputs match Arrays.sort: " + matchesJava + "\n");
    }

    public static void main(String[] args) {
        // 1. Already Sorted Data
        int[] sortedData = { 1, 2, 3, 4, 5, 6, 7, 8 };

        // 2. Reversed Data (Worst-case order)
        int[] reversedData = { 8, 7, 6, 5, 4, 3, 2, 1 };

        // 3. Random Data
        Random rand = new Random(42); // Fixed seed for reproducible output
        int[] randomData = new int[8];
        for (int i = 0; i < randomData.length; i++) {
            randomData[i] = rand.nextInt(100);
        }

        testDataset("Sorted Data", sortedData);
        testDataset("Reversed Data", reversedData);
        testDataset("Random Data", randomData);
    }
}
