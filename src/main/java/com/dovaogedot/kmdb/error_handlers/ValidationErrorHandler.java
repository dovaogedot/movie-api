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

/**
 * Handles validation errors
 */
@RestControllerAdvice
public class ValidationErrorHandler {

    /**
     * {@link ConstraintViolationException}: when validating JPA entities.
     * {@link MethodArgumentNotValidException}: when validating DTOs.
     */
    @ExceptionHandler({
            ConstraintViolationException.class,
            MethodArgumentNotValidException.class
    })
    public ResponseEntity<String> handleConstraintViolation(Exception ex) {
        var violations = createConstraintViolationDetails(ex);
        var response = createResponse(violations);

        return response;
    }

    /**
     * Explanation on why validation failed.
     * 
     * @param property the name of property or field which caused validation error
     * @param received the invalid state received
     * @param reason   why the received state is not valid
     */
    record ConstraintViolationDetail(
            String property,
            Object received,
            String reason) {
    }

    /**
     * Creates 409 response with list of validation error details.
     * 
     * @param errors list of validation errors to include in body
     * @return response
     */
    private ResponseEntity<String> createResponse(List<ConstraintViolationDetail> errors) {
        var problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Object validation failed. See 'violations' for more details");
        problem.setProperty("violations", errors);

        return ResponseEntity.of(problem).build();
    }

    /**
     * Processes exception to retrieve list of all validation errors.
     * 
     * @param exception exception containing validation errors
     * @return list of error details
     * 
     * @implNote handles only {@link ConstraintViolationException} and
     *           {@link MethodArgumentNotValidException}
     * 
     * @throws IllegalArgumentException if unsupported exception type was given
     */
    private List<ConstraintViolationDetail> createConstraintViolationDetails(Exception exception) {
        return switch (exception) {

            case ConstraintViolationException ex ->
                ex.getConstraintViolations().stream()
                        .map(v -> new ConstraintViolationDetail(
                                v.getPropertyPath().toString(),
                                v.getInvalidValue(),
                                v.getMessage()))
                        .toList();

            case MethodArgumentNotValidException ex ->
                ex.getAllErrors().stream()
                        .map(e -> switch (e) {
                            case FieldError fe -> new ConstraintViolationDetail(
                                    fe.getField(),
                                    fe.getRejectedValue(),
                                    fe.getDefaultMessage());
                            default -> new ConstraintViolationDetail(
                                    e.getObjectName(),
                                    e.getCode(),
                                    e.getDefaultMessage());
                        })
                        .toList();

            // should never happen
            default ->
                throw new IllegalArgumentException("Unexpected exception type: " + exception.getClass().getName());
        };
    }

}
