package com.hinjin.hmp_competition.utils;

import lombok.Getter;

@Getter
public enum ResultCode {

    Fail(400, "失败"),
    USER_NOT_EXIST(1001, "用户不存在"),
    PASSWORD_ERROR(1002, "密码错误"),
    SUCCESS(200, "成功");

    private int code;
    private String message;

    ResultCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
