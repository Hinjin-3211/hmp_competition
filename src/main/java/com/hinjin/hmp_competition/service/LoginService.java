package com.hinjin.hmp_competition.service;

import com.hinjin.hmp_competition.dto.LoginDto;
import com.hinjin.hmp_competition.dto.RegisterDto;
import com.hinjin.hmp_competition.vo.LoginVo;

public interface LoginService {
    public LoginVo login(LoginDto request);

    public Boolean register(RegisterDto request);

}
