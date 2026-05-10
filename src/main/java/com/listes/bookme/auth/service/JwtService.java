package com.listes.bookme.auth.service;


import com.listes.bookme.auth.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Base64;
import java.util.Date;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String SECRET_KEY;

    @Value("${jwt.expiration}")
    private Integer EXPIRATION_TIME;


    public String generateToken(User user){
        return Jwts.builder()
                .setSubject(user.getEmail())
                .claim("role", user.getRole())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+ EXPIRATION_TIME))
                .signWith(getSecretKey(), io.jsonwebtoken.SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractEmail(String token){
        return extractAllClaims(token).getSubject();
    }

    public Boolean isValid(String token,User user){
        String email = extractEmail(token);
        return email.equals(user.getEmail()) && !isExpired(token);
    }

    // Overload that validates token against an email string (null-safe)
    public Boolean isValid(String token, String email){
        if (token == null || email == null) return false;
        String tokenEmail = extractEmail(token);
        return tokenEmail != null && tokenEmail.equals(email) && !isExpired(token);
    }


    private Boolean isExpired(String token){
        return extractAllClaims(token).getExpiration().before(new Date());
    }

    private Claims extractAllClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(getSecretKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    private Key getSecretKey(){
        // If SECRET_KEY is plain text, encode it to bytes; if it's already base64, decode it accordingly.
        byte[] keyBytes = Decoders.BASE64.decode(Base64.getEncoder().encodeToString(SECRET_KEY.getBytes()));
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
