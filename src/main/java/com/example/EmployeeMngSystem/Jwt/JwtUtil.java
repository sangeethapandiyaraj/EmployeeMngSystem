package com.example.EmployeeMngSystem.Jwt;

//import com.example.EmployeeMngSystem.Entity.AuthRequest;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

    @Component
    public class JwtUtil {

        private static final String SECRET_KEY =
                "WGbQvIIsoSHnDJd6by1A0GHXfiUpKM+UYTJ9Q6nKE7U=";

        private final Key key =
                Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));

        // 10 minutes
        private final long JWT_EXPIRATION = 10 * 60 * 1000;

        public String generateToken(String username) {
            return Jwts.builder()
                    .setSubject(username)
                    .setIssuedAt(new Date(System.currentTimeMillis()))
                    .setExpiration(new Date(System.currentTimeMillis() + JWT_EXPIRATION))
                    .signWith(key)
                    .compact();
        }
    }
