package com.hinjin.hmp_competition.utils;

import lombok.Getter;

/**
 * 业务状态码，用于全局统一封装返回
 * ResultCode
 */
@Getter
public enum ResultCode {

    Fail(400, "失败"),
    JWTAuthorityError(401, "JWT权限错误"),
    USER_NOT_EXIST(1001, "用户不存在"),
    PASSWORD_ERROR(1002, "密码错误"),
    USER_NAME_INVALID(1003, "用户名不合法"),
    PASSWORD_INVALID(1004, "密码不合法"),
    EMAIL_INVALID(1005, "邮箱不合法"),
    PHONE_INVALID(1006, "手机号不合法"),
    USER_NAME_EXIST(1007, "用户名已存在"),
    EMAIL_EXIT(1008, "邮箱已存在"),
    PHONE_EXIT(1009, "手机号已存在"),
    AUTHORITY_LACK(1010, "权限不足"),
    DATASET_NAME_EXIST(1011, "数据集名称已存在"),
    DATASET_NOT_EXIST(1012, "数据集不存在"),
    NO_AUTHORITY(1013, "无权访问"),
    IO_ERROR(1014, "文件传输异常"),
    FILE_NOT_EXIST(1015, "文件不存在"),
    DATABASE_ERROR(998, "数据库异常"),

    test(999, "测试异常"),
    SUCCESS(200, "成功");

    private int code;
    private String message;

    ResultCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
