//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 9.6

public class EmailCheck {

    // Checks that email has no spaces, exactly one '@', and a '.' after '@'
    public static boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }

        // 1. Check for no spaces
        if (email.contains(" ")) {
            return false;
        }

        // 2. Check for exactly one '@'
        int atIndex = email.indexOf('@');
        if (atIndex <= 0 || atIndex != email.lastIndexOf('@')) {
            return false; // Missing '@', starts with '@', or has multiple '@'
        }

        // 3. Check for a '.' after '@' (and not immediately after '@' or at the very
        // end)
        int dotAfterAt = email.indexOf('.', atIndex + 1);
        if (dotAfterAt <= atIndex + 1 || dotAfterAt == email.length() - 1) {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {
        String[] testEmails = {
                "student@example.com", // Valid
                "john.doe@school.edu.ng", // Valid
                "invalidemail.com", // Missing '@'
                "user@@example.com", // More than one '@'
                "user@examplecom", // Missing '.' after '@'
                "user name@example.com", // Contains a space
                "@example.com", // Nothing before '@'
                "user@.com" // Dot immediately after '@'
        };

        for (String email : testEmails) {
            System.out.printf("%-25s -> %b%n", email, isValidEmail(email));
        }
    }
}
