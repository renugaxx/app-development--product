package com.examly.springapp.service;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Service
public class JwtService {

    // Secret key for signing JWT (auto-generated on startup)
    private final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    // Token validity period (1 hour)
    private final long expirationMs = 3600000;

    // Generate JWT token with username/email as subject
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + expirationMs))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    // Extract username/email from token
    public String extractUsername(String token) {
        try {
            return getClaims(token).getSubject();
        } catch (JwtException e) {
            return null;
        }
    }

    // Validate token
    public boolean validateToken(String token, String username) {
        try {
            final String extractedUsername = extractUsername(token);
            return (extractedUsername != null &&
                    extractedUsername.equals(username) &&
                    !isTokenExpired(token));
        } catch (JwtException e) {
            return false;
        }
    }

    // Helper - check expiration
    private boolean isTokenExpired(String token) {
        try {
            return getClaims(token).getExpiration().before(new Date());
        } catch (JwtException e) {
            return true;
        }
    }

    // Helper - parse token claims
    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)   // key must match the one used in generateToken
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
