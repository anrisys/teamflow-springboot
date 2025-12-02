package com.anrisys.teamflow.auth.infrastructure.service;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import org.springframework.stereotype.Component;

import com.anrisys.teamflow.auth.domain.service.TokenHasher;
import com.anrisys.teamflow.auth.domain.valueobjects.HashedToken;

@Component
public class Sha256TokenHasher implements TokenHasher{
	private static final String HASH_ALGORITHM = "SHA-256";

    @Override
    public HashedToken hash(String rawToken) {
        if (rawToken == null || rawToken.trim().isEmpty()) {
            throw new IllegalArgumentException("Raw token cannot be null or empty");
        }
        
        try {
            MessageDigest digest = MessageDigest.getInstance(HASH_ALGORITHM);
            byte[] hashBytes = digest.digest(rawToken.getBytes());
            String encodedHash = Base64.getUrlEncoder().withoutPadding().encodeToString(hashBytes);
            return new HashedToken(encodedHash);
            
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 algorithm not available", e);
        }
    }
    
    @Override
    public boolean verify(String rawToken, HashedToken hashedToken) {
        HashedToken computedHash = hash(rawToken);
        return computedHash.equals(hashedToken);
    }
}
