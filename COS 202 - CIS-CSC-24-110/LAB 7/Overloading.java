//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 7.3

public class Overloading {

    // 1. Area of a Square (1 int parameter)
    public static double area(int side) {
        return side * side;
    }

    // 2. Area of a Rectangle (2 double parameters)
    public static double area(double length, double width) {
        return length * width;
    }

    // 3. Area of a Circle (1 double parameter)
    public static double area(double radius) {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {
        // Calls area(int) -> Square
        System.out.println("Area of Square (side = 5): " + area(5));

        // Calls area(double, double) -> Rectangle
        System.out.println("Area of Rectangle (length = 6.5, width = 4.0): " + area(6.5, 4.0));

        // Calls area(double) -> Circle
        System.out.printf("Area of Circle (radius = 3.0): %.2f%n", area(3.0));
    }
}
