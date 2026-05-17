# 🎓 Student Record Management System

A console-based **Student Record Management System** built using **Core Java**, **JDBC**, and **MySQL**.  
Demonstrates full CRUD operations, OOP principles, and clean layered architecture.

---

## 📁 Project Structure

```
StudentRecordManagementSystem/
├── src/
│   ├── Main.java
│   ├── db/DatabaseConnection.java
│   ├── model/Student.java
│   ├── dao/StudentDAO.java
│   ├── dao/StudentDAOImpl.java
│   ├── service/StudentService.java
│   ├── exception/ValidationException.java
│   └── util/
│       ├── InputValidator.java
│       ├── ConsoleHelper.java
│       └── Constants.java
├── resources/db.properties
├── sql/schema.sql
└── lib/   ← Place mysql-connector-java.jar here
```

---

## ⚙️ Setup Instructions

### 1. Prerequisites
- Java 17+
- MySQL 8.x
- [MySQL Connector/J JAR](https://dev.mysql.com/downloads/connector/j/)

### 2. Database Setup
```bash
mysql -u root -p < sql/schema.sql
```

### 3. Configure Credentials
Edit `resources/db.properties`:
```properties
db.url=jdbc:mysql://localhost:3306/student_management_db?useSSL=false&serverTimezone=UTC
db.user=root
db.password=your_password
db.driver=com.mysql.cj.jdbc.Driver
```

### 4. Add JDBC Driver
Place `mysql-connector-java-8.x.jar` into the `lib/` folder.

### 5. Compile & Run

**Windows:**
```bash
javac -cp ".;lib/mysql-connector-java-8.x.jar" -d out src/db/*.java src/model/*.java src/exception/*.java src/util/*.java src/dao/*.java src/service/*.java src/Main.java

java -cp ".;lib/mysql-connector-java-8.x.jar;out" Main
```

**Linux/Mac:**
```bash
javac -cp ".:lib/mysql-connector-java-8.x.jar" -d out src/db/*.java src/model/*.java src/exception/*.java src/util/*.java src/dao/*.java src/service/*.java src/Main.java

java -cp ".:lib/mysql-connector-java-8.x.jar:out" Main
```

---

## ✨ Features

| Feature | Description |
|---|---|
| Add Student | Insert student with full validation |
| View All | Formatted table with all records |
| Search by ID | Exact match lookup |
| Search by Name | Partial match using LIKE |
| Search by Department | Partial match using LIKE |
| Update Record | Field-by-field update (keep or change) |
| Delete Record | Confirmation-gated delete |
| View Topper | Highest marks student |
| Department Stats | Avg / Max / Min marks per department |

---

## 🧠 OOP Concepts Demonstrated

| Concept | Where |
|---|---|
| **Encapsulation** | `Student.java` — private fields + getters/setters |
| **Abstraction** | `StudentDAO.java` — interface contract |
| **Polymorphism** | `StudentDAOImpl.java` — runtime method dispatch |
| **Inheritance** | `ValidationException extends Exception` |
| **Singleton Pattern** | `DatabaseConnection.java` |
| **DAO Pattern** | `dao/` package — separates DB logic |
| **Service Layer** | `StudentService.java` — business rules |

---

## 🛠 Tech Stack

- **Language:** Java SE 17
- **DB Connectivity:** JDBC API
- **Database:** MySQL 8.x
- **Pattern:** DAO + Service + Singleton

---

**Author:** Prakhar Kumar | Dec 2025 – Jan 2026
