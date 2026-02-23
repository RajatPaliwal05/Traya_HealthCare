package com.traya.onboarding.dto.consultation.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MeetingInfo {
    @JsonProperty("meeting_link")
    private String meetingLink;

    @JsonProperty("meeting_id")
    private String meetingId;

    @JsonProperty("meeting_password")
    private String meetingPassword;

    @JsonProperty("dial_in_number")
    private String dialInNumber;

    @JsonProperty("platform")
    private String platform; // zoom, google_meet, teams, phone

    @JsonProperty("backup_contact")
    private String backupContact;

    @JsonProperty("technical_support")
    private String technicalSupport;

    @JsonProperty("meeting_instructions")
    private List<String> meetingInstructions;
}
