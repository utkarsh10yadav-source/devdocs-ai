package com.utkarsh.devdocs_ai.client;

import com.utkarsh.devdocs_ai.dto.OllamaGenerateRequest;
import com.utkarsh.devdocs_ai.dto.OllamaGenerateResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class OllamaClient {

    private final RestClient restClient;

    public OllamaClient(RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder
                .baseUrl("http://localhost:11434")
                .build();
    }

    public String generate(String prompt) {

        OllamaGenerateRequest request =
                new OllamaGenerateRequest(
                        "qwen2.5:1.5b",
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