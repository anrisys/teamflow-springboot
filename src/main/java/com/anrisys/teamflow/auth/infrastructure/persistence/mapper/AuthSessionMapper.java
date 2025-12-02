package com.anrisys.teamflow.auth.infrastructure.persistence.mapper;

import org.springframework.stereotype.Component;

import com.anrisys.teamflow.auth.domain.entity.AuthSession;
import com.anrisys.teamflow.auth.domain.valueobjects.HashedToken;
import com.anrisys.teamflow.auth.domain.valueobjects.SessionId;
import com.anrisys.teamflow.auth.infrastructure.model.AuthSessionEntity;
import com.anrisys.teamflow.shared.objects.UserId;

@Component
public class AuthSessionMapper {
	public AuthSession toDomain(AuthSessionEntity entity) {
		SessionId sessionId = new SessionId(entity.getSessionId());
		UserId userId = new UserId(entity.getUserId());
		return AuthSession.reconstitute(sessionId, userId, new HashedToken(entity.getRefreshTokenHash()), entity.getExpiresAt(), entity.getLastRefreshedAt(), entity.getCreatedAt());
	}
	
	public AuthSessionEntity toEntity(AuthSession session) {
		AuthSessionEntity entity = new AuthSessionEntity();
		entity.setSessionId(session.getSessionId().value());
		entity.setUserId(session.getUserId().value());
		entity.setRefreshTokenHash(session.getRefreshTokenHash().getValue());
		entity.setLastRefreshedAt(session.getLastRefreshedAt());
		entity.setExpiresAt(session.getExpiresAt());
		entity.setCreatedAt(session.getCreatedAt());
		return entity;
	}
}
