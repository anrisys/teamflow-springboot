package com.anrisys.teamflow.auth.infrastructure.service;

import java.security.SecureRandom;
import java.util.Base64;

import org.springframework.stereotype.Component;

import com.anrisys.teamflow.auth.domain.valueobjects.SessionId;
import com.anrisys.teamflow.auth.exceptions.InvalidTokenException;

/**
 * Generates the cryptographic secure raw token and constructs the final cookie value.
 */
@Component
public class RefreshTokenGenerator {
    
    // 32 bytes of randomness ensures 256 bits of security (highly resistant to brute force)
    private static final int TOKEN_LENGTH_BYTES = 32; 

    private final SecureRandom secureRandom = new SecureRandom();
    
    /**
     * Generates a cryptographic secure random raw token string.
     * @return A Base64-encoded random string.
     */
    public String generateRawToken() {
        byte[] randomBytes = new byte[TOKEN_LENGTH_BYTES];
        secureRandom.nextBytes(randomBytes);
        // URL-safe Base64 encoding to avoid issues in HTTP headers/cookies
        return Base64.getUrlEncoder().withoutPadding().encodeToString(randomBytes);
    }

    /**
     * Combines the session ID and the raw token for the HttpOnly cookie value.
     * Format: [Session UUID].[Raw Token Base64]
     */
    public String createCookieValue(SessionId sessionId, String rawToken) {
        // Use the UUID string for the session identifier
        return sessionId.value().toString() + "." + rawToken;
    }
    
    /**
     * Extracts the sessionId and rawToken from the cookie value.
     * @param cookieValue The full value from the client's cookie.
     * @return A String array [sessionIdString, rawTokenString].
     * @throws IllegalArgumentException if the format is invalid.
     */
    public String[] splitCookieValue(String cookieValue) {
        if (cookieValue == null || !cookieValue.contains(".")) {
            throw new InvalidTokenException("Invalid refresh token format.");
        }
        String[] parts = cookieValue.split("\\.", 2);
        if (parts.length != 2) {
             throw new InvalidTokenException("Refresh token must contain exactly one separator.");
        }
        return parts;
    }
}
