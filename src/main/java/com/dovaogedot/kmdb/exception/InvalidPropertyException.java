package com.dovaogedot.kmdb.exception;

import java.io.IOException;

import com.fasterxml.jackson.annotation.JsonIncludeProperties;

import lombok.Getter;

/**
 * Explanation on why validation failed.
 * 
 * @param property the name of property or field which caused validation error
 * @param received the invalid state received
 * @param reason   why the received state is not valid
 */
@Getter
@JsonIncludeProperties(value = { "property", "reason" })
public class InvalidPropertyException extends IOException {
    private final String property;
    private final String reason;

    public InvalidPropertyException(String property, String reason) {
        super("property '" + property + "' is invalid: " + reason + "");
        this.property = property;
        this.reason = reason;
    }
}