package com.hinjin.hmp_competition.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.hinjin.hmp_competition.entity.User.Authority;

import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * JWT拦截器的注册与校验
 * JWTInterceptor
 */
@Component
public class JWTInterceptor implements HandlerInterceptor {
    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }
        String token = request.getHeader("Authorization");
        if (token != null && token.startsWith("Bearer ")) {
            try {
                Claims claims = jwtUtil.parseToken(token.substring(7));
                UserContext.set(claims);
                request.setAttribute("id", claims.get("id"));
                request.setAttribute("name", claims.get("name"));
                request.setAttribute("authority", Authority.valueOf((int) claims.get("authority")));
                return true;
            } catch (Exception e) {
                throw new BusinessException(ResultCode.JWTAuthorityError);
            }
        }
        throw new BusinessException(ResultCode.JWTAuthorityError);
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex)
            throws Exception {
        UserContext.clear();
    }
}