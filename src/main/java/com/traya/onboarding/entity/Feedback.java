package com.traya.onboarding.entity;

import com.traya.onboarding.enums.FeedbackType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Field;

@Entity
@Table(name = "feedback")
@Getter
@Setter
public class Feedback {
    @Id
    private Long id;
    @Column(name = "user_id")
    private Long userId;
    private String comments;
    private int rating;
    private FeedbackType feedbackType;
    private String title;
    private String description;

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    private User user;
}
