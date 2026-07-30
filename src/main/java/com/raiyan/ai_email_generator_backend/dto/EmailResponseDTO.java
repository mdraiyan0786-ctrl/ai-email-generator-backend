package com.raiyan.ai_email_generator_backend.dto;

public class EmailResponseDTO {
    private String generatedEmail;


    public EmailResponseDTO(String generatedEmail) {
        this.generatedEmail = generatedEmail;
    }


    public String getGeneratedEmail() {
        return generatedEmail;
    }


    public void setGeneratedEmail(String generatedEmail) {
        this.generatedEmail = generatedEmail;
    }
}
