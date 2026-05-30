package com.example.employeemanegement.Service;

import java.sql.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.employeemanegement.Exception.UserException;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
 
    @Value("${jwt.secret}")
    private String SECRET_KEY;

    @Value("${jwt.expiration}")
    private long EXPIRATION_TIME;
 
    public String generateToken(Integer id) {
        return generateToken(id, "ADMIN");
    }
    public String generateToken(Integer id, String role) {
        return Jwts.builder()
                .claim("Id", id)
                .claim("role", role)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // 1 day
                .signWith(Keys.hmacShaKeyFor(SECRET_KEY.getBytes()), SignatureAlgorithm.HS256)
                .compact();
    }

    public Integer extractId(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY.getBytes())        
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.get("Id", Integer.class);
    }
    public String extractRole(String token){
         Claims claims = Jwts.parserBuilder()
            .setSigningKey(SECRET_KEY.getBytes())
            .build()
            .parseClaimsJws(token)
            .getBody();

    return claims.get("role", String.class);
    }

    public void validateRole(String token, String requiredRole) {
        String role = extractRole(token);
        if (!requiredRole.equals(role)) {
            throw new UserException("Access denied");
        }
    }

}
