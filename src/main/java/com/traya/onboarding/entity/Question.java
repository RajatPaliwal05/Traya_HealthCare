package com.traya.onboarding.entity;

import com.traya.onboarding.enums.QuestionCategory;
import com.traya.onboarding.enums.QuestionType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.traya.onboarding.dto.assesment.QuestionOption;

import java.util.List;

@Entity
@Table(name = "questions")
@Getter
@Setter
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String questionText;
    private QuestionType type; // SINGLE_CHOICE, MULTIPLE_CHOICE, IMAGE_UPLOAD, SCALE
    private QuestionCategory category; // HAIR_LOSS, SCALP_HEALTH, LIFESTYLE, etc.
    private Integer weightage;
    private Boolean isActive = true;

}
