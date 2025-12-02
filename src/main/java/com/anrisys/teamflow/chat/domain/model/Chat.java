package com.anrisys.teamflow.chat.domain.model;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

import com.anrisys.teamflow.chat.domain.model.Participant.ParticipantRole;
import com.anrisys.teamflow.chat.exceptions.NotChatParticipantException;
import com.anrisys.teamflow.chat.infrastructure.entity.ChatEntity;
import com.anrisys.teamflow.shared.objects.UserId;

public class Chat {
	public enum ChatType {
		PERSONAL, GROUP
	}
	
	private final ChatId id;
	private final Instant createdAt;
	private final ChatType type;
	private Set<Participant> participants;
	private String lastMessagePreview;
	private Instant lastMessageTimestamp;
	private String name;
	
	private Chat(ChatId id, Instant createdAt, ChatType type, Set<Participant> participants, String lastMessagePreview,
			Instant lastMessageTimestamp, String name) {
		this.id = id;
		this.createdAt = createdAt;
		this.type = type;
		this.participants = participants;
		this.lastMessagePreview = lastMessagePreview;
		this.lastMessageTimestamp = lastMessageTimestamp;
		this.name = name;
	}
	
	public static Chat fromDB(ChatEntity entity, Set<Participant> participants) {
		return new Chat(new ChatId(entity.getPublicId()), entity.getCreatedAt(), ChatType.valueOf(entity.getType()), participants, entity.getLastMessagePreview(), entity.getLastMessageTimestamp(), entity.getName());
	}

	public static Chat createPersonalChat(UserId sender, UserId recipient, String message) {
		ChatId id = ChatId.generate();
		Instant createdAt = Instant.now();
		Set<Participant> participants = new HashSet<>();
		participants.add(Participant.generate(sender, ParticipantRole.MEMBER, createdAt));
		participants.add(Participant.generate(recipient, ParticipantRole.MEMBER, createdAt));
		Message firstMsg = Message.createMessage(MessageId.generate(), id, sender, recipient, message, createdAt);
		return new Chat(id, createdAt, ChatType.PERSONAL, participants, firstMsg.getMessagePreview(), firstMsg.getCreatedAt(), null);
	}

	public Message sendMessage(UserId sender, UserId recipient, String content) {
		validateParticipant(sender);
		MessageId msgId = MessageId.generate();
		Instant createdAt = Instant.now();
		return Message.createMessage(msgId, this.id, sender, recipient, content, createdAt);
	}
	
	private void validateParticipant(UserId user) {
		boolean isparticipant = participants.stream().anyMatch(p -> p.getUserId().equals(user));
		if (!isparticipant) {
			throw new NotChatParticipantException();
		}
	}

	public Set<Participant> getParticipants() {
		return participants;
	}

	public ChatType getType() {
		return type;
	}

	public void setName(String name) {
		this.name = name;
	}

	public ChatId getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public String getLastMessagePreview() {
		return lastMessagePreview;
	}

	public Instant getLastMessageTimestamp() {
		return lastMessageTimestamp;
	}

	public void setLastMessagePreview(String lastMessagePreview) {
		this.lastMessagePreview = lastMessagePreview;
	}

	public void setLastMessageTimestamp(Instant lastMessageTimestamp) {
		this.lastMessageTimestamp = lastMessageTimestamp;
	}
}
