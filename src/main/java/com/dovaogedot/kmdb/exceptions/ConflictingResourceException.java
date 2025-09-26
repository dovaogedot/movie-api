package com.dovaogedot.kmdb.exceptions;

public class ConflictingResourceException extends Throwable {
    private final long otherResourceId;
    private final String conflictReason;
    
    public ConflictingResourceException(long otherResourceId, String conflictReason) {
        super();
        
        this.otherResourceId = otherResourceId;
        this.conflictReason = conflictReason;
    }

    public long getOtherResourceId() { return otherResourceId; }

    public String getConflictReason() { return conflictReason; }
}
