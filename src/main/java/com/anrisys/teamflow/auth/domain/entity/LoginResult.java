package com.anrisys.teamflow.auth.domain.entity;

import java.time.Duration;

public record LoginResult(String userId, String fullName, String accessToken, String sessionId, String refreshToken, Duration refreshTokenExpiration) {
}