package com.dovaogedot.kmdb.exceptions;

/**
 * Unable to delete entity due to it having relationship with one or more entities
 */
public class RelationExistsException extends RuntimeException {
    
    public RelationExistsException(String message) {
        super(message);
    }

    public RelationExistsException() {
        this("Cannot delete the resource because it has existing relationship with another resource");
    }

}
