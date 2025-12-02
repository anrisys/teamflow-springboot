package com.anrisys.teamflow.chat.domain.model;

import java.util.Objects;
import java.util.UUID;

public class ChatId {
	private final UUID value;

	public ChatId(UUID id) {
		this.value = id;
	}

	public static ChatId generate() {
		return new ChatId(UUID.randomUUID());
	}

	public String toString() {
		return value.toString();
	}

	public ChatId fromString(String id) {
		try {
			return new ChatId(UUID.fromString(id));
		} catch (IllegalArgumentException e) {
			throw new IllegalArgumentException("Invalid ChatID: " + id, e);
		}
	}

	public UUID getValue() {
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
		ChatId other = (ChatId) obj;
		return Objects.equals(value, other.value);
	}
}
