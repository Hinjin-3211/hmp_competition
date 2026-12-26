package com.hinjin.hmp_competition.dto;

import lombok.Data;

@Data
public class RegisterDto {
    private String name;
    private String password;
    private String email;
    private String phone;
}
