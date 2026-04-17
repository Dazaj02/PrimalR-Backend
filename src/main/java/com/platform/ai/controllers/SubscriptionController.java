package com.platform.ai.controllers;

import com.platform.ai.models.SubscriptionPlan;
import com.platform.ai.models.UserAccount;
import com.platform.ai.services.management.UsageHistoryTracker;
import com.platform.ai.services.management.UserAccountManager;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/quota")
@CrossOrigin(origins = "*") // Allows React frontend to hit backend
public class SubscriptionController {

    private final UserAccountManager accountManager;
    private final UsageHistoryTracker historyTracker;

    public SubscriptionController(UserAccountManager accountManager, UsageHistoryTracker historyTracker) {
        this.accountManager = accountManager;
        this.historyTracker = historyTracker;
    }

    @PostMapping("/upgrade")
    public String upgradePlan(@RequestParam(defaultValue = "default_user") String userId, 
                              @RequestParam(defaultValue = "PRO") String planName) {
        UserAccount account = accountManager.getUser(userId);
        
        try {
            SubscriptionPlan newPlan = SubscriptionPlan.valueOf(planName.toUpperCase());
            account.setPlan(newPlan);
            accountManager.updateUser(account);
            return "Upgrade successful. Now on " + newPlan.name() + " plan.";
        } catch (IllegalArgumentException e) {
            return "Invalid plan name provided.";
        }
    }

    @GetMapping("/history")
    public List<Integer> getUsageHistory(@RequestParam(defaultValue = "default_user") String userId) {
        return historyTracker.getLast7DaysUsage(userId);
    }

    @GetMapping("/status")
    public Map<String, Object> getStatus(@RequestParam(defaultValue = "default_user") String userId) {
        UserAccount account = accountManager.getUser(userId);
        Map<String, Object> status = new HashMap<>();
        status.put("plan", account.getPlan().name());
        status.put("usedTokens", account.getTokensUsedThisMonth());
        status.put("totalTokens", account.getPlan().getMonthlyTokenLimit());
        status.put("requestsThisMinute", account.getRequestsThisMinute());
        status.put("rpmLimit", account.getPlan().getRequestsPerMinuteLimit());
        return status;
    }
}
