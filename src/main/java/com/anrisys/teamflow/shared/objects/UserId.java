package com.anrisys.teamflow.shared.objects;

import java.util.Objects;
import java.util.UUID;

public class UserId {
	private final UUID value;

	public UserId(UUID id) {
		super();
		this.value = id;
	}

	public static UserId generate() {
		return new UserId(UUID.randomUUID());
	}

	public String toString() {
		return value.toString();
	}

	public static UserId fromString(String id) {
		try {
			return new UserId(UUID.fromString(id));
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
		UserId other = (UserId) obj;
		return Objects.equals(value, other.value);
	}
}
