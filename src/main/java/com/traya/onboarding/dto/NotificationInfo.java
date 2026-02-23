package com.traya.onboarding.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class NotificationInfo {
    @JsonProperty("notification_type")
    private String notificationType; // progress_update, validation_error, completion_reminder

    @JsonProperty("message")
    private String message;

    @JsonProperty("priority")
    private String priority; // low, medium, high, urgent

    @JsonProperty("action_required")
    private Boolean actionRequired;

    @JsonProperty("action_url")
    private String actionUrl;

    @JsonProperty("expires_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime expiresAt;
}
