package model;

/**
 * Encapsulates all student data fields.
 * Demonstrates: Encapsulation (private fields + getters/setters)
 */
public class Student {

    private int    studentId;
    private String name;
    private String email;
    private String department;
    private int    yearOfStudy;
    private double marks;
    private String contact;
    private String createdAt;
    private String updatedAt;

    // ── Constructors ──────────────────────────────────────────────

    /** Used when inserting a new student (no ID yet) */
    public Student(String name, String email, String department,
                   int yearOfStudy, double marks, String contact) {
        this.name        = name;
        this.email       = email;
        this.department  = department;
        this.yearOfStudy = yearOfStudy;
        this.marks       = marks;
        this.contact     = contact;
    }

    /** Used when updating an existing student */
    public Student(int studentId, String name, String email, String department,
                   int yearOfStudy, double marks, String contact) {
        this(name, email, department, yearOfStudy, marks, contact);
        this.studentId = studentId;
    }

    /** Used when fetching from DB (includes timestamps) */
    public Student(int studentId, String name, String email, String department,
                   int yearOfStudy, double marks, String contact,
                   String createdAt, String updatedAt) {
        this(studentId, name, email, department, yearOfStudy, marks, contact);
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // ── Grade Calculation ─────────────────────────────────────────

    public String getGrade() {
        if (marks >= 90) return "A+";
        if (marks >= 80) return "A";
        if (marks >= 70) return "B";
        if (marks >= 60) return "C";
        if (marks >= 50) return "D";
        return "F";
    }

    // ── Getters & Setters ─────────────────────────────────────────

    public int    getStudentId()   { return studentId;   }
    public String getName()        { return name;        }
    public String getEmail()       { return email;       }
    public String getDepartment()  { return department;  }
    public int    getYearOfStudy() { return yearOfStudy; }
    public double getMarks()       { return marks;       }
    public String getContact()     { return contact;     }
    public String getCreatedAt()   { return createdAt;   }
    public String getUpdatedAt()   { return updatedAt;   }

    public void setStudentId(int studentId)     { this.studentId   = studentId;   }
    public void setName(String name)            { this.name        = name;        }
    public void setEmail(String email)          { this.email       = email;       }
    public void setDepartment(String department){ this.department  = department;  }
    public void setYearOfStudy(int yearOfStudy) { this.yearOfStudy = yearOfStudy; }
    public void setMarks(double marks)          { this.marks       = marks;       }
    public void setContact(String contact)      { this.contact     = contact;     }

    @Override
    public String toString() {
        return String.format("Student{id=%d, name='%s', dept='%s', year=%d, marks=%.2f, grade='%s'}",
                studentId, name, department, yearOfStudy, marks, getGrade());
    }
}
