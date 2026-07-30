package com.raiyan.ai_email_generator_backend.controller;

import com.raiyan.ai_email_generator_backend.dto.EmailRequestDTO;
import com.raiyan.ai_email_generator_backend.dto.EmailResponseDTO;
import com.raiyan.ai_email_generator_backend.service.EmailService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/email")
@CrossOrigin(origins = "http://localhost:5173")
public class EmailController {


    private final EmailService emailService;


    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }


    @PostMapping("/generate")
    public EmailResponseDTO generateEmail(
            @RequestBody EmailRequestDTO request
    ) {

        return emailService.generateEmail(request);

    }

}