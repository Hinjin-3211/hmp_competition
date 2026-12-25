package com.hinjin.hmp_competition.service.impl;

import org.springframework.stereotype.Service;

import com.hinjin.hmp_competition.dto.LoginDto;
import com.hinjin.hmp_competition.entity.User;
import com.hinjin.hmp_competition.mapper.UserMapper;
import com.hinjin.hmp_competition.service.LoginService;
import com.hinjin.hmp_competition.utils.BusinessException;
import com.hinjin.hmp_competition.utils.ResultCode;
import com.hinjin.hmp_competition.vo.LoginVo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LoginServiceImpl implements LoginService {

    private final UserMapper userMapper;

    @Override
    public LoginVo login(LoginDto req) {
        User user = userMapper.selectByName(req.getName());
        if (user == null)
            throw new BusinessException(ResultCode.USER_NOT_EXIST);
        if (user.getPassword().equals(req.getPassword()))
            return LoginVo.builder().token("ttookkeenn").avatar("aavvaattaarr").build();
        else
            throw new BusinessException(ResultCode.PASSWORD_ERROR);

    }
}
