package Oops.ExceptionHandling._3CustomExceptions.validateAge;

public class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}
