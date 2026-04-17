package com.platform.ai.services.core;

import com.platform.ai.models.GenerationRequest;
import com.platform.ai.models.GenerationResponse;
import org.springframework.stereotype.Service;

import java.util.UUID;

// We don't use @Service here because we'll wire it manually in ServiceChainConfiguration
public class SimulatedAiGenerator implements AiGenerationService {

    @Override
    public GenerationResponse generate(GenerationRequest request) {
        try {
            // Simulate AI heavy processing
            Thread.sleep(1200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        String simulatedResponse = "Here is your simulated AI response to: '" + request.getPrompt() + "' - ID: " + UUID.randomUUID();
        
        // Approximate tokens used (chars / 4)
        int tokensUsed = request.getPrompt().length() / 4 + 10; 
        
        // The guards will have already updated the account limits. 
        // This real subject simply returns what was "generated".
        return new GenerationResponse(simulatedResponse, tokensUsed, 0); // Remaining filled by guards
    }
}
