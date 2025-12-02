package com.anrisys.teamflow.auth.domain.repository;

import java.util.Optional;

import com.anrisys.teamflow.auth.domain.entity.AuthSession;
import com.anrisys.teamflow.auth.domain.valueobjects.SessionId;

public interface AuthRepository {
	AuthSession save(AuthSession session);
	Optional<AuthSession> findBySessionId(SessionId sessionId);
	void deleteRefreshToken(AuthSession session);
}
