package com.platform.ai.services.config;

import com.platform.ai.services.core.AiGenerationService;
import com.platform.ai.services.core.MonthlyQuotaGuard;
import com.platform.ai.services.core.RateLimitGuard;
import com.platform.ai.services.core.SimulatedAiGenerator;
import com.platform.ai.services.management.UserAccountManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServiceChainConfiguration {

    private final UserAccountManager accountManager;

    public ServiceChainConfiguration(UserAccountManager accountManager) {
        this.accountManager = accountManager;
    }

    @Bean
    public AiGenerationService configuredGenerationService() {
        // Instantiate Chain of Responsibility / Guarding pattern
        
        // Subject
        AiGenerationService realSubject = new SimulatedAiGenerator();
        
        // Decorator / Guard 2 
        AiGenerationService quotaGuard = new MonthlyQuotaGuard(realSubject, accountManager);
        
        // Decorator / Guard 1
        AiGenerationService rateLimitGuard = new RateLimitGuard(quotaGuard, accountManager);

        // The Controller receives the top-most wrapper
        return rateLimitGuard;
    }
}
