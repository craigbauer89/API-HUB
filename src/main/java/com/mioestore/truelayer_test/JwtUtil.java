package com.mioestore.truelayer_test;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
//JwtUtil is designed for self-signed HMAC tokens (HS256) using a local SECRET. That won’t work for Azure AD JWTs, because Azure AD uses RS256 asymmetric signing,
public class JwtUtil {

    private final String SECRET = "hub-secret-key-hub-secret-key-123456"; // at least 32 bytes for HS256
    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

    public String generateToken(String clientId, String scope) {
        return Jwts.builder()
                .setSubject(clientId)
                .claim("scope", scope)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 3600_000)) // 1 hour
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public Claims validate(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (Exception e) {
            System.err.println("JWT validation failed: " + e.getMessage());
            throw e; // or return null, or handle appropriately
        }
    }
}
