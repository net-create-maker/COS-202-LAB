//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 6.6

class Student {
    private String name;
    private int id;
    private double score;

    public Student(String name, int id, double score) {
        this.name = name;
        this.id = id;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public double getScore() {
        return score;
    }

    @Override
    public String toString() {
        return "Student [ID=" + id + ", Name=" + name + ", Score=" + score + "]";
    }
}

public class ClassList {
    public static void main(String[] args) {
        // Store 10 students in an array
        Student[] students = new Student[10];
        students[0] = new Student("Alice Johnson", 1001, 88.5);
        students[1] = new Student("Bob Smith", 1002, 74.0);
        students[2] = new Student("Charlie Brown", 1003, 92.0);
        students[3] = new Student("Diana Prince", 1004, 96.5);
        students[4] = new Student("Ethan Hunt", 1005, 81.0);
        students[5] = new Student("Fiona Gallagher", 1006, 69.5);
        students[6] = new Student("George Miller", 1007, 85.0);
        students[7] = new Student("Hannah Abbott", 1008, 91.5);
        students[8] = new Student("Ian Wright", 1009, 77.0);
        students[9] = new Student("Julia Roberts", 1010, 89.0);

        // Initialize tracking variables using the first student
        Student topStudent = students[0];
        double totalScore = 0;

        // Loop through the array to sum scores and find the highest
        for (int i = 0; i < students.length; i++) {
            totalScore += students[i].getScore();

            if (students[i].getScore() > topStudent.getScore()) {
                topStudent = students[i];
            }
        }

        // Calculate average
        double averageScore = totalScore / students.length;

        // Print results
        System.out.println("Highest Scoring Student: " + topStudent);
        System.out.printf("Class Average Score: %.2f%n", averageScore);
    }
}
