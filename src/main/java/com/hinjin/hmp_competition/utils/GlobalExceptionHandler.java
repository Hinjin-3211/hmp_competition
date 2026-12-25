package com.hinjin.hmp_competition.utils;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BusinessException.class)
    public Result<Void> bussinessExceptionHandler(BusinessException e) {
        return Result.error(e.getCode(), e.getMessage());
    }
}
