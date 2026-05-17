package dao;

import model.Student;

import java.util.List;

/**
 * DAO Interface — defines contract for all student DB operations.
 * Demonstrates: Abstraction
 */
public interface StudentDAO {

    boolean       addStudent(Student student);
    boolean       updateStudent(Student student);
    boolean       deleteStudent(int studentId);
    Student       getStudentById(int studentId);
    List<Student> getAllStudents();
    List<Student> searchByName(String name);
    List<Student> searchByDepartment(String department);
    boolean       emailExists(String email);
    Student       getTopper();
    void          getDepartmentStats();
}
