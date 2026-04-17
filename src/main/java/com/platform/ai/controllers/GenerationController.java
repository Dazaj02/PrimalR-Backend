package com.platform.ai.controllers;

import com.platform.ai.models.GenerationRequest;
import com.platform.ai.models.GenerationResponse;
import com.platform.ai.services.core.AiGenerationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Allows requests from Vercel
public class GenerationController {

    private final AiGenerationService aiGenerationService;

    // Spring will automatically inject the configured chain from ServiceChainConfiguration
    public GenerationController(AiGenerationService aiGenerationService) {
        this.aiGenerationService = aiGenerationService;
    }

    @PostMapping("/generate")
    public GenerationResponse generate(@RequestBody GenerationRequest request) {
        // Defaults to a test user if none is provided structure
        if(request.getUserId() == null || request.getUserId().isEmpty()) {
            request.setUserId("default_user");
        }
        return aiGenerationService.generate(request);
    }
}
