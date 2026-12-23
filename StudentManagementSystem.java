
import java.util.List;
import java.util.Scanner;

public class StudentManagementSystem {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("     STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    viewAllStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);

        scanner.close();
    }

    private static void addStudent() {
        System.out.println("\n--- Add Student ---");

        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter course: ");
        String course = scanner.nextLine().trim();

        System.out.print("Enter age: ");
        int age = readInt();

        if (name.isEmpty() || email.isEmpty() || course.isEmpty()
                || age <= 0) {
            System.out.println("Please enter valid student details.");
            return;
        }

        Student student = new Student(0, name, email, course, age);
        studentDAO.addStudent(student);
    }

    private static void viewAllStudents() {
        System.out.println("\n--- All Students ---");

        List<Student> students = studentDAO.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student student : students) {
            student.displayDetails();
            System.out.println("------------------------");
        }
    }

    private static void searchStudent() {
        System.out.print("\nEnter Student ID: ");
        int id = readInt();

        Student student = studentDAO.getStudentById(id);

        if (student != null) {
            student.displayDetails();
        } else {
            System.out.println("Student not found.");
        }
    }

    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");

        System.out.print("Enter Student ID: ");
        int id = readInt();

        Student existing = studentDAO.getStudentById(id);

        if (existing == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter new name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter new email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Enter new course: ");
        String course = scanner.nextLine().trim();

        System.out.print("Enter new age: ");
        int age = readInt();

        if (name.isEmpty() || email.isEmpty() || course.isEmpty()
                || age <= 0) {
            System.out.println("Please enter valid details.");
            return;
        }

        Student updated = new Student(id, name, email, course, age);
        studentDAO.updateStudent(updated);
    }

    private static void deleteStudent() {
        System.out.print("\nEnter Student ID to delete: ");
        int id = readInt();

        studentDAO.deleteStudent(id);
    }

    private static int readInt() {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }
}
