package com.prohands.dailpad.dto;

public class TokenResponse {
    private String token;
    private int expiresIn;
    private String callerId;

    public TokenResponse(String token, int expiresIn, String callerId) {
        this.token = token;
        this.expiresIn = expiresIn;
        this.callerId = callerId;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public int getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(int expiresIn) {
        this.expiresIn = expiresIn;
    }

    public String getCallerId() {
        return callerId;
    }

    public void setCallerId(String callerId) {
        this.callerId = callerId;
    }
}
