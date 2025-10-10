package com.dovaogedot.kmdb.exception_handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.dovaogedot.kmdb.exception.ConflictingResourceException;
import com.dovaogedot.kmdb.exception.RelationExistsException;
import com.dovaogedot.kmdb.exception.ResourceNotFoundException;

/**
 * Handles custom exceptions.
 */
@RestControllerAdvice
public class CustomExceptionsHandler {

    /**
     * When a resource with specified search criteria was not found.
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
     * When a conflict occurs when trying to create or update a resource.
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
     * When a request was made to delete a resource that has associations with other
     * resources.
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
