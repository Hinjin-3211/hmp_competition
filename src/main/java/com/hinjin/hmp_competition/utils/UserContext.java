package com.hinjin.hmp_competition.utils;

import com.hinjin.hmp_competition.entity.User.Authority;

import io.jsonwebtoken.Claims;

public class UserContext {
    private static final ThreadLocal<Claims> CONTEXT = new ThreadLocal<>();

    public static void set(Claims claims) {
        CONTEXT.set(claims);
    }

    public static Claims get() {
        return CONTEXT.get();
    }

    public static void clear() {
        CONTEXT.remove();
    }

    public static Authority getAuthority() {
        Claims claims = get();
        if (claims != null) {
            Integer authInt = claims.get("authority", Integer.class);
            return Authority.valueOf(authInt);
        }
        return null;
    }

    public static Long getId() {
        Claims claims = get();
        return claims != null ? claims.get("id", Long.class) : null;
    }

    public static String getName() {
        Claims claims = get();
        return claims != null ? claims.get("name", String.class) : null;
    }
}