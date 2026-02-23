package com.traya.onboarding.service;

import com.traya.onboarding.api.provider.external.EmailServiceProvider;
import com.traya.onboarding.api.provider.external.SMSServiceProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.redis.core.RedisTemplate;

import java.security.SecureRandom;
import java.util.concurrent.TimeUnit;

@Service
public class OtpService {
    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    @Autowired
    private EmailServiceProvider emailService;

    @Autowired
    private SMSServiceProvider smsService;

    private static final int OTP_LENGTH = 6;
    private static final int OTP_EXPIRY_MINUTES = 10;
    private static final SecureRandom random = new SecureRandom();

    public String generateOtp() {
        StringBuilder otp = new StringBuilder();
        for (int i = 0; i < OTP_LENGTH; i++) {
            otp.append(random.nextInt(10));
        }
        return otp.toString();
    }

    private void storeOtp(String key, String otp) {
        redisTemplate.opsForValue().set(key, otp, OTP_EXPIRY_MINUTES, TimeUnit.MINUTES);
    }

    private String getStoredOtp(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    private void deleteOtp(String key) {
        redisTemplate.delete(key);
    }


}
