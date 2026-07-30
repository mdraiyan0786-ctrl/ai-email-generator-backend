package com.raiyan.ai_email_generator_backend.service;

import com.raiyan.ai_email_generator_backend.dto.OllamaRequestDTO;
import com.raiyan.ai_email_generator_backend.dto.OllamaRequestDTO;
import com.raiyan.ai_email_generator_backend.dto.OllamaResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class OllamaService {

    private final RestClient restClient;

    @Value("${ollama.model}")
    private String model;

    public OllamaService(RestClient restClient) {
        this.restClient = restClient;
    }

    public String generateEmail(String prompt) {

        OllamaRequestDTO request = new OllamaRequestDTO();
        request.setModel(model);
        request.setPrompt(prompt);
        request.setStream(false);

        OllamaResponse response = restClient.post()
                .uri("/api/generate")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(OllamaResponse.class);

        if (response == null || response.getResponse() == null) {
            throw new RuntimeException("No response received from Ollama.");
        }

        return response.getResponse();
    }
}