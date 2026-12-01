//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 9.4

public class PalindromeCheck {

    // Returns true if text is a palindrome, ignoring case, spaces, and punctuation
    public static boolean isPalindrome(String text) {
        if (text == null) {
            return false;
        }

        int left = 0;
        int right = text.length() - 1;

        while (left < right) {
            char leftChar = text.charAt(left);
            char rightChar = text.charAt(right);

            // Skip spaces and punctuation from the left
            if (!Character.isLetterOrDigit(leftChar)) {
                left++;
            }
            // Skip spaces and punctuation from the right
            else if (!Character.isLetterOrDigit(rightChar)) {
                right--;
            }
            // Compare letters/digits ignoring case
            else {
                if (Character.toLowerCase(leftChar) != Character.toLowerCase(rightChar)) {
                    return false;
                }
                left++;
                right--;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        String test1 = "A man, a plan, a canal: Panama";
        String test2 = "Race a car";
        String test3 = "No 'x' in Nixon";

        System.out.println("\"" + test1 + "\" -> " + isPalindrome(test1));
        System.out.println("\"" + test2 + "\" -> " + isPalindrome(test2));
        System.out.println("\"" + test3 + "\" -> " + isPalindrome(test3));
    }
}
