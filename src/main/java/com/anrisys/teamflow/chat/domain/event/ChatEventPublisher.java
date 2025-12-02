package com.anrisys.teamflow.chat.domain.event;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import com.anrisys.teamflow.chat.domain.model.Chat;
import com.anrisys.teamflow.chat.domain.model.Message;

@Component
public class ChatEventPublisher {
	private final ApplicationEventPublisher eventPublisher;
	
	public ChatEventPublisher(ApplicationEventPublisher eventPublisher) {
		super();
		this.eventPublisher = eventPublisher;
	}

	public void publishMessageEvent(Chat chat, Message message) {
		eventPublisher.publishEvent(new MessageSentEvent(chat.getId(), message.getId(), message.getSenderId(), message.getContent(), message.getCreatedAt()));
	}
}
