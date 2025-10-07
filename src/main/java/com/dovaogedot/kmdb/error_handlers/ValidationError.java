package com.dovaogedot.kmdb.error_handlers;

import java.util.List;

import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import com.dovaogedot.kmdb.exceptions.DeserializationException;
import com.fasterxml.jackson.annotation.JsonIncludeProperties;

import jakarta.validation.ConstraintViolationException;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Explanation on why validation failed.
 * 
 * @param property the name of property or field which caused validation error
 * @param received the invalid state received
 * @param reason   why the received state is not valid
 */
@Getter
@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
@JsonIncludeProperties(value = { "property", "received", "reason" })
class ValidationError extends RuntimeException {
    private final String property;
    private final Object received;
    private final String reason;

    /**
     * Extracts errors from {@link ConstraintViolationException} and converts them to list of {@link ValidationError}.
     */
    public static List<ValidationError> from(ConstraintViolationException ex) {
        return ex.getConstraintViolations().stream()
                .map(v -> new ValidationError(
                        v.getPropertyPath().toString(),
                        v.getInvalidValue(),
                        v.getMessage()))
                .toList();
    }

    /**
     * Extracts errors from {@link MethodArgumentNotValidException} and converts them to list of {@link ValidationError}.
     */
    public static List<ValidationError> from(MethodArgumentNotValidException ex) {
        return ex.getAllErrors().stream()
                .map(e -> switch (e) {
                    case FieldError fe -> new ValidationError(
                            fe.getField(),
                            fe.getRejectedValue(),
                            fe.getDefaultMessage());
                    default -> new ValidationError(
                            e.getObjectName(),
                            e.getCode(),
                            e.getDefaultMessage());
                })
                .toList();
    }

    /**
     * Extracts error from {@link DeserializationException} and converts it to {@link ValidationError}.
     */
    public static List<ValidationError> from(DeserializationException ex) {
        return List.of(
                new ValidationError(ex.getPropertyName(), ex.getText(), ex.getMessage()));
    }
}