package com.traya.onboarding.service;

import com.traya.onboarding.dto.ai.HairHealthScore;
import com.traya.onboarding.dto.ai.HairImageAnalysisResult;
import com.traya.onboarding.dto.ai.ScalpAnalysisResult;
import com.traya.onboarding.entity.AssessmentResult;
import com.traya.onboarding.entity.UserRecommendation;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@Service
public interface AIService {

    HairImageAnalysisResult analyzeHairImages(List<MultipartFile> images, Long userId);

    ScalpAnalysisResult analyzeScalpCondition(MultipartFile scalpImage);

    AssessmentResult processAssessmentResults(Long assessmentId, Map<String, Object> responses,
                                              HairImageAnalysisResult imageAnalysisResults);

    HairHealthScore calculateHairHealthScore(AssessmentResult assessmentData);

    UserRecommendation generatePersonalizedRecommendations(Long userId, AssessmentResult assessmentResult);
}
