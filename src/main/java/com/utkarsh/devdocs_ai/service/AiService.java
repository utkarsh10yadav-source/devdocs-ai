package com.utkarsh.devdocs_ai.service;

import com.utkarsh.devdocs_ai.client.OllamaClient;
import com.utkarsh.devdocs_ai.dto.ChatResponse;
import org.springframework.stereotype.Service;

@Service
public class AiService {
    private final OllamaClient ollamaClient;

    public AiService(OllamaClient ollamaClient) {
        this.ollamaClient = ollamaClient;
    }

    public ChatResponse chat(String message) {

        String response = ollamaClient.generate(message);

        return new ChatResponse(response);
    }
}