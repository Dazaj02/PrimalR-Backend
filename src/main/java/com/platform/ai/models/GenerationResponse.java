package com.platform.ai.models;

public class GenerationResponse {
    private String responseText;
    private int tokensUsed;
    private int tokensRemaining;

    // Constructors
    public GenerationResponse() {}
    public GenerationResponse(String responseText, int tokensUsed, int tokensRemaining) {
        this.responseText = responseText;
        this.tokensUsed = tokensUsed;
        this.tokensRemaining = tokensRemaining;
    }

    public String getResponseText() { return responseText; }
    public void setResponseText(String responseText) { this.responseText = responseText; }

    public int getTokensUsed() { return tokensUsed; }
    public void setTokensUsed(int tokensUsed) { this.tokensUsed = tokensUsed; }

    public int getTokensRemaining() { return tokensRemaining; }
    public void setTokensRemaining(int tokensRemaining) { this.tokensRemaining = tokensRemaining; }
}
