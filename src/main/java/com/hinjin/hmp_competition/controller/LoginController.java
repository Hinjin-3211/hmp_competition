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

@RestController
@RequestMapping("/api/login")
@RequiredArgsConstructor
public class LoginController {

    private final LoginService loginService;

    @PostMapping("/login")
    public Result<LoginVo> login(@RequestBody LoginDto request) {
        LoginVo data = loginService.login(request);
        return Result.success(data);
    }

    @PostMapping("/register")
    public Result<Boolean> register(@RequestBody RegisterDto request) {
        Boolean data = loginService.register(request);
        return Result.success(data);
    }
}
