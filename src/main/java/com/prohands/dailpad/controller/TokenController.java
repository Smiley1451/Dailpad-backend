package com.prohands.dailpad.controller;

import com.prohands.dailpad.dto.TokenRequest;
import com.prohands.dailpad.dto.TokenResponse;
import com.prohands.dailpad.service.TwilioTokenService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/voice")
@CrossOrigin(origins = "*") // Enable CORS for Android app requests
public class TokenController {

    private final TwilioTokenService tokenService;

    public TokenController(TwilioTokenService tokenService) {
        this.tokenService = tokenService;
    }

    @PostMapping("/token")
    public TokenResponse generateToken(@RequestBody(required = false) TokenRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Request body is missing. Ensure you are sending a POST request with a JSON body containing 'identity' and 'destination'.");
        }
        return tokenService.generateToken(request);
    }
}
