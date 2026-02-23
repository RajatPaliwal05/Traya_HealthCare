package com.traya.onboarding.dto.consultation.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentDetails {
    @JsonProperty("appointment_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String appointmentDate;

    @JsonProperty("appointment_time")
    @JsonFormat(pattern = "HH:mm")
    private String appointmentTime;

    @JsonProperty("duration_minutes")
    private Integer durationMinutes;

    @JsonProperty("appointment_type")
    private String appointmentType; // consultation, follow_up, assessment

    @JsonProperty("consultation_mode")
    private String consultationMode; // video, phone, in_person

    @JsonProperty("timezone")
    private String timezone;

    @JsonProperty("location")
    private LocationInfo location;

    @JsonProperty("estimated_end_time")
    @JsonFormat(pattern = "HH:mm")
    private String estimatedEndTime;
}
