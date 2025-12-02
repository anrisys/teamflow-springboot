package com.anrisys.teamflow.api.auth.dto.response;

public record LoginResponse(String userId, String fullName, String accessToken, String tokenType) {
	public static LoginResponse of(String userId, String userFullName, String accessToken) {
		return new LoginResponse(userId, userFullName, accessToken, "Bearer");
	}
}
