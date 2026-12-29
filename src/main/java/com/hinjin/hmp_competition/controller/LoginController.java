package com.hinjin.hmp_competition.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hinjin.hmp_competition.dto.LoginDto;
import com.hinjin.hmp_competition.dto.RegisterDto;
import com.hinjin.hmp_competition.service.LoginService;
import com.hinjin.hmp_competition.utils.Result;
import com.hinjin.hmp_competition.vo.LoginVo;

import lombok.RequiredArgsConstructor;

/**
 * 登录与注册模块（仅普通用户），不受JWT校验
 * LoginController
 */
@RestController
@RequestMapping("/api/login")
@RequiredArgsConstructor
public class LoginController {

    private final LoginService loginService;

    /**
     * 登录功能接口
     * 
     * @param request 包括用户名和密码，用户名可以是用户名，邮箱，手机号
     * @return 登录结果，成功包括用户基础信息
     */
    @PostMapping("/login")
    public Result<LoginVo> login(@RequestBody LoginDto request) {
        LoginVo data = loginService.login(request);
        return Result.success(data);
    }

    /**
     * 注册功能接口
     * 
     * @param request 包括用户基础信息，用户名和密码必填，邮箱和手机号选填，默认为“”
     * @return 无返回（布尔值返回忽略），仅有code
     */
    @PostMapping("/register")
    public Result<Boolean> register(@RequestBody RegisterDto request) {
        Boolean data = loginService.register(request);
        return Result.success(data);
    }
}
