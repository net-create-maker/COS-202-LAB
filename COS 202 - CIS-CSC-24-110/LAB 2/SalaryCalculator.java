//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 2.3
public class SalaryCalculator {
    public static void main(String[] args) {
        final double TAX_RATE = 0.15;
        double grossSalary = 250000.00;
        double deduction = 12500.00;

        double taxAmount = grossSalary * TAX_RATE;
        double netSalary = grossSalary - taxAmount - deduction;

        System.out.println("Gross Salary: " + String.format("%.2f", grossSalary));
        System.out.println("Tax (" + (TAX_RATE * 100) + "%): " + String.format("%.2f", taxAmount));
        System.out.println("Deduction: " + String.format("%.2f", deduction));
        System.out.println("Net Salary: " + String.format("%.2f", netSalary));
    }
}