package com.hinjin.hmp_competition.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private int id;
    private String name;
    private String password;
    private Authority authority;
    private String phone;
    private String email;
    private String avatar;

    public enum Authority {
        SUPER_ADMIN, ADMIN, USER
    }
}
