package com.platform.ai.models;

public enum SubscriptionPlan {
    FREE(100, 5),          // 100 tokens/month, 5 requests/minute
    PRO(1000, 20),         // 1000 tokens/month, 20 requests/minute
    ENTERPRISE(10000, 60); // 10000 tokens/month, 60 requests/minute

    private final int monthlyTokenLimit;
    private final int requestsPerMinuteLimit;

    SubscriptionPlan(int monthlyTokenLimit, int requestsPerMinuteLimit) {
        this.monthlyTokenLimit = monthlyTokenLimit;
        this.requestsPerMinuteLimit = requestsPerMinuteLimit;
    }

    public int getMonthlyTokenLimit() { return monthlyTokenLimit; }
    public int getRequestsPerMinuteLimit() { return requestsPerMinuteLimit; }
}
