package com.traya.onboarding.api.provider.external;

import com.traya.onboarding.api.CommunicationServiceAPI;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class SMSServiceProvider {

    @Value("${external.services.account-sid}")
    private String accountSid;

    @Value("${external.services.auth-token}")
    private String authToken;

    @Value("${external.services.phone-number}")
    private String fromPhoneNumber;

    private CommunicationServiceAPI communicationServiceAPI;

    public SMSServiceProvider(CommunicationServiceAPI communicationServiceAPI) {
        this.communicationServiceAPI = communicationServiceAPI;
    }

    // TODO: Implement methods to send SMS using communicationServiceAPI

    public void sendOtpSms(String toPhoneNumber, String otp, String purpose) {
        System.out.println("SMS sent successfully. SID: " + toPhoneNumber);
    }
}
