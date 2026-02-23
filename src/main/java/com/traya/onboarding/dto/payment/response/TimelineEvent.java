package com.traya.onboarding.dto.payment.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TimelineEvent {
    @JsonProperty("event_type")
    private String eventType; // initiated, approved, processing, completed, failed

    @JsonProperty("event_description")
    private String eventDescription;

    @JsonProperty("event_timestamp")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime eventTimestamp;

    @JsonProperty("performed_by")
    private String performedBy; // system, user, admin, gateway

    @JsonProperty("event_details")
    private Map<String, String> eventDetails;

    @JsonProperty("status_before")
    private String statusBefore;

    @JsonProperty("status_after")
    private String statusAfter;
}
