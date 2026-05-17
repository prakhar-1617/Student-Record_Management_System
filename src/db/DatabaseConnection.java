package db;

import util.Constants;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Singleton DB connection manager.
 * Demonstrates: Singleton Design Pattern
 */
public class DatabaseConnection {

    private static Connection connection = null;

    private DatabaseConnection() {} // Prevent direct instantiation

    public static Connection getConnection() {
        if (connection == null) {
            try {
                Properties props = new Properties();
                props.load(new FileInputStream("resources/db.properties"));

                Class.forName(props.getProperty(Constants.DB_DRIVER));
                connection = DriverManager.getConnection(
                        props.getProperty(Constants.DB_URL),
                        props.getProperty(Constants.DB_USER),
                        props.getProperty(Constants.DB_PASSWORD)
                );
                System.out.println("  ✅  Database connected successfully!");
            } catch (SQLException e) {
                System.err.println("  ❌  SQL Error: " + e.getMessage());
                System.exit(1);
            } catch (ClassNotFoundException e) {
                System.err.println("  ❌  JDBC Driver not found: " + e.getMessage());
                System.exit(1);
            } catch (IOException e) {
                System.err.println("  ❌  Cannot read db.properties: " + e.getMessage());
                System.exit(1);
            }
        }
        return connection;
    }

    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("\n  🔒  Database connection closed. Goodbye!");
            } catch (SQLException e) {
                System.err.println("  ❌  Error closing connection: " + e.getMessage());
            }
        }
    }
}
