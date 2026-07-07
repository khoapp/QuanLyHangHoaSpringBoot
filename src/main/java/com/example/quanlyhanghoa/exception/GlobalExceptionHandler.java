package com.example.quanlyhanghoa.exception;

import com.example.quanlyhanghoa.dto.response.ApiResponse;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // ========= 404 =========

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleNotFound(
            ResourceNotFoundException ex) {

        ApiResponse<Object> response =
                new ApiResponse<>(404, ex.getMessage(), null);

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(response);
    }

    // ========= 409 =========

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ApiResponse<Object>> handleDuplicate(
            DuplicateResourceException ex) {

        ApiResponse<Object> response =
                new ApiResponse<>(409, ex.getMessage(), null);

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(response);
    }

    // ========= 400 =========

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiResponse<Object>> handleBadRequest(
            BadRequestException ex) {

        ApiResponse<Object> response =
                new ApiResponse<>(400, ex.getMessage(), null);

        return ResponseEntity.badRequest()
                .body(response);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Object>> handleIllegalArgument(
            IllegalArgumentException ex) {

        ApiResponse<Object> response =
                new ApiResponse<>(400, ex.getMessage(), null);

        return ResponseEntity.badRequest()
                .body(response);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Object>> handleUnreadableJson(
            HttpMessageNotReadableException ex) {

        ApiResponse<Object> response =
                new ApiResponse<>(400, "JSON khong hop le hoac sai dinh dang du lieu", null);

        return ResponseEntity.badRequest()
                .body(response);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiResponse<Object>> handleTypeMismatch(
            MethodArgumentTypeMismatchException ex) {

        ApiResponse<Object> response =
                new ApiResponse<>(400,
                        "Tham so truyen vao khong hop le: " + ex.getName(),
                        null);

        return ResponseEntity.badRequest()
                .body(response);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Object>> handleDataIntegrity(
            DataIntegrityViolationException ex) {

        ApiResponse<Object> response =
                new ApiResponse<>(409, "Du lieu vi pham rang buoc trong database", null);

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(response);
    }

    // ========= Validation =========

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Object>> handleValidation(
            MethodArgumentNotValidException ex) {

        StringBuilder builder = new StringBuilder();

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {

            builder.append(error.getField())
                    .append(": ")
                    .append(error.getDefaultMessage())
                    .append("; ");
        }

        ApiResponse<Object> response =
                new ApiResponse<>(400, builder.toString(), null);

        return ResponseEntity.badRequest()
                .body(response);
    }

    // ========= Exception =========

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleException(
            Exception ex) {

        ApiResponse<Object> response =
                new ApiResponse<>(500,
                        ex.getMessage(),
                        null);

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(response);
    }

}
