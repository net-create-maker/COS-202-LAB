//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 7.6

public class Recursion {

    // 1. Recursive sum of the first n positive integers (1 + 2 + ... + n)
    public static int sum(int n) {
        if (n <= 0) {
            return 0; // Base case
        }
        return n + sum(n - 1); // Recursive step
    }

    // 2. Recursive power calculation (base^exponent for exponent >= 0)
    public static double power(double base, int exponent) {
        if (exponent == 0) {
            return 1.0; // Base case: anything to the power of 0 is 1
        }
        if (exponent < 0) {
            return 1.0 / power(base, -exponent); // Handles negative exponents
        }
        return base * power(base, exponent - 1); // Recursive step
    }

    // 3. Recursive string reversal using substring()
    public static String reverse(String str) {
        if (str == null || str.length() <= 1) {
            return str; // Base case: empty or single-character string
        }
        // Take everything after the first character, reverse it, then append the first
        // character
        return reverse(str.substring(1)) + str.charAt(0);
    }

    public static void main(String[] args) {
        // Testing sum(n)
        System.out.println("--- Recursive Sum ---");
        System.out.println("sum(5):  " + sum(5)); // 5 + 4 + 3 + 2 + 1 = 15
        System.out.println("sum(10): " + sum(10)); // 55

        // Testing power(base, exponent)
        System.out.println("\n--- Recursive Power ---");
        System.out.println("power(2, 5):  " + power(2, 5)); // 32.0
        System.out.println("power(3, 4):  " + power(3, 4)); // 81.0
        System.out.println("power(2, -2): " + power(2, -2)); // 0.25

        // Testing reverse(str)
        System.out.println("\n--- Recursive String Reverse ---");
        System.out.println("reverse(\"Java\"):      " + reverse("Java"));
        System.out.println("reverse(\"Recursion\"): " + reverse("Recursion"));
    }
}
