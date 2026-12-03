package exceptions;

/**
 * Custom checked exception thrown when an invalid menu choice is submitted.
 *
 * @author Dipanka
 */
public class InvalidOptionException extends Exception {

    /**
     * Constructs an InvalidOptionException with no detail message.
     */
    public InvalidOptionException() {
        super();
    }

    /**
     * Constructs an InvalidOptionException with the given detail message.
     *
     * @param message describes why the option was invalid.
     */
    public InvalidOptionException(String message) {
        super(message);
    }

    /**
     * Constructs an InvalidOptionException with a detail message and an underlying cause.
     *
     * @param message describes why the option was invalid.
     * @param cause the original exception that triggered this one.
     */
    public InvalidOptionException(String message, Throwable cause) {
        super(message, cause);
    }
}