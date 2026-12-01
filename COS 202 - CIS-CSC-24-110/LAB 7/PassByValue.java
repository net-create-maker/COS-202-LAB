//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 7.4

public class PassByValue {

    // Attempts to swap two primitive int parameters
    public static void swap(int a, int b) {
        System.out.println("  [Inside swap - Before] a = " + a + ", b = " + b);

        int temp = a;
        a = b;
        b = temp;

        System.out.println("  [Inside swap - After]  a = " + a + ", b = " + b);
    }

    public static void main(String[] args) {
        int x = 10;
        int y = 20;

        System.out.println("[In main - Before swap] x = " + x + ", y = " + y);

        // Pass x and y to the swap method
        swap(x, y);

        System.out.println("[In main - After swap]  x = " + x + ", y = " + y);
    }
}
