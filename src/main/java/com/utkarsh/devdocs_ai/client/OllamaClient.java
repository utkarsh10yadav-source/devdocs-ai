package com.utkarsh.devdocs_ai.client;

import com.utkarsh.devdocs_ai.dto.OllamaGenerateRequest;
import com.utkarsh.devdocs_ai.dto.OllamaGenerateResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class OllamaClient {

    private final RestClient restClient;

    private final String model;

    public OllamaClient(RestClient.Builder restClientBuilder,
                        @Value("${ollama.base-url}") String baseUrl,
                        @Value("${ollama.model}") String model) {
        this.restClient = restClientBuilder
                .baseUrl(baseUrl)
                .build();
        this.model = model;
    }

    public String generate(String prompt) {

        OllamaGenerateRequest request =
                new OllamaGenerateRequest(
                        model,
                        prompt,
                        false
                );

        OllamaGenerateResponse response = restClient
                .post()
                .uri("/api/generate")
                .body(request)
                .retrieve()
                .body(OllamaGenerateResponse.class);

        return response.getResponse();
    }
}