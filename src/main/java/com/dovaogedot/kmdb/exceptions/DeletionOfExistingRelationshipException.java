package com.dovaogedot.kmdb.exceptions;

public class DeletionOfExistingRelationshipException extends Throwable {
    private final String fieldName;
    
    public DeletionOfExistingRelationshipException(String fieldName) {
        super();
        
        this.fieldName = fieldName;
    }

    public String getFieldName() { return fieldName; }
}
