//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 6.5


class Student {
    private static int studentCount = 0;

    private String name;
    private int id;
    private double gpa;

    public Student(String name, int id, double gpa) {
        this.name = name;
        this.id = id;
        this.gpa = gpa;
        studentCount++;
    }

    public static int getStudentCount() {
        return studentCount;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public String toString() {
        return "Student [ID=" + id + ", Name=" + name + ", GPA=" + gpa + "]";
    }
}

public class CountingObjects {
    public static void main(String[] args) {
        System.out.println("Initial student count: " + Student.getStudentCount());

        Student s1 = new Student("Alice Johnson", 1001, 3.8);
        Student s2 = new Student("Bob Smith", 1002, 3.2);
        Student s3 = new Student("Charlie Brown", 1003, 3.9);
        Student s4 = new Student("Diana Prince", 1004, 4.0);
        Student s5 = new Student("Ethan Hunt", 1005, 3.5);

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);

        System.out.println("\nTotal Student objects created: " + Student.getStudentCount());
    }
}
