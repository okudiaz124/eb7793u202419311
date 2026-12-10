package com.coldchain.storage.platform.u202419311.shared.interfaces.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Locale;

/**
 * Converts booking failures into localized HTTP problem details.
 * @author Matthew Shinko Okuhama Diaz
 */
@RestControllerAdvice
@RequiredArgsConstructor
public class StorageErrorResponses {
    private final MessageSource messages;

    public ResponseEntity<ProblemDetail> response(String key, Locale locale) {
        var status = switch (key) {
            case "missing" -> HttpStatus.NOT_FOUND;
            case "unavailable", "concurrent" -> HttpStatus.CONFLICT;
            case "unit", "insufficient" -> HttpStatus.valueOf(422);
            default -> HttpStatus.BAD_REQUEST;
        };
        var message = messages.getMessage(key, null, messages.getMessage("invalid", null, locale), locale);
        return ResponseEntity.status(status).body(ProblemDetail.forStatusAndDetail(status, message));
    }

    @ExceptionHandler({IllegalArgumentException.class, HttpMessageNotReadableException.class})
    public ResponseEntity<ProblemDetail> invalid(Exception ignored, Locale locale) {
        return response("invalid", locale);
    }

    @ExceptionHandler(OptimisticLockingFailureException.class)
    public ResponseEntity<ProblemDetail> conflict(OptimisticLockingFailureException ignored, Locale locale) {
        return response("concurrent", locale);
    }
}

// Traduce los errores de validación y concurrencia
