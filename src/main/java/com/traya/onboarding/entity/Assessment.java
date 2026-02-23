package com.traya.onboarding.entity;

import com.traya.onboarding.enums.AssessmentStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

import com.traya.onboarding.dto.assesment.AssessmentResponse;

@Entity
@Table(name = "assessments")
@Getter
@Setter
public class Assessment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    private AssessmentStatus status;
    private Integer totalQuestions;
    private Integer answeredQuestions;
    private Double overallScore;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;

    @OneToMany(mappedBy = "userId", cascade = CascadeType.ALL)
    private List<Response> responses;
}
