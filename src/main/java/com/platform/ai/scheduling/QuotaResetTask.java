package com.platform.ai.scheduling;

import com.platform.ai.models.UserAccount;
import com.platform.ai.services.management.UserAccountManager;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class QuotaResetTask {

    private final UserAccountManager accountManager;

    public QuotaResetTask(UserAccountManager accountManager) {
        this.accountManager = accountManager;
    }

    // Runs every 60 seconds (rate limiting window)
    @Scheduled(fixedRate = 60000)
    public void resetMinutelyLimits() {
        for (UserAccount account : accountManager.getAllUsers()) {
            account.setRequestsThisMinute(0);
        }
        System.out.println("[Scheduler] Cleared minutely rate-limits for all accounts.");
    }

    // Runs at Midnight on the 1st of every month
    @Scheduled(cron = "0 0 0 1 * ?")
    public void resetMonthlyQuotas() {
        for (UserAccount account : accountManager.getAllUsers()) {
            account.setTokensUsedThisMonth(0);
        }
        System.out.println("[Scheduler] Restored monthly token balances for all accounts.");
    }
}
