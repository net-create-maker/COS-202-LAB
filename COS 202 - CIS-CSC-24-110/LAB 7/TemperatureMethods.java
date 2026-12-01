//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 7.2

public class TemperatureMethods {

    // Converts Celsius to Fahrenheit
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }

    // Converts Fahrenheit to Celsius
    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

    public static void main(String[] args) {
        // Print table header
        System.out.printf("%-12s | %-12s%n", "Celsius (°C)", "Fahrenheit (°F)");
        System.out.println("-----------------------------");

        // Loop from 0 to 100 in steps of 10
        for (int c = 0; c <= 100; c += 10) {
            double f = celsiusToFahrenheit(c);
            System.out.printf("%-12d | %-12.1f%n", c, f);
        }

        // Quick verification of fahrenheitToCelsius
        System.out.println("\nVerification: 212.0°F = " + fahrenheitToCelsius(212.0) + "°C");
    }
}
