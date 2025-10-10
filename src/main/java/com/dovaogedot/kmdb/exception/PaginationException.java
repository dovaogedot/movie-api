package com.dovaogedot.kmdb.exception;

/**
 * Provided pagination parameters are invalid.
 */
public class PaginationException extends RuntimeException {
    public PaginationException(String message) {
        super(message);
    }
}
