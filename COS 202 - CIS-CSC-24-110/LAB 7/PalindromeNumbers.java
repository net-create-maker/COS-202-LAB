//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 7.7

public class PalindromeNumbers {

    // Returns true if n reads the same backward and forward
    public static boolean isPalindrome(int n) {
        if (n < 0) {
            return false; // Negative numbers are not palindromes
        }

        int original = n;
        int reversed = 0;

        while (n > 0) {
            int digit = n % 10; // Extract last digit
            reversed = reversed * 10 + digit; // Append digit to reversed number
            n /= 10; // Remove last digit
        }

        return original == reversed;
    }

    public static void main(String[] args) {
        System.out.println("Palindromic numbers from 100 to 999:");
        int count = 0;

        for (int i = 100; i <= 999; i++) {
            if (isPalindrome(i)) {
                System.out.print(i + " ");
                count++;

                // Print 10 numbers per line for clean formatting
                if (count % 10 == 0) {
                    System.out.println();
                }
            }
        }

        System.out.println("\nTotal palindromes found: " + count);
    }
}
