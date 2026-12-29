package com.hinjin.hmp_competition.vo;

import com.hinjin.hmp_competition.entity.User.Authority;

import lombok.Builder;
import lombok.Data;

/**
 * 用户登录功能，后端响应结果
 * LoginVo
 */
@Builder
@Data
public class LoginVo {
    private Long id;
    private String name;
    private Authority authority;
    private String token;
    private String avatar;
}
