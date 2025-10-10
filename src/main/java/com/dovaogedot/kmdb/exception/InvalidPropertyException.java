package com.dovaogedot.kmdb.exception;

import java.io.IOException;

import com.fasterxml.jackson.annotation.JsonIncludeProperties;

import lombok.Getter;

/**
 * Provided value is invalid for that property.
 * 
 * @param property the name of property or field
 * @param reason   why the provided value is not valid
 */
@Getter
@JsonIncludeProperties({ "property", "reason" })
public class InvalidPropertyException extends IOException {

    /**
     * Name of the property or field that caused the exception.
     */
    final String property;

    /**
     * Reason why the provided value is not valid.
     */
    final String reason;

    public InvalidPropertyException(String property, String reason) {
        super("property '" + property + "' is invalid: " + reason + "");
        this.property = property;
        this.reason = reason;
    }

}