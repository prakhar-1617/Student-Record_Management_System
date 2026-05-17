package dao;

import db.DatabaseConnection;
import model.Student;
import util.ConsoleHelper;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implements StudentDAO with JDBC.
 * Demonstrates: Polymorphism (runtime method dispatch via interface)
 * Uses PreparedStatement throughout — SQL-injection safe.
 * Uses try-with-resources — no resource leaks.
 */
public class StudentDAOImpl implements StudentDAO {

    private final Connection conn;

    public StudentDAOImpl() {
        this.conn = DatabaseConnection.getConnection();
    }

    // ── CREATE ────────────────────────────────────────────────────

    @Override
    public boolean addStudent(Student s) {
        String sql = "INSERT INTO students (name, email, department, year_of_study, marks, contact) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getDepartment());
            ps.setInt   (4, s.getYearOfStudy());
            ps.setDouble(5, s.getMarks());
            ps.setString(6, s.getContact());
            return ps.executeUpdate() > 0;
        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("  ❌  Duplicate email: " + s.getEmail());
            return false;
        } catch (SQLException e) {
            System.err.println("  ❌  addStudent error: " + e.getMessage());
            return false;
        }
    }

    // ── READ ──────────────────────────────────────────────────────

    @Override
    public Student getStudentById(int id) {
        String sql = "SELECT * FROM students WHERE student_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        } catch (SQLException e) {
            System.err.println("  ❌  getStudentById error: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY student_id DESC";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.err.println("  ❌  getAllStudents error: " + e.getMessage());
        }
        return list;
    }

    @Override
    public List<Student> searchByName(String name) {
        return searchBy("name", name);
    }

    @Override
    public List<Student> searchByDepartment(String department) {
        return searchBy("department", department);
    }

    private List<Student> searchBy(String column, String value) {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE " + column + " LIKE ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + value + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.err.println("  ❌  searchBy error: " + e.getMessage());
        }
        return list;
    }

    @Override
    public boolean emailExists(String email) {
        String sql = "SELECT COUNT(*) FROM students WHERE email = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("  ❌  emailExists error: " + e.getMessage());
        }
        return false;
    }

    // ── UPDATE ────────────────────────────────────────────────────

    @Override
    public boolean updateStudent(Student s) {
        String sql = "UPDATE students SET name=?, email=?, department=?, "
                   + "year_of_study=?, marks=?, contact=? WHERE student_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getDepartment());
            ps.setInt   (4, s.getYearOfStudy());
            ps.setDouble(5, s.getMarks());
            ps.setString(6, s.getContact());
            ps.setInt   (7, s.getStudentId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("  ❌  updateStudent error: " + e.getMessage());
            return false;
        }
    }

    // ── DELETE ────────────────────────────────────────────────────

    @Override
    public boolean deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE student_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("  ❌  deleteStudent error: " + e.getMessage());
            return false;
        }
    }

    // ── ADVANCED QUERIES ──────────────────────────────────────────

    @Override
    public Student getTopper() {
        String sql = "SELECT * FROM students ORDER BY marks DESC LIMIT 1";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) {
            System.err.println("  ❌  getTopper error: " + e.getMessage());
        }
        return null;
    }

    @Override
    public void getDepartmentStats() {
        String sql = "SELECT department, COUNT(*) AS total, AVG(marks) AS avg_m, "
                   + "MAX(marks) AS max_m, MIN(marks) AS min_m "
                   + "FROM students GROUP BY department ORDER BY department";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            ConsoleHelper.printDeptStatsHeader();
            while (rs.next()) {
                ConsoleHelper.printDeptStatsRow(
                        rs.getString("department"),
                        rs.getInt("total"),
                        rs.getDouble("avg_m"),
                        rs.getDouble("max_m"),
                        rs.getDouble("min_m")
                );
            }
            ConsoleHelper.printDeptStatsFooter();
        } catch (SQLException e) {
            System.err.println("  ❌  getDepartmentStats error: " + e.getMessage());
        }
    }

    // ── Mapper ────────────────────────────────────────────────────

    private Student mapRow(ResultSet rs) throws SQLException {
        return new Student(
                rs.getInt("student_id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("department"),
                rs.getInt("year_of_study"),
                rs.getDouble("marks"),
                rs.getString("contact"),
                rs.getString("created_at"),
                rs.getString("updated_at")
        );
    }
}
