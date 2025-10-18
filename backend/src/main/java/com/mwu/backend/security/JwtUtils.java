package com.mwu.backend.security;

import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtils {

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.expiration}")
    private Long jwtExpiration;

//    private Long refrshTokenExpiration = "604800000"; // 7 days in milliseconds

    public String generateToken(String userName, String role) {
        Map<String, String> claims = new HashMap<>();
        claims.put("userName", userName);
        claims.put("role", role );

        String t =  Jwts.builder()
                .claims(claims)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + jwtExpiration))
                .signWith(generateTypeKey())
                .compact();

        return  t;

    }

    public String generateRefreshToken(String userName, String role) {
        Map<String, String> claims = new HashMap<>();
        claims.put("userName", userName);
        claims.put("role", role );

        return Jwts.builder()
                .claims(claims)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + jwtExpiration))
                .signWith(generateTypeKey())
                .compact();

    }


    public String getUserNameFromToken(String token) {

        return Jwts.parser()
                .verifyWith((SecretKey) generateTypeKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .get("userName", String.class);
    }

    public boolean isValidateToken(String token) {
        try {
            Jwts
                    .parser()
                    .verifyWith((SecretKey) generateTypeKey())
                    .build()
                    .parseSignedClaims(token);
                    return  true;
        } catch (Exception e) {
            return false;
        }
    }
    public boolean isTokenExpired(String token) {
        Date expiration = Jwts
                .parser()
                .verifyWith((SecretKey) generateTypeKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getExpiration();
        return expiration.before(new Date());
    }

    private Key generateTypeKey() {
        byte[] bytes = Base64.getDecoder()
                .decode(jwtSecret.getBytes(StandardCharsets.UTF_8));
        return new SecretKeySpec(bytes,  "HmacSHA256");
    }

}
