package com.dovaogedot.kmdb.exceptions;

import lombok.Getter;


/**
 * Resource cannot exist because iss state conflicts with another one's
 */
public class ConflictingResourceException extends RuntimeException {

    /**
     * Id of resource with which conflict occured
     */
    @Getter
    private final long otherResourceId;

    /**
     * @param otherResourceId id of resource with which conflict occured
     * @param message reason why this is a conflicting state
    */
    public ConflictingResourceException(long otherResourceId, String message) {
        super(message);
        
        this.otherResourceId = otherResourceId;
    }
    
}
