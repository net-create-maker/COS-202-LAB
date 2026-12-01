//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 2.1


public class TemperatureConverter {
    public static void main(String[] args) {
        double celsius = 36.6;

        // Correct calculation using floating-point division (9.0 / 5 = 1.8)
        double FahrenheitCorrect = celsius * 9.0 / 5 + 32;

        // Incorrect calculation using integer division (9 / 5 = 1)
        double FahrenheitIntegerDiv = celsius * (9 / 5) + 32;

        System.out.println("Celcius: " + celsius + " °C");
        System.out.println("Fahrenheit (using 9.0 / 5): " + FahrenheitCorrect + " °F");
        System.out.println("Fahrenheit (using 9 / 5): " + FahrenheitIntegerDiv + " °F");
    }
}