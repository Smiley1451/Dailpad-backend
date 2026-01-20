# Twilio Dialer Backend

Minimal Spring Boot backend for Android Dialer App using Twilio Programmable Voice.

## Prerequisites

*   Java 17+
*   Maven
*   Twilio Account (Account SID, API Key, API Secret, Phone Number, TwiML App SID)

## Environment Variables

Set the following environment variables before running:

```bash
export TWILIO_ACCOUNT_SID=your_account_sid
export TWILIO_API_KEY=your_api_key
export TWILIO_API_SECRET=your_api_secret
export TWILIO_CALLER_NUMBER=+1234567890
export TWILIO_OUTGOING_APPLICATION_SID=your_twiml_app_sid
```

**Note:** `TWILIO_OUTGOING_APPLICATION_SID` is the SID of a TwiML App created in the Twilio Console.
Configure the TwiML App's Voice Request URL to point to this backend's `/api/voice/twiml` endpoint (e.g., via ngrok for local testing).

## Run Instructions

1.  **Build:**
    ```bash
    ./mvnw clean install
    ```

2.  **Run:**
    ```bash
    ./mvnw spring-boot:run
    ```

## API Usage

### Generate Voice Token

**Request:**

```bash
curl -X POST http://localhost:8080/api/voice/token \
  -H "Content-Type: application/json" \
  -d '{
    "identity": "android_user_1",
    "destination": "+919876543210"
  }'
```

**Response:**

```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCIsImN0eSI6InR3aWxpby1mcGE7dj0xIn0...",
  "expiresIn": 3600,
  "callerId": "+1234567890"
}
```

### TwiML Endpoint (Internal/Webhook)

`POST /api/voice/twiml`

Handles the call logic. Twilio calls this endpoint when the Android app initiates a call.
It returns TwiML to dial the requested number with the configured Caller ID.
