package com.prohands.dailpad.service;

import com.prohands.dailpad.dto.TokenRequest;
import com.prohands.dailpad.dto.TokenResponse;
import com.twilio.jwt.accesstoken.AccessToken;
import com.twilio.jwt.accesstoken.VoiceGrant;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class TwilioTokenService {

    @Value("${twilio.account-sid}")
    private String accountSid;

    @Value("${twilio.api-key}")
    private String apiKey;

    @Value("${twilio.api-secret}")
    private String apiSecret;

    @Value("${twilio.caller-number}")
    private String callerNumber;

    @Value("${twilio.outgoing-application-sid}")
    private String outgoingApplicationSid;

    // Token validity in seconds (1 hour)
    private static final int TOKEN_TTL = 3600;

    public TokenResponse generateToken(TokenRequest request) {
        VoiceGrant grant = new VoiceGrant();
        grant.setOutgoingApplicationSid(outgoingApplicationSid);
        grant.setIncomingAllow(false); // Outgoing only

        AccessToken token = new AccessToken.Builder(
                accountSid,
                apiKey,
                apiSecret
        ).identity(request.getIdentity()).grant(grant).ttl(TOKEN_TTL).build();

        return new TokenResponse(token.toJwt(), TOKEN_TTL, callerNumber);
    }
}
