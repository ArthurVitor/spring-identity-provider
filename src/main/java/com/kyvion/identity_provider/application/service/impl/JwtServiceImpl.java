package com.kyvion.identity_provider.application.service.impl;

import com.kyvion.identity_provider.application.context.NotificationContext;
import com.kyvion.identity_provider.application.service.JwtService;
import com.kyvion.identity_provider.domain.entity.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@Service
public class JwtServiceImpl extends BaseService implements JwtService {
    @Value("${api.security.token.secret}")
    private String secretKey;

    @Value("${spring.profiles.active}")
    public String environment;

    public JwtServiceImpl(NotificationContext notificationContext) {
        super(notificationContext);
    }

    @Override
    public String generateToken(User user) {
        return Jwts.builder()
                .subject(user.getId().toString())
                .claim("name", user.getName())
                .claim("email", user.getEmail())
                .claim("role", user.getRole().name())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(generateExpirationDate())
                .signWith(getSignInKey())
                .compact();
    }

    private SecretKey getSignInKey() {
        byte[] keyBytes = secretKey.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    private Date generateExpirationDate() {
        if (this.environment.equals("dev")) {
            return Date.from(
                    LocalDateTime.now()
                            .plusHours(6)
                            .atZone(ZoneId.systemDefault())
                            .toInstant()
            );
        }

        return Date.from(
                LocalDateTime.now()
                        .plusMinutes(5)
                        .atZone(ZoneId.systemDefault())
                        .toInstant()
        );
    }
}
