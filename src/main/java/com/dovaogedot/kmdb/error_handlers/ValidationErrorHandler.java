package com.dovaogedot.kmdb.error_handlers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class ValidationErrorHandler {
    
    @ExceptionHandler({
        ConstraintViolationException.class,
        MethodArgumentNotValidException.class
    })
    public ResponseEntity<String> handleConstraintViolation(Exception ex) {
        var violations = createConstraintViolationDetails(ex);
        var response = createResponse(violations);

        return response;
    }


    record ConstraintViolationDetail(
            String property,
            Object received,
            String reason) {
    }
    

    private ResponseEntity<String> createResponse(List<ConstraintViolationDetail> errors) {
        var problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.BAD_REQUEST,
            "Object validation failed. See 'violations' for more details");
        problem.setProperty("violations", errors);

        return ResponseEntity.of(problem).build();
    }


    private List<ConstraintViolationDetail> createConstraintViolationDetails(Exception exception) {
        return switch (exception) {

            case ConstraintViolationException ex -> 
                ex.getConstraintViolations().stream()
                    .map(v -> new ConstraintViolationDetail(
                        v.getPropertyPath().toString(),
                        v.getInvalidValue(),
                        v.getMessage()
                    ))
                    .toList();

            case MethodArgumentNotValidException ex ->
                ex.getAllErrors().stream()
                    .map(e -> switch (e) {
                        case FieldError fe -> new ConstraintViolationDetail(
                            fe.getField(),
                            fe.getRejectedValue(),
                            fe.getDefaultMessage()
                        );
                        default -> new ConstraintViolationDetail(
                            e.getObjectName(),
                            e.getCode(),
                            e.getDefaultMessage()
                        );
                    })
                    .toList();

            default -> 
                throw new IllegalArgumentException("Unexpected exception type: " + exception.getClass().getName());
        };
    }
}
