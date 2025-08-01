package lk.jiat.app.exception;

import jakarta.ejb.ApplicationException;

@ApplicationException(rollback = true)
public class InsufficientBalance extends Exception {
    public InsufficientBalance(String message) {
        super(message);
    }
}