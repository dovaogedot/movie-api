package com.dovaogedot.kmdb.exception_handler;

import org.springframework.data.mapping.PropertyReferenceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.dovaogedot.kmdb.exception.PaginationException;

import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

/**
 * Handles exceptions related to URL parameters.
 */
@RestControllerAdvice
public class UrlExceptionsHandler {

    /**
     * When a query parameter has an invalid type.
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<String> handleMethodArgumentTypeMismatch(MethodArgumentTypeMismatchException ex) {
        var problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Invalid query parameter '" + ex.getValue() + "'"
        );

        return ResponseEntity.of(problem).build();
    }

    /**
     * When a request is made to url that does not exist.
     */
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<String> handleNoResourceFound(NoResourceFoundException ex) {
        var problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                "Resource does not exist");

        return ResponseEntity.of(problem).build();
    }

    /**
     * When sorting by unknown field
     */
    @ExceptionHandler(PropertyReferenceException.class)
    public ResponseEntity<String> handlePropertyReference(PropertyReferenceException ex) {
        var problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Cannot sort by unknown property '" + ex.getPropertyName() + "'");

        return ResponseEntity.of(problem).build();
    }
    
    /**
     * When invalid pagination information was provided.
     */
    @ExceptionHandler(PaginationException.class)
    public ResponseEntity<String> handlePagination(PaginationException ex) {
        var message = ex.getMessage();

        var problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                message);

        return ResponseEntity.of(problem).build();
    }
    
}
