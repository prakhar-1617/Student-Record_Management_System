package exception;

/**
 * Custom exception for validation errors.
 * Demonstrates: Inheritance (extends Exception)
 */
public class ValidationException extends Exception {

    public ValidationException(String message) {
        super(message);
    }

    public ValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}
