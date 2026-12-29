package com.hinjin.hmp_competition.service;

import com.hinjin.hmp_competition.dto.LoginDto;
import com.hinjin.hmp_competition.dto.RegisterDto;
import com.hinjin.hmp_competition.vo.LoginVo;

/**
 * 登录与注册模块实现接口
 * LoginService
 */
public interface LoginService {
    /**
     * 用户登录功能。
     * 用户名可以是用户名，邮箱，手机号
     * 
     * @param request 包括用户名和密码
     * @return 用户基础信息（包括token）
     */
    public LoginVo login(LoginDto request);

    /**
     * 用户注册功能。
     * 无JWT校验的注册，默认用户权限，手机号与邮箱可选，用户名、手机号、邮箱不可重复
     * 
     * @param request 包括用户名，密码，手机号，邮箱
     * @return 无返回值，仅包括code码
     */
    public Boolean register(RegisterDto request);

}
