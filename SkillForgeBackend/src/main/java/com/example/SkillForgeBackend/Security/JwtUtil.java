package com.example.SkillForgeBackend.Security;

import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtUtil {
    private final String secret = "SkillForgeHS256SecretKey_2026!@#Secure";
    private final long expiry = 3600000;

    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiry))
                .signWith(SignatureAlgorithm.HS256, secret)
                .compact();
    }
    public Claims extractClams(String token) {
    	return Jwts.parser().setSigningKey(secret).parseClaimsJws(token).getBody();
    }
    public String extractUsername(String token) {
    	return extractClams(token).getSubject();
    }
    public Boolean validateToken(String token) {
    	try {
			extractClams(token);
			return true;
		} catch (Exception e) {
			return false;
		}
    }
    
}
