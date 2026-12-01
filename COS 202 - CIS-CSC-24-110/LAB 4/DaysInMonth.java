//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 4.7

import java.util.Scanner;

public class DaysInMonth {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter year: ");
        int year = scanner.nextInt();

        System.out.print("Enter month (1-12): ");
        int month = scanner.nextInt();

        int days;

        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                days = 31;
                break;

            case 4:
            case 6:
            case 9:
            case 11:
                days = 30;
                break;

            case 2:
                boolean isLeapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
                if (isLeapYear) {
                    days = 29;
                } else {
                    days = 28;
                }
                break;

            default:
                System.out.println("Error: Invalid month. Please enter a number from 1 to 12.");
                scanner.close();
                return;
        }

        System.out.println("Number of days: " + days);

        scanner.close();
    }
}
