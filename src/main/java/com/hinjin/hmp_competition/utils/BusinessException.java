package com.hinjin.hmp_competition.utils;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 全局业务异常封装类，内容为ResultCode枚举信息
 * BusinessException
 */
@Getter
@RequiredArgsConstructor
public class BusinessException extends RuntimeException {

    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
    }

    public BusinessException(ResultCode result) {
        super(result.getMessage());
        this.code = result.getCode();
    }

    private int code;
}
