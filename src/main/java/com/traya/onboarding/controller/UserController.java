package com.traya.onboarding.controller;

import com.traya.onboarding.dto.user.UserPrincipal;
import com.traya.onboarding.dto.user.request.LoginRequest;
import com.traya.onboarding.dto.user.request.OtpVerificationRequest;
import com.traya.onboarding.dto.user.request.UpdateProfileRequest;
import com.traya.onboarding.dto.user.request.UserRegistrationRequest;
import com.traya.onboarding.dto.user.response.*;
import com.traya.onboarding.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @Autowired
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserRegistrationResponse> register(@Valid @RequestBody UserRegistrationRequest request) {
        UserRegistrationResponse response = userService.registerUser(request);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getHttpCode()));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = userService.login(request);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getHttpCode()));
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<OtpVerificationResponse> verifyOtp(@Valid @RequestBody OtpVerificationRequest request) {
        OtpVerificationResponse response = userService.verifyOtp(request);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getHttpCode()));

    }

    @GetMapping("/profile")
    public ResponseEntity<UserProfileResponse> getProfile(@AuthenticationPrincipal UserPrincipal user) {
        UserProfileResponse response = userService.getProfile(user.getId());
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getHttpCode()));
    }

    @PutMapping("/profile")
    public ResponseEntity<UpdateProfileResponse> updateProfile(@Valid @RequestBody UpdateProfileRequest request) {
        UpdateProfileResponse response = userService.updateProfile(request);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getHttpCode()));
    }
}
