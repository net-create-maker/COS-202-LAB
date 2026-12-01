//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 7.5
public class MathUtil {

    // Private constructor prevents instantiating a utility class
    private MathUtil() {
    }

    // 1. Checks if a number is prime
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    // 2. Calculates factorial (n!) using long to avoid quick overflow
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers.");
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // 3. Calculates Greatest Common Divisor using Euclidean algorithm
    public static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // 4. Calculates base raised to exponent (integer exponents >= 0)
    public static double power(double base, int exponent) {
        if (exponent < 0) {
            base = 1.0 / base;
            exponent = -exponent;
        }
        double result = 1.0;
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return result;
    }

    public static void main(String[] args) {
        // Testing isPrime (4 values)
        System.out.println("--- Testing isPrime ---");
        System.out.println("isPrime(1):  " + MathUtil.isPrime(1));
        System.out.println("isPrime(2):  " + MathUtil.isPrime(2));
        System.out.println("isPrime(17): " + MathUtil.isPrime(17));
        System.out.println("isPrime(25): " + MathUtil.isPrime(25));

        // Testing factorial (4 values)
        System.out.println("\n--- Testing factorial ---");
        System.out.println("factorial(0):  " + MathUtil.factorial(0));
        System.out.println("factorial(1):  " + MathUtil.factorial(1));
        System.out.println("factorial(5):  " + MathUtil.factorial(5));
        System.out.println("factorial(10): " + MathUtil.factorial(10));

        // Testing gcd (4 pairs)
        System.out.println("\n--- Testing gcd ---");
        System.out.println("gcd(48, 18): " + MathUtil.gcd(48, 18));
        System.out.println("gcd(100, 25):" + MathUtil.gcd(100, 25));
        System.out.println("gcd(17, 13): " + MathUtil.gcd(17, 13));
        System.out.println("gcd(0, 9):   " + MathUtil.gcd(0, 9));

        // Testing power (4 pairs)
        System.out.println("\n--- Testing power ---");
        System.out.println("power(2, 0):  " + MathUtil.power(2, 0));
        System.out.println("power(2, 8):  " + MathUtil.power(2, 8));
        System.out.println("power(5, 3):  " + MathUtil.power(5, 3));
        System.out.println("power(2, -2): " + MathUtil.power(2, -2));
    }
}
