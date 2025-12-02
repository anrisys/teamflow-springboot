package com.anrisys.teamflow.auth.infrastructure.persistence;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anrisys.teamflow.auth.infrastructure.model.AuthSessionEntity;

public interface SpringDataAuthRepository extends JpaRepository<AuthSessionEntity, Integer> {
    Optional<AuthSessionEntity> findBySessionId(UUID sessionId);
}
