package com.dovaogedot.kmdb.exception_handler;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.dovaogedot.kmdb.exception.InvalidPropertyException;

/**
 * Handles validation errors
 */
@RestControllerAdvice
public class ValidationExceptionsHandler {

    /**
     * When validating DTOs with <code>@Valid</code> annotations.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        var errors = ex.getAllErrors().stream()
                .map(e -> switch (e) {
                    case FieldError fe -> new InvalidPropertyException(
                            fe.getField(),
                            fe.getDefaultMessage());
                    default -> new InvalidPropertyException(
                            e.getObjectName(),
                            e.getDefaultMessage());
                })
                .toList();

        var problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Object validation failed. See 'errors' for more details");
        problem.setProperty("errors", errors);

        return ResponseEntity.of(problem).build();
    }

    /**
     * When manual validation failed.
     */
    @ExceptionHandler(InvalidPropertyException.class)
    public ResponseEntity<String> handleInvalidProperty(InvalidPropertyException ex) {
        var problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Object validation failed. See 'errors' for more details");
        problem.setProperty("errors", List.of(ex));

        return ResponseEntity.of(problem).build();
    }

}
