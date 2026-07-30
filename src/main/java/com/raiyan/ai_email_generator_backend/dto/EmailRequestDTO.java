package com.raiyan.ai_email_generator_backend.dto;

public class EmailRequestDTO {
    private String receiver;

    private String subject;

    private String message;

    private String tone;


    // Getter and Setter for receiver

    public String getReceiver() {
        return receiver;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }


    // Getter and Setter for subject

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }


    // Getter and Setter for message

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }


    // Getter and Setter for tone

    public String getTone() {
        return tone;
    }

    public void setTone(String tone) {
        this.tone = tone;
    }
}
