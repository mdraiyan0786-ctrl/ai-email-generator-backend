package com.raiyan.ai_email_generator_backend.service;

import com.raiyan.ai_email_generator_backend.dto.EmailRequestDTO;
import com.raiyan.ai_email_generator_backend.dto.EmailResponseDTO;
import org.springframework.stereotype.Service;


@Service
public class EmailService {


    private final OllamaService ollamaService;

    public EmailService(OllamaService ollamaService) {
        this.ollamaService = ollamaService;
    }


    public EmailResponseDTO generateEmail(EmailRequestDTO request) {


        String prompt = """
            
            Write a %s email.

            Receiver: %s

            Subject: %s

            Message:
            %s

            Generate only the email content.
            
            """.formatted(
                request.getTone(),
                request.getReceiver(),
                request.getSubject(),
                request.getMessage()
        );


        String email = ollamaService.generateEmail(prompt);


        return new EmailResponseDTO(email);

    }

}
