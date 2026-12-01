//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 2.5
public class Overflow {
    public static void main(String[] args) {
        // Using int (32-bit)
        int maxInt = Integer.MAX_VALUE;
        System.out.println("Integer.MAX_VALUE + 1: " + (maxInt + 1));

        // Using long (64-bit)
        long maxIntAsLong = Integer.MAX_VALUE;
        System.out.println("Using long: " + (maxIntAsLong + 1));
    }
}