package com.prohands.dailpad.controller;

import com.twilio.twiml.VoiceResponse;
import com.twilio.twiml.voice.Dial;
import com.twilio.twiml.voice.Number;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/voice")
public class CallController {

    @Value("${twilio.caller-number}")
    private String callerNumber;

    @PostMapping(value = "/twiml", produces = "application/xml")
    public String handleVoiceCall(@RequestParam(value = "To", required = false) String to) {
        // Backend Responsibilities:
        // 2. Allow Calling Any Number (Backend must accept destination number from Android)
        // 3. Force Caller ID (Caller ID must always be the configured Twilio phone number)
        // 4. DTMF Support (Backend must not block or modify DTMF - Twilio handles it, we just connect)

        if (to == null || to.isEmpty()) {
            return new VoiceResponse.Builder().build().toXml();
        }

        Number number = new Number.Builder(to).build();
        Dial dial = new Dial.Builder().callerId(callerNumber).number(number).build();
        VoiceResponse response = new VoiceResponse.Builder().dial(dial).build();

        return response.toXml();
    }
}
