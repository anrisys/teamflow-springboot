package com.anrisys.teamflow.auth.domain.service;

import java.sql.Date;

import com.anrisys.teamflow.auth.domain.entity.JwtClaims;
import com.anrisys.teamflow.shared.objects.UserId;

public interface AccessTokenService {
	String generateAccessToken(UserId userId, String fullName);
	JwtClaims validateAccessToken(String token);
	String extractUserId(String token);
	Date extractExpiration(String token);
}
