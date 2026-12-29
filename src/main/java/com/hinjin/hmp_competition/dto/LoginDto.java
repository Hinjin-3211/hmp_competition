package com.hinjin.hmp_competition.dto;

import lombok.Data;

/**
 * 用户登录前端传输的数据
 * LoginDto
 */
@Data
public class LoginDto {
    private String name;
    private String password;
}
