package ru.vasiliev.mysecondtestappspringboot.exception;

public class ValidationFailedException extends Exception {
    public ValidationFailedException(String message) {
        super(message);
    }
}