package com.sachin.portfolio.service;

import com.sachin.portfolio.dto.ContactRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${app.recipient-email}")
    private String recipientEmail;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendContactEmail(ContactRequest request) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(recipientEmail);
        message.setReplyTo(request.getEmail());
        message.setSubject("[Portfolio Contact] " + request.getSubject());
        message.setText(
                "New message from your portfolio contact form\n\n"
                        + "Name: " + request.getName() + "\n"
                        + "Email: " + request.getEmail() + "\n"
                        + "Subject: " + request.getSubject() + "\n\n"
                        + "Message:\n"
                        + request.getMessage()
        );

        mailSender.send(message);
    }
}
