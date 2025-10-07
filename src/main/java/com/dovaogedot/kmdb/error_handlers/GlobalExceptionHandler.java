package com.dovaogedot.kmdb.error_handlers;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.dovaogedot.kmdb.exceptions.ConflictingResourceException;
import com.dovaogedot.kmdb.exceptions.RelationExistsException;
import com.dovaogedot.kmdb.exceptions.ResourceNotFoundException;
import com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException;

/**
 * Handles errors
 */
@RestControllerAdvice
public class GlobalExceptionHandler implements ErrorController {

    /**
     * Handles {@link NoResourceFoundException}
     */
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<String> handleNoResourceFound(NoResourceFoundException ex) {
        var problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                "Resource does not exist");

        return ResponseEntity.of(problem).build();
    }

    /**
     * Handles incorrect request body types
     */
    @ExceptionHandler(UnrecognizedPropertyException.class)
    public ResponseEntity<String> handleUnrecognizedProperty(UnrecognizedPropertyException ex) {
        var field = ex.getPropertyName();

        var problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Unknown property: " + field);

        return ResponseEntity.of(problem).build();
    }

    /**
     * Handles {@link ConflictingResourceExceptio}
     */
    @ExceptionHandler(ConflictingResourceException.class)
    public ResponseEntity<String> handleResourceExists(ConflictingResourceException ex) {
        var reason = ex.getMessage();

        var problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT,
                reason);

        problem.setProperty("conflictingResourceId", ex.getOtherResourceId());

        return ResponseEntity.of(problem).build();
    }

    /**
     * Handles {@link ResourceNotFoundException}
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleResourceNotFound(ResourceNotFoundException ex) {
        var message = ex.getMessage();

        var problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                message);

        return ResponseEntity.of(problem).build();
    }

    /**
     * Handles {@link RelationExistsException}
     */
    @ExceptionHandler(RelationExistsException.class)
    public ResponseEntity<String> handleRelationExistsException(RelationExistsException ex) {
        var message = ex.getMessage();

        var problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT,
                message);

        return ResponseEntity.of(problem).build();
    }
}
