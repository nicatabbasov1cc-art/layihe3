package com.example.layihe1.security;

import com.example.layihe1.dto.ExpenseRequest;
// import com.example.layihe1.dto.GoalRequest;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.Map;

@Component
public class JwtUtil {

    @Value("${jwt.secret_key}")
    private String SECRET_KEY;  // String olaraq properties-dən oxunur

    @Value("${jwt.expired_date}")
    private Long EXPIRED_DATE;  // millis

    // ✅ Token yaratmaq (generic məlumatlar)
    public String generateToken(String username, String role) {
        return Jwts.builder()
                .setSubject(username)
                .setClaims(Map.of(
                        "role", role
                ))
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRED_DATE))
                .signWith(secretKey())
                .compact();
    }

    // ✅ Token parse
    public Claims decodeToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(secretKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // ✅ Username almaq
    public String getUsername(String token) {
        try {
            return decodeToken(token).getSubject();
        } catch (Exception e) {
            throw new RuntimeException("Token expired olub");
        }
    }

    // 🔑 Secret key
    private Key secretKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }
}
