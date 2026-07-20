package com.crud.eaecact4t4.security;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Component;
import java.util.Date;

@Component
public class JwtTokenProvider {
    private final SecretKey key = Keys
            .hmacShaKeyFor("tequieroteamoteadoromegustasdesdehacetresaniosailyn".getBytes(StandardCharsets.UTF_8)); // Cambia
                                                                                                                    // esto

    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000))
                .signWith(key) // Usa la clave SecretKey
                .compact();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }

    public String getUsernameFromToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key) // Usa la misma 'key' (SecretKey) que definiste arriba
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}