package com.anrisys.teamflow.chat.domain.model;

import java.time.Instant;

import com.anrisys.teamflow.chat.infrastructure.entity.MessageEntity;
import com.anrisys.teamflow.shared.objects.UserId;

public class Message {
	public enum MessageStatus {
		READ,
		SENT,
		DELIVERED
	}
	
	private final MessageId id;
	private final ChatId chatId;
	private final UserId senderId;
	private final UserId recipientId;
	private String content;
	private MessageStatus status;
	private final Instant createdAt;
	
	private Message(MessageId id, ChatId chatId, UserId senderId, UserId recipientId, String content,
			MessageStatus status, Instant createdAt) {
		this.id = id;
		this.chatId = chatId;
		this.senderId = senderId;
		this.recipientId = recipientId;
		this.content = content;
		this.status = status;
		this.createdAt = createdAt;
	}

	public static Message fromDB(MessageEntity entity) {
		return new Message(
				new MessageId(entity.getId()), 
				new ChatId(entity.getChatId()), 
				new UserId(entity.getSenderId()), 
				new UserId(entity.getRecipientId()),
				entity.getContent(), 
				MessageStatus.valueOf(entity.getStatus()),
				entity.getCreatedAt()
		);
	}
	
	public static Message createMessage(MessageId id, ChatId chatId, UserId sender, UserId recipient, String content, Instant createdAt) {
		return new Message(id, chatId, sender, recipient, content, MessageStatus.SENT, createdAt);
	}
	
	public String getMessagePreview() {
		String preview = "";
		if (content.length() < 100) {
			preview = content;
		} else {
			preview = content.substring(0, 100);
		}
		return preview;
	}

	public MessageId getId() {
		return id;
	}

	public ChatId getChatId() {
		return chatId;
	}

	public UserId getSenderId() {
		return senderId;
	}

	public UserId getRecipientId() {
		return recipientId;
	}

	public String getContent() {
		return content;
	}

	public MessageStatus getStatus() {
		return status;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public void setStatus(MessageStatus status) {
		this.status = status;
	}
}
