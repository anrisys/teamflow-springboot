package com.anrisys.teamflow.chat.infrastructure.entity;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "messages")
public class MessageEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	@Column(name = "chat_id", nullable = false)
	private UUID chatId;

	@Column(name = "sender_id", nullable = false, updatable = false)
	private UUID senderId;

	@Column(name = "recipient_id", updatable = false)
	private UUID recipientId;

	@Column(name = "content", nullable = false)
	private String content;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private String status;
	
	@Column(name = "created_at", nullable = false, updatable = false)
	private Instant createdAt;

	public MessageEntity() {
	}

	public MessageEntity(UUID id, UUID chatId, UUID senderId, UUID recipientId, String content, String status,
			Instant createdAt) {
		super();
		this.id = id;
		this.chatId = chatId;
		this.senderId = senderId;
		this.recipientId = recipientId;
		this.content = content;
		this.status = status;
		this.createdAt = createdAt;
	}

	public UUID getId() {
		return id;
	}

	public UUID getChatId() {
		return chatId;
	}

	public UUID getSenderId() {
		return senderId;
	}

	public UUID getRecipientId() {
		return recipientId;
	}

	public String getContent() {
		return content;
	}

	public String getStatus() {
		return status;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public void setChatId(UUID chatId) {
		this.chatId = chatId;
	}

	public void setSenderId(UUID senderId) {
		this.senderId = senderId;
	}

	public void setRecipientId(UUID recipientId) {
		this.recipientId = recipientId;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}
}
