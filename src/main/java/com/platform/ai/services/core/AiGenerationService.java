package com.platform.ai.services.core;

import com.platform.ai.models.GenerationRequest;
import com.platform.ai.models.GenerationResponse;

public interface AiGenerationService {
    GenerationResponse generate(GenerationRequest request);
}
