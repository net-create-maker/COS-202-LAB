//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 2.7

public class SumOfDigits {
    public static void main(String[] args) {
        int number = 485;

        int hundreds = number / 100; // 485 / 100 = 4
        int tens = (number / 10) % 10; // (485 / 10) % 10 = 48 % 10 = 8
        int ones = number % 10; // 485 % 10 = 5

        int sum = hundreds + tens + ones;

        System.out.println("Number: " + number);
        System.out.println("Sum of digits: " + sum);
    }
}