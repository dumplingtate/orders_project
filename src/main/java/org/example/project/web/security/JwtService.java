package org.example.project.web.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class JwtService {

    private Key key;

    @PostConstruct
    public void init() { //ИМПОРТИРОВАТЬ JWT
        //this.key = Keys.hmacShaKeyFor();
    }

    public String generateAccessToken(Long userId, String username) { //посмотреть документацию для исправления!
        Claims claims = Jwts.claims()
                .setSubject(username)
                .put("id", userId)
                .build();

        Date now = new Date();
        Date expiry = Date.from(Instant.now().plus(7, ChronoUnit.DAYS));

        return Jwts.builder()
                .claim(claims)
                .setIssuedAt(now)
                .setExpiration(expiry)
                .signWith(key)
                .compact();
    }

    public String generateRefreshToken(Long userId, String username) {
        Claims claims = Jwts.claims()
                .setSubject(username)
                .put("id", userId)
                .build();

        Date now = new Date();
        Date expiry = Date.from(Instant.now().plus(7, ChronoUnit.DAYS));

        return Jwts.builder()
                .claim(claims)
                .setIssuedAt(now)
                .setExpiration(expiry)
                .signWith(key)
                .compact();
    }

}
