package com.hinjin.hmp_competition.vo;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class LoginVo {
    private String token;
    private String avatar;
}
