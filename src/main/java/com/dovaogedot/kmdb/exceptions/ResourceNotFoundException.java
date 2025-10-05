package com.dovaogedot.kmdb.exceptions;


/**
 * No resource were found that matches requested criteria
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException() {
        this("Resource not found");
    }

}