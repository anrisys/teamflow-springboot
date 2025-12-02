package com.anrisys.teamflow.auth.domain.valueobjects;

import java.util.Objects;
import java.util.UUID;

public class SessionId {
	private final UUID value;

	public SessionId(UUID id) {
		this.value = id;
	}

	public static SessionId generate() {
		return new SessionId(UUID.randomUUID());
	}

	public String toString() {
		return value.toString();
	}

	public static SessionId fromString(String id) {
		try {
			return new SessionId(UUID.fromString(id));
		} catch (IllegalArgumentException e) {
			throw new IllegalArgumentException("Invalid UserId: " + id, e);
		}
	}

	public UUID value() {
		return value;
	}

	@Override
	public int hashCode() {
		return Objects.hash(value);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SessionId other = (SessionId) obj;
		return Objects.equals(value, other.value);
	}
}
