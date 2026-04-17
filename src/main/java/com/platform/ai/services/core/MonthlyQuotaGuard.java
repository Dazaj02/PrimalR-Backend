package com.platform.ai.services.core;

import com.platform.ai.exceptions.QuotaExhaustedException;
import com.platform.ai.models.GenerationRequest;
import com.platform.ai.models.GenerationResponse;
import com.platform.ai.models.UserAccount;
import com.platform.ai.services.management.UserAccountManager;

public class MonthlyQuotaGuard implements AiGenerationService {

    private final AiGenerationService nextService;
    private final UserAccountManager accountManager;

    public MonthlyQuotaGuard(AiGenerationService nextService, UserAccountManager accountManager) {
        this.nextService = nextService;
        this.accountManager = accountManager;
    }

    @Override
    public GenerationResponse generate(GenerationRequest request) {
        UserAccount account = accountManager.getUser(request.getUserId());
        
        int monthlyLimit = account.getPlan().getMonthlyTokenLimit();
        int estimatedCost = request.getPrompt().length() / 4 + 10; // Same as Simulator.

        if (account.getTokensUsedThisMonth() + estimatedCost > monthlyLimit) {
            throw new QuotaExhaustedException("Monthly token limit reached. Upgrade to PRO.");
        }

        // Token deduction
        account.setTokensUsedThisMonth(account.getTokensUsedThisMonth() + estimatedCost);
        accountManager.updateUser(account);

        // Forward to the real subject (or next chain element)
        GenerationResponse response = nextService.generate(request);
        
        // Populate the remaining count based on guard logic before returning down the stack
        response.setTokensRemaining(monthlyLimit - account.getTokensUsedThisMonth());
        
        return response;
    }
}
