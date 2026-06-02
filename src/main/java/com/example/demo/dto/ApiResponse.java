package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
    private int code;
    private T data;
    private String msg;

    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(0, data, null);
    }

    public static <T> ApiResponse<T> ok() {
        return new ApiResponse<>(0, null, null);
    }

    public static <T> ApiResponse<T> fail(String msg) {
        return new ApiResponse<>(1, null, msg);
    }
}
