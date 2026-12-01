//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 6.2

public class Student {
    // Private instance variables
    private String name;
    private int id;
    private double gpa;

    // Constructor
    public Student(String name, int id, double gpa) {
        this.name = name;
        this.id = id;
        this.gpa = gpa;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public double getGpa() {
        return gpa;
    }

    // Overriding toString() for readable object printing
    @Override
    public String toString() {
        return "Student [ID=" + id + ", Name=" + name + ", GPA=" + gpa + "]";
    }

    // Main method inside Student class
    public static void main(String[] args) {
        // Creating five Student objects
        Student s1 = new Student("Joseph Haske", 1001, 3.8);
        Student s2 = new Student("Job Smith", 1002, 3.2);
        Student s3 = new Student("Joseph Ogidi", 1003, 3.9);
        Student s4 = new Student("Diana Prince", 1004, 4.0);
        Student s5 = new Student("JOhn Benjamin", 1005, 3.5);

        // Printing each student
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);
    }
}
