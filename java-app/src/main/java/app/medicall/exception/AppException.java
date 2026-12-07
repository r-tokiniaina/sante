package app.medicall.exception;

public class AppException extends Exception {

    public AppException(String message) {
        super(message);
    }

    public AppException(Exception e) {
        super(e.getMessage(), (e instanceof AppException) ? null : e);
    }
}
