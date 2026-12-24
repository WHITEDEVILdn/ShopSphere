package com.shopsphere.exception;

import com.shopsphere.dto.*;
import org.springframework.dao.ConcurrencyFailureException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

/** Turns exceptions into {"message": "..."} responses. */
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ApiException.class)
    public ResponseEntity<MessageResponse> api(ApiException e) { return reply(e.getStatus(), e.getMessage()); }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<MessageResponse> invalid(MethodArgumentNotValidException e) {
        var error = e.getBindingResult().getFieldErrors().get(0);
        return reply(HttpStatus.BAD_REQUEST, error.getField() + " " + error.getDefaultMessage());
    }

    @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class})
    public ResponseEntity<MessageResponse> unreadable(Exception e) { return reply(HttpStatus.BAD_REQUEST, "Invalid request"); }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<MessageResponse> login(AuthenticationException e) { return reply(HttpStatus.UNAUTHORIZED, "Wrong email or password"); }

    @ExceptionHandler(ConcurrencyFailureException.class)
    public ResponseEntity<MessageResponse> conflict(ConcurrencyFailureException e) { return reply(HttpStatus.CONFLICT, "Data changed just now. Please retry."); }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<MessageResponse> duplicate(DataIntegrityViolationException e) { return reply(HttpStatus.CONFLICT, "That value already exists or is not allowed"); }

    private ResponseEntity<MessageResponse> reply(HttpStatus status, String message) {
        return ResponseEntity.status(status).body(new MessageResponse(message));
    }
}
