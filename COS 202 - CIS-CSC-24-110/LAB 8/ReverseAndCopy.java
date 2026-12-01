//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 8.2


import java.util.Arrays;

public class ReverseAndCopy {
    public static void main(String[] args) {
        int[] original = { 10, 20, 30, 40, 50, 60 };

        // 1. Print the array in reverse order without modifying it
        System.out.print("Printed in reverse order: ");
        for (int i = original.length - 1; i >= 0; i--) {
            System.out.print(original[i] + " ");
        }
        System.out.println();

        // 2. Create a reversed copy in a brand-new array
        int[] reversedCopy = new int[original.length];
        for (int i = 0; i < original.length; i++) {
            reversedCopy[i] = original[original.length - 1 - i];
        }

        // 3. Verify that original is unchanged and reversedCopy holds the reversed
        // elements
        System.out.println("Original array: " + Arrays.toString(original));
        System.out.println("Reversed copy:  " + Arrays.toString(reversedCopy));
    }
}
