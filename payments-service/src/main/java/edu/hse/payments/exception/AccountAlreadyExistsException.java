package edu.hse.payments.exception;
public class AccountAlreadyExistsException extends RuntimeException {
    public AccountAlreadyExistsException(String message) { super(message); }
}