package com.nelson.customerapi.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.security.Key;


import java.util.Date;

public class JwtUtil {
  private static final Key SECRET_KEY = Keys.hmacShaKeyFor("my-secret-key-my-secret-key-123456".getBytes());


public static String generateToken(String username) {
    return Jwts.builder()
            .setSubject(username)
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + 3600000)) // 1 hora
            .signWith(SECRET_KEY) // ahora usamos Key en lugar de String
            .compact();
}


}
