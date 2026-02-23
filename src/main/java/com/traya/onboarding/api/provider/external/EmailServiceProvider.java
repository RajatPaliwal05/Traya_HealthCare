package com.traya.onboarding.api.provider.external;

import com.traya.onboarding.api.CommunicationServiceAPI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.mail.javamail.JavaMailSender;

@Service
public class EmailServiceProvider {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    private CommunicationServiceAPI communicationServiceAPI;

    public EmailServiceProvider(CommunicationServiceAPI communicationServiceAPI) {
        this.communicationServiceAPI = communicationServiceAPI;
    }

    // TODO: Implement methods to send emails using communicationServiceAPI
    public void sendSimpleEmail(String toEmail, String subject, String text) {

    }
}
