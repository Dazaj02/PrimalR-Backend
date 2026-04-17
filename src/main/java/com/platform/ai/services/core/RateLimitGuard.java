package com.platform.ai.services.core;

import com.platform.ai.exceptions.RateLimitExceededException;
import com.platform.ai.models.GenerationRequest;
import com.platform.ai.models.GenerationResponse;
import com.platform.ai.models.UserAccount;
import com.platform.ai.services.management.UserAccountManager;

public class RateLimitGuard implements AiGenerationService {

    private final AiGenerationService nextService;
    private final UserAccountManager accountManager;

    public RateLimitGuard(AiGenerationService nextService, UserAccountManager accountManager) {
        this.nextService = nextService;
        this.accountManager = accountManager;
    }

    @Override
    public GenerationResponse generate(GenerationRequest request) {
        UserAccount account = accountManager.getUser(request.getUserId());
        
        int rpmLimit = account.getPlan().getRequestsPerMinuteLimit();

        if (account.getRequestsThisMinute() >= rpmLimit) {
            // Ideally, you calculate actual retry based on exact timestamps per request,
            // but for Workshop, throwing 429 directly works fine.
            throw new RateLimitExceededException("Rate Limit Exceeded for " + account.getPlan().name() + " tier.");
        }

        // Increment the concurrent requests
        account.setRequestsThisMinute(account.getRequestsThisMinute() + 1);
        accountManager.updateUser(account);

        // Forward logic
        return nextService.generate(request);
    }
}
