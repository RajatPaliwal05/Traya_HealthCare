package com.traya.onboarding.service;

import com.traya.onboarding.api.provider.external.EmailServiceProvider;
import com.traya.onboarding.api.provider.external.SMSServiceProvider;
import com.traya.onboarding.dto.user.request.LoginRequest;
import com.traya.onboarding.dto.user.request.OtpVerificationRequest;
import com.traya.onboarding.dto.user.request.UpdateProfileRequest;
import com.traya.onboarding.dto.user.request.UserRegistrationRequest;
import com.traya.onboarding.dto.user.response.*;
import com.traya.onboarding.entity.User;
import com.traya.onboarding.entity.UserProfile;
import com.traya.onboarding.enums.UserStatus;
import com.traya.onboarding.repository.jpa.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailServiceProvider emailServiceProvider;

    @Autowired
    private SMSServiceProvider smsServiceProvider;

    @Autowired
    private OtpService otpService;

    public UserRegistrationResponse registerUser(UserRegistrationRequest request) {
        // Validate input
        if (request.getEmail() == null || request.getPassword() == null) {
            return UserRegistrationResponse.builder().status("error").msg("Email and password are required").httpCode(400).build();
        }

        // Check if user already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            return UserRegistrationResponse.builder().status("error").msg("User with this email already exists").httpCode(409).build();
        }

        // Create new user
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setStatus(UserStatus.PENDING_VERIFICATION);
        user.setEmailVerified(false);
        user.setPhoneVerified(false);

        // Save user
        User savedUser = userRepository.save(user);

        // Create user profile
        UserProfile profile = new UserProfile(savedUser);
        profile.setFirstName(request.getFirstName());
        profile.setLastName(request.getLastName());
        profile.setDateOfBirth(request.getDateOfBirth());
        profile.setGender(request.getGender());
        profile.setCity(request.getCity());
        profile.setState(request.getState());
        profile.setCountry(request.getCountry());
        profile.setZipCode(request.getZipCode());

        savedUser.setProfile(profile);
        userRepository.save(savedUser);

        String otp = otpService.generateOtp();

        // Send verification email
        emailServiceProvider.sendSimpleEmail(savedUser.getEmail(), "Email Verification", "Please verify your email using the following OTP: " + otp);

        // Send verification SMS if phone number provided
        if (savedUser.getPhoneNumber() != null) {
            smsServiceProvider.sendOtpSms(savedUser.getPhoneNumber(), otp, "phone_verification");
        }


        return UserRegistrationResponse.builder().status("success")
                .msg("User registered successfully. Please verify your email.").httpCode(200).build();
    }

    public LoginResponse login(LoginRequest request) {
        return null;
    }

    public OtpVerificationResponse verifyOtp(OtpVerificationRequest otp) {
        return null;
    }

    public UserProfileResponse getProfile(Long userId) {
        return null;
    }

    public UpdateProfileResponse updateProfile(UpdateProfileRequest request) {
        return null;
    }
}
