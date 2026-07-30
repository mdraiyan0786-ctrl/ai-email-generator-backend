package com.raiyan.ai_email_generator_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
@Configuration
public class RestClientConfig {

    @Bean
    public RestClient restClient() {
        return RestClient.create("http://localhost:11434");
    }
}
