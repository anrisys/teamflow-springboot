package com.anrisys.teamflow.chat.infrastructure.persistence.mapper;

import com.anrisys.teamflow.chat.domain.model.Message;
import com.anrisys.teamflow.chat.infrastructure.entity.MessageEntity;

public class MessageMapper {
	public Message toDomain(MessageEntity entity) {
		return Message.fromDB(entity);
	}
	
	public MessageEntity toEntity(Message message) {
		MessageEntity entity = new MessageEntity();
		entity.setChatId(message.getChatId().getValue());
		entity.setContent(message.getContent());
		entity.setCreatedAt(message.getCreatedAt());
		entity.setRecipientId(message.getRecipientId().value());
		entity.setSenderId(message.getSenderId().value());
		entity.setStatus(message.getStatus().toString());
		return entity;
	}
}
