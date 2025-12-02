package com.anrisys.teamflow.chat.domain.event;

import java.time.Instant;

import com.anrisys.teamflow.chat.domain.model.ChatId;
import com.anrisys.teamflow.chat.domain.model.MessageId;
import com.anrisys.teamflow.shared.objects.UserId;

public class MessageSentEvent {
	private final ChatId chatId;
	private final MessageId messageId;
	private final UserId senderId;
	private final String content;
	private final Instant timestamp;
	
	public MessageSentEvent(ChatId chatId, MessageId messageId, UserId senderId, String content, Instant timestamp) {
		super();
		this.chatId = chatId;
		this.messageId = messageId;
		this.senderId = senderId;
		this.content = content;
		this.timestamp = timestamp;
	}

	public ChatId getChatId() {
		return chatId;
	}

	public MessageId getMessageId() {
		return messageId;
	}

	public UserId getSenderId() {
		return senderId;
	}

	public String getContent() {
		return content;
	}

	public Instant getTimestamp() {
		return timestamp;
	}
}
