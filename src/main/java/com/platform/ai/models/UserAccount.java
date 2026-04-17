package com.platform.ai.models;

public class UserAccount {
    private String userId;
    private SubscriptionPlan plan;
    private int tokensUsedThisMonth;
    private int requestsThisMinute;

    public UserAccount(String userId, SubscriptionPlan plan) {
        this.userId = userId;
        this.plan = plan;
        this.tokensUsedThisMonth = 0;
        this.requestsThisMinute = 0;
    }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public SubscriptionPlan getPlan() { return plan; }
    public void setPlan(SubscriptionPlan plan) { this.plan = plan; }

    public int getTokensUsedThisMonth() { return tokensUsedThisMonth; }
    public void setTokensUsedThisMonth(int tokensUsedThisMonth) { this.tokensUsedThisMonth = tokensUsedThisMonth; }

    public int getRequestsThisMinute() { return requestsThisMinute; }
    public void setRequestsThisMinute(int requestsThisMinute) { this.requestsThisMinute = requestsThisMinute; }
}
