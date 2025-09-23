package com.sudhir.paypalUser.config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.context.annotation.Configuration;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.Map;

@Configuration
public class JwtUtil {
    // Secret must be at least 32 chars for HS256
    private static final String SECRET = "jflsifjeiadjfnncdfjflsifjeiadjfnncdf";

    private Key getSecurityKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
    }

    public String extractEmail(String token){
        return Jwts.parserBuilder()
                .setSigningKey(getSecurityKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public boolean validateToken(String token, String username){
        try{
            extractEmail(token);
            return true;
        } catch (Exception e){
            return false;
        }
    }

    public String extractUserName(String token){
        return Jwts.parserBuilder()
                .setSigningKey(getSecurityKey())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public String generateToken(Map<String,Object> claims, String email){
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(email)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+86400000))
                .signWith(getSecurityKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractRole(String token){
        return (String) Jwts.parserBuilder()
                .build()
                .parseClaimsJws(token)
                .getBody()
                .get("role");
    }
}
