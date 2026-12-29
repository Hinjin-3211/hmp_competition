package com.hinjin.hmp_competition.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 数据库user表的映射
 * User
 */
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    /**
     * 自增id，唯一非空
     */
    private Long id;
    /**
     * 用户名，不可重复，非空
     */
    private String name;
    /**
     * 密码，满足6-15位数字+密码，密文存储
     */
    private String password;
    /**
     * 用户权限，非空，枚举类型，token存储数字类型，可转换（见枚举函数）
     */
    private Authority authority;
    /**
     * 手机号，可选，默认“”
     */
    private String phone;
    /**
     * 邮箱，可选，默认“”
     */
    private String email;
    /**
     * 头像地址，可选，默认“”加载默认头像
     */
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
