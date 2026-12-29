package com.hinjin.hmp_competition.utils;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import com.hinjin.hmp_competition.entity.User.Authority;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

/**
 * JWT实现逻辑类
 * JwtUtil
 */
@Component
public class JwtUtil {
    private static final String SECRET = "your-super-secret-key-at-least-32-chars";
    private static final long EXPIRATION = 24 * 60 * 60 * 1000; // 24小时
    private static final SecretKey KEY = Keys.hmacShaKeyFor(
            SECRET.getBytes(StandardCharsets.UTF_8));

    public String generateToken(Long userId, String username, Authority authority) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", userId);
        claims.put("name", username);
        claims.put("authority", Authority.parseInt(authority));
        return Jwts.builder()
                .claims(claims)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(KEY, Jwts.SIG.HS256)
                .compact();
    }

    public Claims parseToken(String token) {
        return Jwts.parser()
                .verifyWith(KEY)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}