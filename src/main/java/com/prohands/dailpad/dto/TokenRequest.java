package com.prohands.dailpad.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TokenRequest {
    @JsonProperty("identity")
    private String identity;

    @JsonProperty("destination")
    private String destination;

    public TokenRequest() {
    }

    public TokenRequest(String identity, String destination) {
        this.identity = identity;
        this.destination = destination;
    }

    public String getIdentity() {
        return identity;
    }

    public void setIdentity(String identity) {
        this.identity = identity;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }
}
