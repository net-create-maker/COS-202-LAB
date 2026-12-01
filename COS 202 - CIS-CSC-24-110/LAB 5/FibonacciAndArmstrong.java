//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 5.8

public class FibonacciAndArmstrong {
    public static void main(String[] args) {
        // 1. First 20 Fibonacci numbers
        System.out.println("First 20 Fibonacci numbers:");
        int first = 0;
        int second = 1;

        for (int i = 1; i <= 20; i++) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
        }

        System.out.println("\n");

        // 2. Armstrong numbers between 100 and 999
        System.out.println("Armstrong numbers between 100 and 999:");
        for (int num = 100; num <= 999; num++) {
            int hundreds = num / 100;
            int tens = (num / 10) % 10;
            int ones = num % 10;

            int sumOfCubes = (hundreds * hundreds * hundreds)
                    + (tens * tens * tens)
                    + (ones * ones * ones);

            if (sumOfCubes == num) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }
}
