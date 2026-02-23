package com.traya.onboarding.api.provider.internal;

import com.traya.onboarding.entity.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class AuthServiceProvider {

    @Value("${spring.security.jwt.secret}")
    private String jwtSecret;

    @Value("${spring.security.jwt.expiration}")
    private Long jwtExpirationMs;

    @Value("${spring.security.jwt.refresh-expiration}")
    private Long jwtRefreshExpirationMs;

    // TODO: Implement methods to generate and validate JWT tokens using the above properties
    public String generateAccessToken(User user) {
        Date expiryDate = new Date(System.currentTimeMillis() + jwtExpirationMs);
        return "";
    }
}
