package com.platform.ai.services.management;

import com.platform.ai.models.SubscriptionPlan;
import com.platform.ai.models.UserAccount;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UserAccountManager {
    
    private final Map<String, UserAccount> users = new ConcurrentHashMap<>();

    // default user for tests
    public UserAccountManager() {
        users.put("default_user", new UserAccount("default_user", SubscriptionPlan.FREE));
    }

    public UserAccount getUser(String userId) {
        // Automatically create FREE account if user doesn't exist
        return users.computeIfAbsent(userId, id -> new UserAccount(id, SubscriptionPlan.FREE));
    }

    public void updateUser(UserAccount user) {
        users.put(user.getUserId(), user);
    }
    
    public Iterable<UserAccount> getAllUsers() {
        return users.values();
    }
}
