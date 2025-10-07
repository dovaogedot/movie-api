package com.dovaogedot.kmdb.error_handlers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.dovaogedot.kmdb.exceptions.DeserializationException;

import jakarta.validation.ConstraintViolationException;

/**
 * Handles validation errors
 */
@RestControllerAdvice
public class ValidationErrorHandler {

    /**
     * {@link ConstraintViolationException}: when validating JPA entities.
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<String> handleConstraintViolation(ConstraintViolationException ex) {
        var violations = ValidationError.from(ex);
        return createResponse(violations);
    }

    /**
     * {@link MethodArgumentNotValidException}: when validating DTOs.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        var violations = ValidationError.from(ex);
        return createResponse(violations);
    }

    /**
     * {@link DeserializationException}: when JSON deserialization of request fails.
     */
    @ExceptionHandler(DeserializationException.class)
    public ResponseEntity<String> handleDeserializationException(DeserializationException ex) {
        var violations = ValidationError.from(ex);
        return createResponse(violations);
    }

    /**
     * Creates 409 response with list of validation error details.
     * 
     * @param errors list of validation errors to include in body
     * @return response
     */
    private ResponseEntity<String> createResponse(List<ValidationError> errors) {
        var problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Object validation failed. See 'violations' for more details");
        problem.setProperty("violations", errors);

        return ResponseEntity.of(problem).build();
    }

}
