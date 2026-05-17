package service;

import dao.StudentDAO;
import dao.StudentDAOImpl;
import exception.ValidationException;
import model.Student;
import util.InputValidator;

import java.util.List;

/**
 * Business logic layer between Main and DAO.
 * Validates inputs, checks business rules, delegates to DAO.
 * Demonstrates: Clean separation of concerns (Service Layer Pattern)
 */
public class StudentService {

    private final StudentDAO dao;

    public StudentService() {
        this.dao = new StudentDAOImpl();
    }

    // ── ADD ───────────────────────────────────────────────────────

    public boolean addStudent(String name, String email, String department,
                              int yearOfStudy, double marks, String contact)
            throws ValidationException {

        InputValidator.validateName(name);
        InputValidator.validateEmail(email);
        InputValidator.validateDepartment(department);
        InputValidator.validateYearOfStudy(yearOfStudy);
        InputValidator.validateMarks(marks);
        InputValidator.validateContact(contact);

        if (dao.emailExists(email))
            throw new ValidationException("Email already registered: " + email);

        Student student = new Student(name.trim(), email.trim(), department.trim(),
                yearOfStudy, marks, contact.trim());
        return dao.addStudent(student);
    }

    // ── GET ───────────────────────────────────────────────────────

    public Student getStudentById(int id) throws ValidationException {
        Student s = dao.getStudentById(id);
        if (s == null)
            throw new ValidationException("No student found with ID: " + id);
        return s;
    }

    public List<Student> getAllStudents() {
        return dao.getAllStudents();
    }

    public List<Student> searchByName(String name) {
        return dao.searchByName(name);
    }

    public List<Student> searchByDepartment(String dept) {
        return dao.searchByDepartment(dept);
    }

    // ── UPDATE ────────────────────────────────────────────────────

    public boolean updateStudent(int id, String name, String email, String department,
                                 int yearOfStudy, double marks, String contact)
            throws ValidationException {

        Student existing = getStudentById(id); // throws if not found

        InputValidator.validateName(name);
        InputValidator.validateEmail(email);
        InputValidator.validateDepartment(department);
        InputValidator.validateYearOfStudy(yearOfStudy);
        InputValidator.validateMarks(marks);
        InputValidator.validateContact(contact);

        // Only check email conflict if it changed
        if (!existing.getEmail().equalsIgnoreCase(email.trim()) && dao.emailExists(email.trim()))
            throw new ValidationException("Email already in use: " + email);

        Student updated = new Student(id, name.trim(), email.trim(), department.trim(),
                yearOfStudy, marks, contact.trim());
        return dao.updateStudent(updated);
    }

    // ── DELETE ────────────────────────────────────────────────────

    public boolean deleteStudent(int id) throws ValidationException {
        getStudentById(id); // throws if not found
        return dao.deleteStudent(id);
    }

    // ── ADVANCED ──────────────────────────────────────────────────

    public Student getTopper() throws ValidationException {
        Student s = dao.getTopper();
        if (s == null)
            throw new ValidationException("No students in the database yet.");
        return s;
    }

    public void getDepartmentStats() {
        dao.getDepartmentStats();
    }
}
