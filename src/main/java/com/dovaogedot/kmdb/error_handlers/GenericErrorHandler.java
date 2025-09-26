package com.dovaogedot.kmdb.error_handlers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.dovaogedot.kmdb.exceptions.ConflictingResourceException;
import com.dovaogedot.kmdb.exceptions.ResourceNotFoundException;
import com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException;

@RestControllerAdvice
public class GenericErrorHandler {

    @ExceptionHandler(UnrecognizedPropertyException.class)
    public ResponseEntity<String> handleUnrecognizedProperty(UnrecognizedPropertyException ex) {
        var field = ex.getPropertyName();

        var problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Unknown property: " + field);

        return ResponseEntity.of(problem).build();
    }


    @ExceptionHandler(ConflictingResourceException.class)
    public ResponseEntity<String> handleResourceExists(ConflictingResourceException ex) {
        var reason = ex.getConflictReason();

        var problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT,
                reason);

        problem.setProperty("conflictingResourceId", ex.getOtherResourceId());

        return ResponseEntity.of(problem).build();
    }


    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleResourceNotFound(ResourceNotFoundException ex) {
        return ResponseEntity.notFound().build();
    }

}
