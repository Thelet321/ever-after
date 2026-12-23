package com.theeverafter.exception;

// A rule violation that isn't a "not found" error - e.g. a table is full, or a seat is already taken.
// GlobalExceptionHandler turns this into a 409 Conflict response.
public class BusinessException extends RuntimeException {
    // Just passes the message up to RuntimeException, which stores it.
    public BusinessException(String message) {
        super(message);
    }
}
