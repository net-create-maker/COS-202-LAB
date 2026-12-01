//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 7.1


public class SimpleMethods {

    // Returns the cube of an integer
    public static int cube(int n) {
        return n * n * n;
    }

    // Returns true if the integer is odd, false otherwise
    public static boolean isOdd(int n) {
        return n % 2 != 0;
    }

    // Returns the largest of three integers
    public static int maxOfThree(int a, int b, int c) {
        int max = a;
        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }
        return max;
    }

    public static void main(String[] args) {
        // Testing cube(int)
        System.out.println("Cube of 4: " + cube(4));

        // Testing isOdd(int)
        System.out.println("Is 7 odd? " + isOdd(7));
        System.out.println("Is 10 odd? " + isOdd(10));

        // Testing maxOfThree(int, int, int)
        System.out.println("Max of (12, 45, 29): " + maxOfThree(12, 45, 29));
    }
}
