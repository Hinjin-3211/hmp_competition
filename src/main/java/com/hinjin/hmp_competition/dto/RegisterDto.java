package com.hinjin.hmp_competition.dto;

import lombok.Data;

/**
 * 用户注册前端返回的数据
 * RegisterDto
 */
@Data
public class RegisterDto {
    private String name;
    private String password;
    private String email;
    private String phone;
}
