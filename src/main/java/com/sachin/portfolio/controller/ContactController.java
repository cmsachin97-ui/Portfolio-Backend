package com.sachin.portfolio.controller;

import com.sachin.portfolio.dto.ContactRequest;
import com.sachin.portfolio.entity.ContactMessage;
import com.sachin.portfolio.repository.ContactMessageRepository;
import com.sachin.portfolio.service.EmailService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ContactController {

    private final EmailService emailService;
    private final ContactMessageRepository messageRepository;

    public ContactController(EmailService emailService, ContactMessageRepository messageRepository) {
        this.emailService = emailService;
        this.messageRepository = messageRepository;
    }

    @PostMapping("/contact")
    public ResponseEntity<Map<String, String>> sendContactMessage(
            @Valid @RequestBody ContactRequest request
    ) {
        // Save message to database
        ContactMessage contactMessage = new ContactMessage(
                request.getName(),
                request.getEmail(),
                request.getSubject(),
                request.getMessage(),
                LocalDateTime.now()
        );
        messageRepository.save(contactMessage);

        // Send email (optional if email host is not set up)
        try {
            emailService.sendContactEmail(request);
        } catch (Exception e) {
            System.err.println("Email delivery failed: " + e.getMessage());
            return ResponseEntity.ok(Map.of("message", "Message saved to database successfully (email notification skipped)."));
        }

        return ResponseEntity.ok(Map.of("message", "Message sent and saved successfully"));
    }
}
