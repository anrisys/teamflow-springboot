package com.anrisys.teamflow.auth.domain.entity;

import java.time.Duration;
import java.time.Instant;
import java.util.Objects;

import com.anrisys.teamflow.auth.domain.valueobjects.HashedToken;
import com.anrisys.teamflow.auth.domain.valueobjects.SessionId;
import com.anrisys.teamflow.shared.objects.UserId;

public class AuthSession {
	private final SessionId sessionId;
	private final UserId userId;
	private HashedToken refreshTokenHash;
	private Instant expiresAt;
	private Instant lastRefreshedAt;
	private final Instant createdAt;
	
    public AuthSession(SessionId sessionId, UserId userId, HashedToken refreshTokenHash, Instant expiresAt,
			Instant lastRefreshedAt, Instant createdAt) {
		super();
		this.sessionId = sessionId;
		this.userId = userId;
		this.refreshTokenHash = refreshTokenHash;
		this.expiresAt = expiresAt;
		this.lastRefreshedAt = lastRefreshedAt;
		this.createdAt = createdAt;
	}

	public static AuthSession createNew(UserId userId, HashedToken refreshTokenHash, Duration validity) {
        Objects.requireNonNull(validity, "validity cannot be null");
        validateValidityDuration(validity);
        
        Instant now = Instant.now();
        return new AuthSession(
            SessionId.generate(),
            userId,
            refreshTokenHash,
            now.plus(validity),
            now, 
            now
        );
    }
	
	public static AuthSession reconstitute(SessionId sessionId, UserId userId, HashedToken refreshTokenHash,
            Instant expiresAt, Instant lastRefreshedAt, Instant createdAt) {
		return new AuthSession(sessionId, userId, refreshTokenHash, expiresAt, lastRefreshedAt, createdAt);
	}
	
	public void refresh(HashedToken newRefreshToken, Duration validity) {
		validateValidityDuration(validity);
		setRefreshTokenHash(newRefreshToken);
		setLastRefreshedAt(Instant.now());
		setExpiresAt(Instant.now().plus(validity));
	}
	
    private static void validateValidityDuration(Duration validity) {
        if (validity.isNegative() || validity.isZero()) {
            throw new IllegalArgumentException("validity must be positive");
        }
        if (validity.toDays() > 30) {
            throw new IllegalArgumentException("Session validity cannot exceed 30 days");
        }
    }
    
    public boolean isExpired() {
    	return Instant.now().isAfter(expiresAt);
    }
	
	public HashedToken getRefreshTokenHash() {
		return refreshTokenHash;
	}

	public void setRefreshTokenHash(HashedToken refreshTokenHash) {
		this.refreshTokenHash = refreshTokenHash;
	}

	public void setExpiresAt(Instant expiresAt) {
		this.expiresAt = expiresAt;
	}

	public Instant getLastRefreshedAt() {
		return this.lastRefreshedAt;
	}

	public void setLastRefreshedAt(Instant lastRefreshedAt) {
		this.lastRefreshedAt = lastRefreshedAt;
	}

	public SessionId getSessionId() {
		return sessionId;
	}

	public UserId getUserId() {
		return userId;
	}

	public Instant getExpiresAt() {
		return expiresAt;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	@Override
	public int hashCode() {
		return Objects.hash(sessionId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		AuthSession other = (AuthSession) obj;
		return Objects.equals(sessionId, other.sessionId);
	}
}
