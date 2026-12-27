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
    private Long id;
    private String name;
    private String password;
    private Authority authority;
    private String phone;
    private String email;
    private String avatar;

    public enum Authority {
        SUPER_ADMIN, ADMIN, USER;

        public static Authority valueOf(int value) {
            if (value == 0)
                return Authority.SUPER_ADMIN;
            else if (value == 1)
                return Authority.ADMIN;
            return Authority.USER;
        }

        public static int parseInt(Authority auth) {
            if (auth == Authority.SUPER_ADMIN)
                return 0;
            else if (auth == Authority.ADMIN)
                return 1;
            return 2;
        }
    }

}
