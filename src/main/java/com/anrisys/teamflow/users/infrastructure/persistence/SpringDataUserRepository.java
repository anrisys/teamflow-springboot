package com.anrisys.teamflow.users.infrastructure.persistence;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anrisys.teamflow.users.infrastructure.entity.UserEntity;

public interface SpringDataUserRepository extends JpaRepository<UserEntity, Integer> {
	Optional<UserEntity> findByPublicId(UUID id);
	Optional<UserEntity> findByEmail(String email);
	Boolean existsByEmail(String email);
}
