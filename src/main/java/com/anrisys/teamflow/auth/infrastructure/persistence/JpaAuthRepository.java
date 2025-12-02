package com.anrisys.teamflow.auth.infrastructure.persistence;

import java.util.Optional;

import com.anrisys.teamflow.auth.domain.entity.AuthSession;
import com.anrisys.teamflow.auth.domain.repository.AuthRepository;
import com.anrisys.teamflow.auth.domain.valueobjects.SessionId;
import com.anrisys.teamflow.auth.infrastructure.model.AuthSessionEntity;
import com.anrisys.teamflow.auth.infrastructure.persistence.mapper.AuthSessionMapper;

public class JpaAuthRepository implements AuthRepository {
	private final AuthSessionMapper sessionMapper;
	private final SpringDataAuthRepository springDataAuthRepository;

	public JpaAuthRepository(AuthSessionMapper sessionMapper, SpringDataAuthRepository springDataAuthRepository) {
		this.sessionMapper = sessionMapper;
		this.springDataAuthRepository = springDataAuthRepository;
	}

	@Override
	public AuthSession save(AuthSession session) {
		AuthSessionEntity entity = sessionMapper.toEntity(session);
		AuthSessionEntity savedEntity = springDataAuthRepository.save(entity);
		return sessionMapper.toDomain(savedEntity);
	}

	@Override
	public Optional<AuthSession> findBySessionId(SessionId sessionId) {
		return springDataAuthRepository.findBySessionId(sessionId.value()).map((session) -> sessionMapper.toDomain(session));
	}

	@Override
	public void deleteRefreshToken(AuthSession session) {
		springDataAuthRepository.delete(sessionMapper.toEntity(session));
	}
}
