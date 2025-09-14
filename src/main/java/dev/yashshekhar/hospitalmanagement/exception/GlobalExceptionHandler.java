package dev.yashshekhar.hospitalmanagement.exception;

import io.jsonwebtoken.JwtException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleUsernameNotFoundException(UsernameNotFoundException usernameNotFoundException) {
        ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
                .statusCode(HttpStatus.NOT_FOUND)
                .error(usernameNotFoundException.getMessage())
                .build();
        return new ResponseEntity<>(apiErrorResponse, apiErrorResponse.getStatusCode());
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiErrorResponse> handleAuthenticationException(AuthenticationException ex) {
        ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
                .statusCode(HttpStatus.UNAUTHORIZED)
                .error("Authentication failed: " + ex.getMessage())
                .build();
        return new ResponseEntity<>(apiErrorResponse, apiErrorResponse.getStatusCode());

    }

    @ExceptionHandler(JwtException.class)
    public ResponseEntity<ApiErrorResponse> handleJwtException(JwtException ex) {
        ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
                .statusCode(HttpStatus.UNAUTHORIZED)
                .error("Invalid JWT token: " + ex.getMessage())
                .build();
        return new ResponseEntity<>(apiErrorResponse, apiErrorResponse.getStatusCode());
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiErrorResponse> handleAccessDeniedException(AccessDeniedException ex) {
        ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
                .statusCode(HttpStatus.FORBIDDEN)
                .error("Access denied: " + ex.getMessage())
                .build();
        return new ResponseEntity<>(apiErrorResponse, apiErrorResponse.getStatusCode());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleGenericException(Exception ex) {
        ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
                .statusCode(HttpStatus.INTERNAL_SERVER_ERROR)
                .error("An unexpected error occurred: " + ex.getMessage())
                .build();
        return new ResponseEntity<>(apiErrorResponse, apiErrorResponse.getStatusCode());
    }
}
