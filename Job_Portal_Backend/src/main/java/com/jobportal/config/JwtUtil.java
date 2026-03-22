package com.jobportal.config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets; // 🔴 New Import
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    // 🔴 THE FIX: A permanent, hardcoded secret string (must be at least 32 characters long)
    private static final String SECRET_STRING = "mySecretKeyForJobPortalProject2026SecureAndLong12345";
    private static final Key SECRET_KEY = Keys.hmacShaKeyFor(SECRET_STRING.getBytes(StandardCharsets.UTF_8));
    
    // Token is valid for 10 hours
    private final long EXPIRATION_TIME = 1000 * 60 * 60 * 10; 

    public String generateToken(String email) {
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SECRET_KEY)
                .compact();
    }

    // Extracts the email from the token
    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    // Checks if the token is valid and hasn't been tampered with
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(SECRET_KEY).build().parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false; // Token is expired or invalid
        }
    }
}