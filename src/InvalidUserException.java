/**
 * Exception that is thrown whenever a user entered is invalid
 * e.g. null, empty, has commas in the name, already exists, etc.
 *
 * @author Carson Chan, chan517
 * @version 11.26.2025
 */
public class InvalidUserException extends RuntimeException {
    public InvalidUserException(String message) {
        super(message);
    }
    public InvalidUserException() {
        super();
    }
}
