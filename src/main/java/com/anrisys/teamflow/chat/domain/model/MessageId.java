package com.anrisys.teamflow.chat.domain.model;

import java.util.Objects;
import java.util.UUID;

public class MessageId {
	private final UUID id;

	public MessageId(UUID id) {
		this.id = id;
	}

	public static MessageId generate() {
		return new MessageId(UUID.randomUUID());
	}

	public String toString() {
		return id.toString();
	}

	public MessageId fromString(String id) {
		try {
			return new MessageId(UUID.fromString(id));
		} catch (IllegalArgumentException e) {
			throw new IllegalArgumentException("Invalid MessageID: " + id, e);
		}
	}

	public UUID value() {
		return id;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		MessageId other = (MessageId) obj;
		return Objects.equals(id, other.id);
	}

}
