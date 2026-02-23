package com.traya.onboarding.dto.recommendation.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ExerciseFeedback {
    @Min(value = 1, message = "Exercise rating must be at least 1")
    @Max(value = 5, message = "Exercise rating cannot exceed 5")
    private Integer rating;

    private Boolean followingRegularly = false;
    private Integer daysPerWeekFollowed;
    private String mostEnjoyedExercises;
    private String leastEnjoyedExercises;
    private String difficultyFaced;
}
