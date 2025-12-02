package com.anrisys.teamflow.chat.domain.model;

import java.time.Instant;

import com.anrisys.teamflow.chat.infrastructure.entity.ParticipantEntity;
import com.anrisys.teamflow.shared.objects.UserId;

public class Participant {
	public enum ParticipantRole {
		MEMBER
	}
	
	private final UserId userId;
	private ParticipantRole role;
	private final Instant joinedAt;
	
	private Participant(UserId userId, ParticipantRole role, Instant joinedAt) {
		super();
		this.userId = userId;
		this.role = role;
		this.joinedAt = joinedAt;
	}
	
	public static Participant generate(UserId userId, ParticipantRole role, Instant joinedAt) {
		return new Participant(userId, role, joinedAt);
	}
	
	public static Participant fromDB(ParticipantEntity entity) {
		return new Participant(new UserId(entity.getUserId()), entity.getRole(), entity.getJoinedAt());
	}

	public UserId getUserId() {
		return userId;
	}

	public ParticipantRole getRole() {
		return role;
	}

	public Instant getJoinedAt() {
		return joinedAt;
	}

	public void setRole(ParticipantRole role) {
		this.role = role;
	}
}
