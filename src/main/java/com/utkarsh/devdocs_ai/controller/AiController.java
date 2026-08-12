package com.utkarsh.devdocs_ai.controller;

import com.utkarsh.devdocs_ai.dto.ChatRequest;
import com.utkarsh.devdocs_ai.dto.ChatResponse;
import com.utkarsh.devdocs_ai.service.AiService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request) {

        return aiService.chat(request.getMessage());
    }
}