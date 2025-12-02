package com.anrisys.teamflow.auth.domain.entity;

import java.util.Map;
import java.util.UUID;

import com.anrisys.teamflow.shared.objects.UserId;

import io.jsonwebtoken.Claims;

public record JwtClaims(UserId userId, String fullName) {
    public Map<String, Object> toClaims() {
        return Map.of(
            "userId", userId.value().toString(),
            "fullName", fullName
        );
    }
    
    public static JwtClaims fromJwtClaims(Claims claims) {
    	return new JwtClaims(
    	        new UserId(UUID.fromString(claims.getSubject())),
    	        claims.get("name", String.class)
    	    );
    }
}