import exception.ValidationException;
import model.Student;
import service.StudentService;
import util.ConsoleHelper;
import util.InputValidator;

import java.util.List;
import java.util.Scanner;

import db.DatabaseConnection;

/**
 * Entry point — Menu-driven console application.
 * Flow: Main → StudentService → StudentDAO → MySQL
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService service = new StudentService();

    public static void main(String[] args) {
        ConsoleHelper.printWelcome();

        int choice = -1;
        do {
            ConsoleHelper.printMenu();
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                ConsoleHelper.printError("Please enter a number between 0 and 9.");
                continue;
            }

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> searchById();
                case 4 -> searchByName();
                case 5 -> searchByDepartment();
                case 6 -> updateStudent();
                case 7 -> deleteStudent();
                case 8 -> viewTopper();
                case 9 -> viewDepartmentStats();
                case 0 -> DatabaseConnection.closeConnection();
                default -> ConsoleHelper.printError("Invalid option. Choose 0–9.");
            }
        } while (choice != 0);
    }

    // ── 1. ADD ────────────────────────────────────────────────────

    private static void addStudent() {
        System.out.println("\n  ─── ADD NEW STUDENT ───");
        try {
            System.out.print("  Name         : ");
            String name = scanner.nextLine();

            System.out.print("  Email        : ");
            String email = scanner.nextLine();

            System.out.print("  Department   : ");
            String dept = scanner.nextLine();

            System.out.print("  Year (1-4)   : ");
            int year = InputValidator.parseIntSafe(scanner.nextLine(), "Year");

            System.out.print("  Marks (0-100): ");
            double marks = InputValidator.parseDoubleSafe(scanner.nextLine(), "Marks");

            System.out.print("  Contact      : ");
            String contact = scanner.nextLine();

            boolean ok = service.addStudent(name, email, dept, year, marks, contact);
            if (ok)
                ConsoleHelper.printSuccess("Student added successfully!");
            else
                ConsoleHelper.printError("Failed to add student. Try again.");

        } catch (ValidationException e) {
            ConsoleHelper.printError(e.getMessage());
        }
    }

    // ── 2. VIEW ALL ───────────────────────────────────────────────

    private static void viewAllStudents() {
        List<Student> students = service.getAllStudents();
        ConsoleHelper.printStudentList(students);
    }

    // ── 3. SEARCH BY ID ──────────────────────────────────────────

    private static void searchById() {
        System.out.print("\n  Enter Student ID: ");
        try {
            int id = InputValidator.parseIntSafe(scanner.nextLine(), "Student ID");
            Student s = service.getStudentById(id);
            ConsoleHelper.printStudentDetail(s);
        } catch (ValidationException e) {
            ConsoleHelper.printError(e.getMessage());
        }
    }

    // ── 4. SEARCH BY NAME ─────────────────────────────────────────

    private static void searchByName() {
        System.out.print("\n  Enter name to search: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            ConsoleHelper.printWarning("Search term cannot be empty.");
            return;
        }
        ConsoleHelper.printStudentList(service.searchByName(name));
    }

    // ── 5. SEARCH BY DEPARTMENT ───────────────────────────────────

    private static void searchByDepartment() {
        System.out.print("\n  Enter department to search: ");
        String dept = scanner.nextLine().trim();
        if (dept.isEmpty()) {
            ConsoleHelper.printWarning("Department cannot be empty.");
            return;
        }
        ConsoleHelper.printStudentList(service.searchByDepartment(dept));
    }

    // ── 6. UPDATE ─────────────────────────────────────────────────

    private static void updateStudent() {
        System.out.print("\n  Enter Student ID to update: ");
        try {
            int id = InputValidator.parseIntSafe(scanner.nextLine(), "Student ID");
            Student existing = service.getStudentById(id);
            ConsoleHelper.printStudentDetail(existing);

            System.out.println("\n  Press ENTER to keep the current value.");

            System.out.printf("  Name [%s]: ", existing.getName());
            String name = scanner.nextLine().trim();
            if (name.isEmpty())
                name = existing.getName();

            System.out.printf("  Email [%s]: ", existing.getEmail());
            String email = scanner.nextLine().trim();
            if (email.isEmpty())
                email = existing.getEmail();

            System.out.printf("  Department [%s]: ", existing.getDepartment());
            String dept = scanner.nextLine().trim();
            if (dept.isEmpty())
                dept = existing.getDepartment();

            System.out.printf("  Year [%d]: ", existing.getYearOfStudy());
            String yearStr = scanner.nextLine().trim();
            int year = yearStr.isEmpty()
                    ? existing.getYearOfStudy()
                    : InputValidator.parseIntSafe(yearStr, "Year");

            System.out.printf("  Marks [%.2f]: ", existing.getMarks());
            String marksStr = scanner.nextLine().trim();
            double marks = marksStr.isEmpty()
                    ? existing.getMarks()
                    : InputValidator.parseDoubleSafe(marksStr, "Marks");

            System.out.printf("  Contact [%s]: ", existing.getContact());
            String contact = scanner.nextLine().trim();
            if (contact.isEmpty())
                contact = existing.getContact();

            boolean ok = service.updateStudent(id, name, email, dept, year, marks, contact);
            if (ok)
                ConsoleHelper.printSuccess("Student updated successfully!");
            else
                ConsoleHelper.printError("Update failed. Try again.");

        } catch (ValidationException e) {
            ConsoleHelper.printError(e.getMessage());
        }
    }

    // ── 7. DELETE ─────────────────────────────────────────────────

    private static void deleteStudent() {
        System.out.print("\n  Enter Student ID to delete: ");
        try {
            int id = InputValidator.parseIntSafe(scanner.nextLine(), "Student ID");
            Student s = service.getStudentById(id);
            ConsoleHelper.printStudentDetail(s);

            System.out.print("\n  ⚠️  Confirm delete? Type 'yes' to proceed: ");
            String confirm = scanner.nextLine().trim();

            if (confirm.equalsIgnoreCase("yes")) {
                boolean ok = service.deleteStudent(id);
                if (ok)
                    ConsoleHelper.printSuccess("Student deleted successfully!");
                else
                    ConsoleHelper.printError("Delete failed. Try again.");
            } else {
                ConsoleHelper.printInfo("Delete cancelled.");
            }
        } catch (ValidationException e) {
            ConsoleHelper.printError(e.getMessage());
        }
    }

    // ── 8. TOPPER ─────────────────────────────────────────────────

    private static void viewTopper() {
        try {
            Student topper = service.getTopper();
            System.out.println("\n  🏆  TOP PERFORMING STUDENT");
            ConsoleHelper.printStudentDetail(topper);
        } catch (ValidationException e) {
            ConsoleHelper.printError(e.getMessage());
        }
    }

    // ── 9. DEPARTMENT STATS ───────────────────────────────────────

    private static void viewDepartmentStats() {
        System.out.println("\n  📊  DEPARTMENT-WISE STATISTICS");
        service.getDepartmentStats();
    }
}
