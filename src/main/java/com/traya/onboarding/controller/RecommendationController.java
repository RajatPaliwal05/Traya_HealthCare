package com.traya.onboarding.controller;

import com.traya.onboarding.dto.recommendation.request.RecommendationFeedbackRequest;
import com.traya.onboarding.dto.recommendation.response.CustomKitResponse;
import com.traya.onboarding.dto.recommendation.response.DietRecommendationResponse;
import com.traya.onboarding.dto.recommendation.response.ExerciseRecommendationResponse;
import com.traya.onboarding.dto.recommendation.response.PersonalizedRecommendationResponse;
import com.traya.onboarding.dto.user.UserPrincipal;
import com.traya.onboarding.service.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/v1/recommendations")
public class RecommendationController {

    @Autowired
    private RecommendationService recommendationService;

    @GetMapping("/personalized")
    public ResponseEntity<PersonalizedRecommendationResponse> getPersonalizedRecommendations(
            @AuthenticationPrincipal UserPrincipal user) {
        try {
            var response = recommendationService.getPersonalizedRecommendations(String.valueOf(user.getId()));
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to fetch personalized recommendations: " + e.getMessage());
        }

    }

    @GetMapping("/kit")
    public ResponseEntity<CustomKitResponse> getCustomKit(@AuthenticationPrincipal UserPrincipal user){
        try {
            var response = recommendationService.getCustomKit(user.getId());
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to fetch custom kit recommendations: " + e.getMessage());
        }
    }

    @PostMapping("/feedback")
    public ResponseEntity<Void> submitFeedback(@Valid @RequestBody RecommendationFeedbackRequest request){
        try {
            recommendationService.submitFeedback(request);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to submit feedback: " + e.getMessage());
        }
    }

    @GetMapping("/diet")
    public ResponseEntity<DietRecommendationResponse> getDietRecommendations(
            @AuthenticationPrincipal UserPrincipal user){
        try {
            var response = recommendationService.getDietRecommendations(user.getId());
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to fetch diet recommendations: " + e.getMessage());
        }
    }

    @GetMapping("/exercise")
    public ResponseEntity<ExerciseRecommendationResponse> getExerciseRecommendations(
            @AuthenticationPrincipal UserPrincipal user){
        try {
            var response = recommendationService.getExerciseRecommendations(user.getId());
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to fetch exercise recommendations: " + e.getMessage());
        }
    }
}
