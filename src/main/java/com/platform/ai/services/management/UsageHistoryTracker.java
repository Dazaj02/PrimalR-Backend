package com.platform.ai.services.management;

import com.platform.ai.models.UserAccount;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;

@Service
public class UsageHistoryTracker {

    private final UserAccountManager accountManager;

    public UsageHistoryTracker(UserAccountManager accountManager) {
        this.accountManager = accountManager;
    }

    // Simulating 7 days of token usage history for the workshop
    public List<Integer> getLast7DaysUsage(String userId) {
        UserAccount account = accountManager.getUser(userId);
        
        // Return dummy data reflecting previous day usage, but append TODAY'S usage at the end
        return Arrays.asList(450, 120, 800, 300, 50, 0, account.getTokensUsedThisMonth()); 
    }
}
