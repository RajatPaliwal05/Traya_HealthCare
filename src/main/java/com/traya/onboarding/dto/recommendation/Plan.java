package com.traya.onboarding.dto.recommendation;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Plan {
    private String planId;
    private String name;
    private String description;
    private Long userId;
    private String assessmentId;
    private Integer duration;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status; // active, completed, paused, cancelled
}
