//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 8.8


import java.util.Scanner;

public class StudentMarks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int NUM_STUDENTS = 5;
        final int NUM_COURSES = 4;

        String[] courseNames = new String[NUM_COURSES];
        String[] studentNames = new String[NUM_STUDENTS];
        double[][] marks = new double[NUM_STUDENTS][NUM_COURSES];

        // 1. Read the 4 course names first
        System.out.println("Enter the names of the " + NUM_COURSES + " courses:");
        for (int j = 0; j < NUM_COURSES; j++) {
            System.out.print("Course " + (j + 1) + " name: ");
            courseNames[j] = scanner.nextLine();
        }

        // 2. Read each student's name and numeric marks
        for (int i = 0; i < NUM_STUDENTS; i++) {
            System.out.print("\nEnter name for Student " + (i + 1) + ": ");
            studentNames[i] = scanner.nextLine();

            for (int j = 0; j < NUM_COURSES; j++) {
                System.out.print("  " + courseNames[j] + " mark: ");
                marks[i][j] = scanner.nextDouble();
            }
            scanner.nextLine(); // Clear leftover newline before reading next student's name
        }

        // 3. Print formatted grade report
        System.out.println("\n==================== GRADE REPORT ====================");
        System.out.printf("%-12s | %-10s %-10s %-10s %-10s | %-8s | %-8s%n",
                "Student", courseNames[0], courseNames[1], courseNames[2], courseNames[3], "Total", "Average");
        System.out.println("-------------------------------------------------------------------------------");

        for (int i = 0; i < NUM_STUDENTS; i++) {
            double studentTotal = 0;
            System.out.printf("%-12s | ", studentNames[i]);

            for (int j = 0; j < NUM_COURSES; j++) {
                System.out.printf("%-10.1f ", marks[i][j]);
                studentTotal += marks[i][j];
            }

            double studentAvg = studentTotal / NUM_COURSES;
            System.out.printf("| %-8.1f | %-8.2f%n", studentTotal, studentAvg);
        }

        // 4. Print each course's average
        System.out.println("-------------------------------------------------------------------------------");
        System.out.printf("%-12s | ", "Course Avg");

        for (int j = 0; j < NUM_COURSES; j++) {
            double courseTotal = 0;
            for (int i = 0; i < NUM_STUDENTS; i++) {
                courseTotal += marks[i][j];
            }
            double courseAvg = courseTotal / NUM_STUDENTS;
            System.out.printf("%-10.2f ", courseAvg);
        }
        System.out.println("|");
        System.out.println("===============================================================================");

        scanner.close();
    }
}
