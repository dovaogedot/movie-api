package com.dovaogedot.kmdb.exceptions;

import lombok.Getter;

@Getter
public class DeserializationException extends RuntimeException {
    private final String text;
    private final String propertyName;

    public DeserializationException(String propertyName, String text, String message) {
        super(message);
        this.text = text;
        this.propertyName = propertyName;
    }
}
