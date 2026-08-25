package com.example.demo.utils;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@lombok.Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> {

	private boolean success;
    private T data;
    private String message;
    private LocalDateTime timestamp;

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(
                true,
                data,
                null,
                LocalDateTime.now()
        );
    }

    public static <T> ApiResponse<T> success(String message,T data) {
        return new ApiResponse<>(
                true,
                data,
                message,
                LocalDateTime.now()
        );
    }

    public static <T> ApiResponse<T> error(T data) {
        return new ApiResponse<>(
                false,
                data,
                null,
                LocalDateTime.now()
        );
    }

    public static <T> ApiResponse<T> error(String message,T data) {
        return new ApiResponse<>(
                false,
                data,
                message,
                LocalDateTime.now()
        );
    }
}
