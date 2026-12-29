
package com.example.event.demo.event.manager.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String senderEmail;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendRegistrationConfirmation(
            String recipientEmail,
            String participantName,
            String eventName,
            Long registrationId) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom(senderEmail);
        message.setTo(recipientEmail);
        message.setSubject("EventHub - Registration Confirmation");

        message.setText(
                "Hello " + participantName + ",\n\n" +
                "Your event registration was successful!\n\n" +
                "Event: " + eventName + "\n" +
                "Registration ID: " + registrationId + "\n\n" +
                "Thank you for registering with EventHub.\n\n" +
                "Regards,\n" +
                "EventHub Team"
        );

        mailSender.send(message);
    }
}
