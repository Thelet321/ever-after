package com.theeverafter.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

// Catches exceptions thrown anywhere in the app and turns them into a proper JSON error response,
// instead of a generic server error page.
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Turns a BusinessException (a rule violation, e.g. table full) into a 409 Conflict response.
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Map<String, String>> handleBusinessException(BusinessException exception) {
        Map<String, String> body = new HashMap<>();
        body.put("error", exception.getMessage());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }

    // BusinessException IS a RuntimeException, but Spring always picks the most specific matching
    // handler first - so a thrown BusinessException still goes to handleBusinessException above,
    // never down here. This one only catches what's left: every other RuntimeException, which right
    // now is exactly the "not found" errors every Service's getXById throws.
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleRuntimeException(RuntimeException exception) {
        Map<String, String> body = new HashMap<>();
        body.put("error", exception.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }
}
