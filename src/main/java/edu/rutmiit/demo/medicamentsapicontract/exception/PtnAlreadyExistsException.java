package edu.rutmiit.demo.medicamentsapicontract.exception;

public class PtnAlreadyExistsException extends RuntimeException {
    public PtnAlreadyExistsException(String message) {
        super(message);
    }

    public PtnAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }
}