package com.traya.onboarding.dto.consultation.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class NotificationSettings {
    @JsonProperty("email_notifications")
    private Boolean emailNotifications;

    @JsonProperty("sms_notifications")
    private Boolean smsNotifications;

    @JsonProperty("push_notifications")
    private Boolean pushNotifications;

//    @JsonProperty("reminder_schedule")
//    private List<ReminderInfo> reminderSchedule;
}
