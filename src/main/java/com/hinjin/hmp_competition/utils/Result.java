package com.hinjin.hmp_competition.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 封装全局统一返回格式
 * Result
 * 
 * @param <T> 返回的真正内容
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> {
    private int code;
    private String message;
    private T result;

    public static <T> Result<T> success(T result, String message) {
        return new Result<>(ResultCode.SUCCESS.getCode(), message, result);
    }

    public static <T> Result<T> success(T result) {
        return new Result<>(ResultCode.SUCCESS.getCode(), ResultCode.SUCCESS.getMessage(), result);
    }

    public static <T> Result<T> success() {
        return new Result<>(ResultCode.SUCCESS.getCode(), ResultCode.SUCCESS.getMessage(), null);
    }

    public static <T> Result<T> error(ResultCode result) {
        return new Result<>(result.getCode(), result.getMessage(), null);
    }

    public static <T> Result<T> error(ResultCode result, String message) {
        return new Result<>(result.getCode(), message, null);
    }

    public static <T> Result<T> error(int code, String message) {
        return new Result<>(code, message, null);
    }
}
