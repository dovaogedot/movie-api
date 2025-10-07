package com.dovaogedot.kmdb.utils;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;


import com.dovaogedot.kmdb.exceptions.DeserializationException;
import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;

public class ISO8601LocalDateDeserializer extends JsonDeserializer<LocalDate> {

    @Override
    public LocalDate deserialize(JsonParser p, DeserializationContext ctxt) throws IOException, JacksonException {
        try {
            return LocalDate.parse(p.getText());
        } catch (DateTimeParseException ex) {
            throw new DeserializationException(
                p.currentName(), 
                p.getText(), 
                "must be a valid date in YYYY-MM-DD format");
        }
    }

}
