package com.anrisys.teamflow.chat.infrastructure.entity;

import java.math.BigInteger;
import java.time.Instant;
import java.util.Set;
import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "chats")
public class ChatEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private BigInteger id;

	@Column(name = "public_id", nullable = false, updatable = false)
	private UUID publicId;

	@Column(name = "created_at", nullable = false, updatable = false)
	private Instant createdAt;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private String type;

	@OneToMany(mappedBy = "chat", cascade = CascadeType.ALL, orphanRemoval = true)
	private Set<ParticipantEntity> participants;

	@Column(name = "last_message_preview", updatable = false)
	private String lastMessagePreview;

	@Column(name = "last_message_timestamp", updatable = false)
	private Instant lastMessageTimestamp;

	@Column(name = "name")
	private String name;

	public ChatEntity() {
	}

	public ChatEntity(BigInteger id, UUID publicId, Instant createdAt, String type, Set<ParticipantEntity> participants,
			String lastMessagePreview, Instant lastMessageTimestamp, String name) {
		this.id = id;
		this.publicId = publicId;
		this.createdAt = createdAt;
		this.type = type;
		this.participants = participants;
		this.lastMessagePreview = lastMessagePreview;
		this.lastMessageTimestamp = lastMessageTimestamp;
		this.name = name;
	}

	public void setId(BigInteger id) {
		this.id = id;
	}

	public void setPublicId(UUID publicId) {
		this.publicId = publicId;
	}

	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}

	public void setType(String type) {
		this.type = type;
	}

	public void setParticipants(Set<ParticipantEntity> participants) {
		this.participants = participants;
	}

	public void setLastMessagePreview(String lastMessagePreview) {
		this.lastMessagePreview = lastMessagePreview;
	}

	public void setLastMessageTimestamp(Instant lastMessageTimestamp) {
		this.lastMessageTimestamp = lastMessageTimestamp;
	}

	public void setName(String name) {
		this.name = name;
	}

	public BigInteger getId() {
		return id;
	}

	public UUID getPublicId() {
		return publicId;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public String getType() {
		return type;
	}

	public Set<ParticipantEntity> getParticipants() {
		return participants;
	}

	public String getLastMessagePreview() {
		return lastMessagePreview;
	}

	public Instant getLastMessageTimestamp() {
		return lastMessageTimestamp;
	}

	public String getName() {
		return name;
	}

}
