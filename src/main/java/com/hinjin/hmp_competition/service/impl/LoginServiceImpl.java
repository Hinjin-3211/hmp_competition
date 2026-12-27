package com.hinjin.hmp_competition.service.impl;

import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.hinjin.hmp_competition.dto.LoginDto;
import com.hinjin.hmp_competition.dto.RegisterDto;
import com.hinjin.hmp_competition.entity.User;
import com.hinjin.hmp_competition.entity.User.Authority;
import com.hinjin.hmp_competition.mapper.UserMapper;
import com.hinjin.hmp_competition.service.LoginService;
import com.hinjin.hmp_competition.utils.BusinessException;
import com.hinjin.hmp_competition.utils.JwtUtil;
import com.hinjin.hmp_competition.utils.ResultCode;
import com.hinjin.hmp_competition.vo.LoginVo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LoginServiceImpl implements LoginService {
    private final String phoneMatch = "^1[3-9]\\d{9}$";
    private final String emailMatch = "^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$";
    private final String nameMatch = "^(?!\\d+$)[^@]{6,15}$";
    private final String passwordMatch = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{6,15}$";

    private final UserMapper userMapper;

    private final BCryptPasswordEncoder passwordEncoder;

    @Override
    public LoginVo login(LoginDto req) {
        User user;
        if (req.getName().matches(phoneMatch))
            user = userMapper.selectByPhone(req.getName());
        else if (req.getName().matches(emailMatch))
            user = userMapper.selectByEmail(req.getName());
        else
            user = userMapper.selectByName(req.getName());
        if (user == null)
            throw new BusinessException(ResultCode.USER_NOT_EXIST);
        if (!passwordEncoder.matches(req.getPassword(), user.getPassword()))
            throw new BusinessException(ResultCode.PASSWORD_ERROR);
        JwtUtil jwtUtil = new JwtUtil();
        return LoginVo.builder()
                .token(jwtUtil.generateToken(
                        Long.valueOf(user.getId()),
                        user.getName(),
                        user.getAuthority()))
                .avatar(user.getAvatar())
                .name(user.getName())
                .authority(user.getAuthority())
                .id(user.getId())
                .build();

    }

    @Override
    public Boolean register(RegisterDto request) {
        if (request.getPhone() == null)
            request.setPhone("");
        if (request.getEmail() == null)
            request.setEmail("");
        else
            request.setEmail(request.getEmail().trim().toLowerCase());
        if (request.getName() == null || request.getName().equals(""))
            throw new BusinessException(ResultCode.USER_NAME_INVALID);
        if (!request.getName().matches(nameMatch))
            throw new BusinessException(ResultCode.USER_NAME_INVALID);
        if (request.getPassword() == null || request.getPassword().equals(""))
            throw new BusinessException(ResultCode.PASSWORD_INVALID);
        if (!request.getPassword().matches(passwordMatch))
            throw new BusinessException(ResultCode.PASSWORD_INVALID);
        if (!request.getPhone().equals("") && !request.getPhone().matches(phoneMatch))
            throw new BusinessException(ResultCode.PHONE_INVALID);
        if (!request.getEmail().equals("") && !request.getEmail().matches(emailMatch))
            throw new BusinessException(ResultCode.EMAIL_INVALID);
        User user = User.builder()
                .name(request.getName())
                .password(passwordEncoder.encode(request.getPassword()))
                .email(request.getEmail())
                .phone(request.getPhone())
                .authority(Authority.USER)
                .avatar("")
                .build();
        List<User> crashUser = userMapper.selectByEmailOrPhoneOrName(
                user.getEmail(), user.getPhone(), user.getName());
        for (User u : crashUser) {
            if (u.getName().equals(user.getName()))
                throw new BusinessException(ResultCode.USER_NAME_EXIST);
            if (!u.getEmail().equals("") && u.getEmail().equals(user.getEmail()))
                throw new BusinessException(ResultCode.EMAIL_EXIT);
            if (!u.getPhone().equals("") && u.getPhone().equals(user.getPhone()))
                throw new BusinessException(ResultCode.PHONE_EXIT);
        }
        userMapper.insert(user);
        return Boolean.TRUE;

    }
}
