package com.anrisys.teamflow.chat.infrastructure.entity;

import java.math.BigInteger;
import java.time.Instant;
import java.util.UUID;

import com.anrisys.teamflow.chat.domain.model.Participant.ParticipantRole;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "participants")
public class ParticipantEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private BigInteger id;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "chat_id", nullable = false)
	private ChatEntity chat;
	
	@Column(name = "user_id", nullable = false, updatable = false)
	private UUID userId;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private ParticipantRole role;
	
	@Column(name = "joined_at", nullable = false)
	private Instant joinedAt;

	public ParticipantEntity() {}

	public ParticipantEntity(ChatEntity chat, UUID userId, ParticipantRole role, Instant joinedAt) {
		this.chat = chat;
		this.userId = userId;
		this.role = role;
		this.joinedAt = joinedAt;
	}

	public BigInteger getId() {
		return id;
	}

	public ChatEntity getChat() {
		return chat;
	}

	public UUID getUserId() {
		return userId;
	}

	public ParticipantRole getRole() {
		return role;
	}

	public Instant getJoinedAt() {
		return joinedAt;
	}

	public void setId(BigInteger id) {
		this.id = id;
	}

	public void setChat(ChatEntity chat) {
		this.chat = chat;
	}

	public void setUserId(UUID userId) {
		this.userId = userId;
	}

	public void setRole(ParticipantRole role) {
		this.role = role;
	}

	public void setJoinedAt(Instant joinedAt) {
		this.joinedAt = joinedAt;
	}
	
}
