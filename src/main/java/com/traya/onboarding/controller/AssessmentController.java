package com.traya.onboarding.controller;

import com.traya.onboarding.dto.assesment.request.AnswerSubmissionRequest;
import com.traya.onboarding.dto.assesment.request.StartAssessmentRequest;
import com.traya.onboarding.dto.assesment.response.AnswerSubmissionResponse;
import com.traya.onboarding.dto.assesment.response.AssessmentResultResponse;
import com.traya.onboarding.dto.assesment.response.AssessmentStartResponse;
import com.traya.onboarding.service.AssessmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.HttpStatus;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/v1/assessments")
public class AssessmentController {

    @Autowired
    private AssessmentService assessmentService;

    @PostMapping("/start")
    public ResponseEntity<AssessmentStartResponse> startAssessment(@AuthenticationPrincipal Long userId,
                                                                   @Valid @RequestBody StartAssessmentRequest request) {
        try {
            var response = assessmentService.startAssessment(userId, request.getAssessmentType());
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to start assessment: " + e.getMessage());
        }
    }

    @PostMapping("/{assessmentId}/questions/{questionId}/answer")
    public ResponseEntity<AnswerSubmissionResponse> submitAnswer(@PathVariable Long assessmentId, @PathVariable Long questionId,
                                                                 @Valid @RequestBody AnswerSubmissionRequest request) {
        try {
            var response = assessmentService.submitAnswer(assessmentId, questionId, request);
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to submit answer: " + e.getMessage());
        }
    }

    @PostMapping("/{assessmentId}/uploadScalpImage")
    public ResponseEntity<String> uploadScalpImage(@PathVariable Long assessmentId, @RequestParam("image") MultipartFile image) {
        try {
            var imageUrl = assessmentService.uploadScalpImage(assessmentId, image);
            return ResponseEntity.status(HttpStatus.OK).body(imageUrl);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to upload scalp image: " + e.getMessage());
        }
    }

    @PostMapping("/{assessmentId}/complete")
    public ResponseEntity<AssessmentResultResponse> completeAssessment(@PathVariable Long assessmentId) {
        try {
            var response = assessmentService.completeAssessment(assessmentId);
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to complete assessment: " + e.getMessage());
        }
    }

    @GetMapping("/{assessmentId}/results")
    public ResponseEntity<AssessmentResultResponse> getResults(@PathVariable Long assessmentId) {
        try {
            var response = assessmentService.getResults(assessmentId);
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (RuntimeException e) {
            throw new RuntimeException("Failed to retrieve assessment results: " + e.getMessage());
        }
    }


}
