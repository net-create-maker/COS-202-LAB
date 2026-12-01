//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 6.3


class Rectangle {
    // Private instance variables
    private double length;
    private double width;

    // Constructor using setters so initial values are also validated
    public Rectangle(double length, double width) {
        setLength(length);
        setWidth(width);
    }

    // Getters
    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    // Setters with validation
    public void setLength(double length) {
        if (length < 0) {
            System.out.println("Error: Length cannot be negative (" + length + "). Value unchanged.");
        } else {
            this.length = length;
        }
    }

    public void setWidth(double width) {
        if (width < 0) {
            System.out.println("Error: Width cannot be negative (" + width + "). Value unchanged.");
        } else {
            this.width = width;
        }
    }

    // Calculation methods
    public double area() {
        return length * width;
    }

    public double perimeter() {
        return 2 * (length + width);
    }
}

public class Validation {
    public static void main(String[] args) {
        // Create a valid rectangle
        Rectangle rect = new Rectangle(5.0, 3.0);
        System.out.println("Initial dimensions: " + rect.getLength() + " x " + rect.getWidth());

        System.out.println("\n--- Testing Invalid Data ---");
        rect.setLength(-4.0); // Rejected
        rect.setWidth(-2.5); // Rejected

        // Verify values remained unchanged
        System.out.println("Dimensions after invalid updates: " + rect.getLength() + " x " + rect.getWidth());

        System.out.println("\n--- Testing Valid Data ---");
        rect.setLength(8.0); // Accepted
        rect.setWidth(4.0); // Accepted
        System.out.println("Updated dimensions: " + rect.getLength() + " x " + rect.getWidth());
        System.out.println("New Area: " + rect.area());
    }
}
