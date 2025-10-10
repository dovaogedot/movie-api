package com.dovaogedot.kmdb.exception_handler;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException;

/**
 * Handles errors related to parsing request bodies.
 */
@RestControllerAdvice
public class JsonExceptionsHandler {

    /**
     * When invalid value for a property is provided.
     */
    @ExceptionHandler(JsonMappingException.class)
    public ResponseEntity<String> handleHttpMessageNotReadable(JsonMappingException ex) {
        var field = ex.getPath().stream()
                .map(ref -> ref.getIndex() == -1
                        ? ref.getFieldName()
                        : String.valueOf(ref.getIndex())
                )
                .collect(Collectors.joining("/"));

        var problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.BAD_REQUEST,
            "Could not parse value for '" + field + "' field"
        );

        return ResponseEntity.of(problem).build();
    }

    /**
     * When provided JSON is not valid.
     */
    @ExceptionHandler(JsonParseException.class)
    public ResponseEntity<String> handleHttpMessageNotReadable(JsonParseException ex) {
        var problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.BAD_REQUEST,
            "Could not parse provided JSON"
        );

        return ResponseEntity.of(problem).build();
    }

    /**
     * When provided JSON contains an unknown property.
     */
    @ExceptionHandler(UnrecognizedPropertyException.class)
    public ResponseEntity<String> handleDeserializationException(UnrecognizedPropertyException ex) {
        var property = ex.getPath().getLast().getFieldName();
        
        var problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.BAD_REQUEST,
            "Unexpected property '" + property + "'"
        );

        return ResponseEntity.of(problem).build();
    }

}
