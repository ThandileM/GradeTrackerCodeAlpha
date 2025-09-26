import java.util.ArrayList;

public class StudentGradeTracker {
    private final ArrayList<Student> students;

    public StudentGradeTracker() {
        students = new ArrayList<>();
    }

    public static void main(String[] args) {
        StudentGradeTracker tracker = new StudentGradeTracker();
        tracker.run();
    }

    public void run() {
        System.out.println("Welcome to Student Grade Tracker!");

        while (true) {
            Menu.displayMainMenu();
            int choice = Menu.getIntInput("Choose an option (1-5): ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addGradeToStudent();
                case 3 -> displayAllStudents();
                case 4 -> displayClassStatistics();
                case 5 -> {
                    System.out.println("Thank you for using Student Grade Tracker!");
                    return;
                }
                default -> System.out.println("Invalid choice! Please choose 1-5.");
            }
        }
    }

    private void addStudent() {
        String name = Menu.getStringInput("Enter student name: ");
        int id = Menu.getIntInput("Enter student ID: ");

// Check if ID already exists
        for (Student student : students) {
            if (student.getId() == id) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        students.add(new Student(name, id));
        System.out.println("Student added successfully!");
    }

    private void addGradeToStudent() {
        if (students.isEmpty()) {
            System.out.println("No students available. Please add a student first.");
            return;
        }

        int id = Menu.getIntInput("Enter student ID: ");
        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        double grade = Menu.getDoubleInput("Enter grade (0-100): ");
        if (grade >= 0 && grade <= 100) {
            student.addGrade(grade);
            System.out.println("Grade added successfully!");
        } else {
            System.out.println("Invalid grade! Grade must be between 0 and 100.");
        }
    }

    private void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\n=== ALL STUDENTS SUMMARY ===");
        for (Student student : students) {
            System.out.println(student.getGradeSummary());
        }
        System.out.println("============================");
    }

    private void displayClassStatistics() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        double classHighest = Double.MIN_VALUE;
        double classLowest = Double.MAX_VALUE;
        int totalGrades = 0;

        for (Student student : students) {
            if (!student.getGrades().isEmpty()) {
                if (student.getHighestGrade() > classHighest) {
                    classHighest = student.getHighestGrade();
                }
                if (student.getLowestGrade() < classLowest) {
                    classLowest = student.getLowestGrade();
                }
                totalGrades += student.getGrades().size();
            }
        }

        double classAverage = students.stream()
                .filter(s -> !s.getGrades().isEmpty())
                .mapToDouble(Student::calculateAverage)
                .average()
                .orElse(0.0);

        System.out.println("\n=== CLASS STATISTICS ===");
        System.out.printf("Number of students: %d%n", students.size());
        System.out.printf("Total grades recorded: %d%n", totalGrades);
        System.out.printf("Class average: %.2f%n", classAverage);
        System.out.printf("Highest grade in class: %.2f%n", classHighest);
        System.out.printf("Lowest grade in class: %.2f%n", classLowest);
        System.out.println("========================");
    }

    private Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }
}