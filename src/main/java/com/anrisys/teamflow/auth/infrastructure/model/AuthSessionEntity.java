package com.anrisys.teamflow.auth.infrastructure.model;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "auth_sessions")
public class AuthSessionEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name = "session_id", nullable = false, unique = true, updatable = false)
	private UUID sessionId;
	@Column(name = "user_id", nullable = false, updatable = false)
	private UUID userId;
	@Column(name = "refresh_token_hash", nullable = false, updatable = true)
	private String refreshTokenHash;
	@Column(name = "expires_at", nullable = false, updatable = false)
	private Instant expiresAt;
	@Column(name = "last_refreshed_at", nullable = false, updatable = true)
	private Instant lastRefreshedAt;
	@Column(name = "created_at", nullable = false, updatable = false)
	private Instant createdAt;

	public AuthSessionEntity() {}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public UUID getSessionId() {
		return sessionId;
	}

	public void setSessionId(UUID sessionId) {
		this.sessionId = sessionId;
	}

	public UUID getUserId() {
		return userId;
	}

	public void setUserId(UUID userId) {
		this.userId = userId;
	}

	public String getRefreshTokenHash() {
		return refreshTokenHash;
	}

	public void setRefreshTokenHash(String refreshTokenHash) {
		this.refreshTokenHash = refreshTokenHash;
	}

	public Instant getExpiresAt() {
		return expiresAt;
	}

	public void setExpiresAt(Instant expiresAt) {
		this.expiresAt = expiresAt;
	}

	public Instant getLastRefreshedAt() {
		return lastRefreshedAt;
	}

	public void setLastRefreshedAt(Instant lastRefreshedAt) {
		this.lastRefreshedAt = lastRefreshedAt;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}

}
