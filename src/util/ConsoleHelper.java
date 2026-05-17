package util;

import model.Student;

import java.util.List;

/**
 * Handles all formatted console output (table rendering, messages).
 */
public class ConsoleHelper {

    private ConsoleHelper() {}

    private static final int TABLE_WIDTH = 100;

    // ── Menu ──────────────────────────────────────────────────────

    public static void printWelcome() {
        System.out.println("\n" + Constants.LINE_BORDER);
        System.out.println("║       STUDENT RECORD MANAGEMENT SYSTEM       ║");
        System.out.println("║            v" + Constants.VERSION + "  |  " + Constants.AUTHOR + "            ║");
        System.out.println(Constants.LINE_BOTTOM);
    }

    public static void printMenu() {
        System.out.println("\n" + Constants.LINE_BORDER);
        System.out.println("║              MAIN MENU                       ║");
        System.out.println(Constants.LINE_MID);
        System.out.println("║  1.  Add New Student                         ║");
        System.out.println("║  2.  View All Students                       ║");
        System.out.println("║  3.  Search Student by ID                    ║");
        System.out.println("║  4.  Search Student by Name                  ║");
        System.out.println("║  5.  Search Student by Department            ║");
        System.out.println("║  6.  Update Student Record                   ║");
        System.out.println("║  7.  Delete Student Record                   ║");
        System.out.println("║─────────────────────────────────────────────║");
        System.out.println("║  8.  View Topper                             ║");
        System.out.println("║  9.  Department Statistics                   ║");
        System.out.println("║─────────────────────────────────────────────║");
        System.out.println("║  0.  Exit                                    ║");
        System.out.println(Constants.LINE_BOTTOM);
        System.out.print("  Enter your choice: ");
    }

    // ── Table Rendering ───────────────────────────────────────────

    public static void printStudentList(List<Student> students) {
        if (students == null || students.isEmpty()) {
            printWarning("No student records found.");
            return;
        }
        printTableHeader();
        for (Student s : students) printTableRow(s);
        printTableFooter();
        System.out.printf("  Total records: %d%n", students.size());
    }

    private static void printTableHeader() {
        System.out.println("\n" + sep(TABLE_WIDTH));
        System.out.printf("| %-4s | %-20s | %-25s | %-10s | %-4s | %-7s | %-5s | %-12s |%n",
                "ID", "Name", "Email", "Dept", "Year", "Marks", "Grade", "Contact");
        System.out.println(sep(TABLE_WIDTH));
    }

    private static void printTableRow(Student s) {
        System.out.printf("| %-4d | %-20s | %-25s | %-10s | %-4d | %-7.2f | %-5s | %-12s |%n",
                s.getStudentId(),
                clip(s.getName(), 20),
                clip(s.getEmail(), 25),
                clip(s.getDepartment(), 10),
                s.getYearOfStudy(),
                s.getMarks(),
                s.getGrade(),
                s.getContact());
    }

    private static void printTableFooter() {
        System.out.println(sep(TABLE_WIDTH));
    }

    public static void printStudentDetail(Student s) {
        System.out.println("\n" + sep(48));
        System.out.println("  STUDENT DETAILS");
        System.out.println(sep(48));
        System.out.printf("  %-16s : %d%n",    "Student ID",    s.getStudentId());
        System.out.printf("  %-16s : %s%n",    "Name",          s.getName());
        System.out.printf("  %-16s : %s%n",    "Email",         s.getEmail());
        System.out.printf("  %-16s : %s%n",    "Department",    s.getDepartment());
        System.out.printf("  %-16s : %d%n",    "Year of Study", s.getYearOfStudy());
        System.out.printf("  %-16s : %.2f%n",  "Marks",         s.getMarks());
        System.out.printf("  %-16s : %s%n",    "Grade",         s.getGrade());
        System.out.printf("  %-16s : %s%n",    "Contact",       s.getContact());
        if (s.getCreatedAt() != null)
            System.out.printf("  %-16s : %s%n", "Created At",  s.getCreatedAt());
        System.out.println(sep(48));
    }

    public static void printDeptStatsHeader() {
        System.out.println("\n" + sep(68));
        System.out.printf("| %-15s | %-10s | %-10s | %-10s | %-10s |%n",
                "Department", "Students", "Avg Marks", "Max Marks", "Min Marks");
        System.out.println(sep(68));
    }

    public static void printDeptStatsRow(String dept, int count,
                                         double avg, double max, double min) {
        System.out.printf("| %-15s | %-10d | %-10.2f | %-10.2f | %-10.2f |%n",
                dept, count, avg, max, min);
    }

    public static void printDeptStatsFooter() {
        System.out.println(sep(68));
    }

    // ── Messages ──────────────────────────────────────────────────

    public static void printSuccess(String msg) { System.out.println("\n  ✅  " + msg); }
    public static void printError(String msg)   { System.out.println("\n  ❌  " + msg); }
    public static void printWarning(String msg) { System.out.println("\n  ⚠️   " + msg); }
    public static void printInfo(String msg)    { System.out.println("\n  ℹ️   " + msg); }

    // ── Helpers ───────────────────────────────────────────────────

    public static String sep(int len) {
        return "+" + "-".repeat(len - 2) + "+";
    }

    private static String clip(String s, int max) {
        if (s == null) return "";
        return s.length() > max ? s.substring(0, max - 1) + "…" : s;
    }
}
