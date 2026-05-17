package util;

import exception.ValidationException;

/**
 * Validates all user inputs before they reach the DAO layer.
 */
public class InputValidator {

    private InputValidator() {}

    public static void validateName(String name) throws ValidationException {
        if (name == null || name.trim().isEmpty())
            throw new ValidationException("Name cannot be empty.");
        if (name.trim().length() < 2 || name.trim().length() > 100)
            throw new ValidationException("Name must be between 2 and 100 characters.");
        if (!name.matches("[a-zA-Z ]+"))
            throw new ValidationException("Name can only contain letters and spaces.");
    }

    public static void validateEmail(String email) throws ValidationException {
        if (email == null || email.trim().isEmpty())
            throw new ValidationException("Email cannot be empty.");
        if (!email.matches("^[a-zA-Z0-9._%+\\-]+@[a-zA-Z0-9.\\-]+\\.[a-zA-Z]{2,}$"))
            throw new ValidationException("Invalid email format. Example: user@domain.com");
    }

    public static void validateDepartment(String dept) throws ValidationException {
        if (dept == null || dept.trim().isEmpty())
            throw new ValidationException("Department cannot be empty.");
        if (dept.trim().length() > 50)
            throw new ValidationException("Department name too long (max 50 chars).");
    }

    public static void validateYearOfStudy(int year) throws ValidationException {
        if (year < 1 || year > 4)
            throw new ValidationException("Year of study must be between 1 and 4.");
    }

    public static void validateMarks(double marks) throws ValidationException {
        if (marks < 0 || marks > 100)
            throw new ValidationException("Marks must be between 0 and 100.");
    }

    public static void validateContact(String contact) throws ValidationException {
        if (contact == null || contact.trim().isEmpty())
            throw new ValidationException("Contact cannot be empty.");
        if (!contact.matches("^[0-9]{10,15}$"))
            throw new ValidationException("Contact must be 10–15 digits only.");
    }

    /** Safely parse int, throwing ValidationException on failure */
    public static int parseIntSafe(String input, String fieldName) throws ValidationException {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new ValidationException(fieldName + " must be a valid integer.");
        }
    }

    /** Safely parse double, throwing ValidationException on failure */
    public static double parseDoubleSafe(String input, String fieldName) throws ValidationException {
        try {
            return Double.parseDouble(input.trim());
        } catch (NumberFormatException e) {
            throw new ValidationException(fieldName + " must be a valid number.");
        }
    }
}
