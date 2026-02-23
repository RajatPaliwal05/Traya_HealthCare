package com.traya.onboarding.entity;

import com.traya.onboarding.enums.ResponseType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


/**
 * Response entity for tracking system responses and API responses
 */
@Getter
@Setter
@Entity
@Table(name = "responses")
public class Response {
    @Id
    private Long id;
    private String requestId;
    @Column(name = "user_id")
    private Long userId;

    @Enumerated(EnumType.STRING)
    private ResponseType responseType;

    private String message;
    private String details;
    private String statusCode;
    private String httpMethod;
    private String requestPayload;
    private String responsePayload;
    private Boolean isSuccessful;

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    private User user;

}
