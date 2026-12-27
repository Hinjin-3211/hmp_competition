package com.hinjin.hmp_competition.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.hinjin.hmp_competition.entity.User.Authority;

import io.jsonwebtoken.Claims;

public class JWTUtilsTest {

    @Test
    public void test1() {
        JwtUtil jwtUtil = new JwtUtil();
        String token = jwtUtil.generateToken(Long.valueOf(3), "hinjin", Authority.ADMIN);
        Claims result = jwtUtil.parseToken(token);
        assertEquals(result.get("id"), 3);
        assertEquals(result.get("name"), "hinjin");
        assertEquals(result.get("authority"), Authority.parseInt(Authority.ADMIN));
    }
}
