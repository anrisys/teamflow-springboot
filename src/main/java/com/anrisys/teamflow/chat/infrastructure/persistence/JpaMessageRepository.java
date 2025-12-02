package com.anrisys.teamflow.chat.infrastructure.persistence;

import com.anrisys.teamflow.chat.domain.model.Message;
import com.anrisys.teamflow.chat.domain.repository.MessageRepository;
import com.anrisys.teamflow.chat.infrastructure.entity.MessageEntity;
import com.anrisys.teamflow.chat.infrastructure.persistence.mapper.MessageMapper;

public class JpaMessageRepository implements MessageRepository {
	private final MessageMapper messageMapper;
	private final SpringDataMessageRepository springDataMsgRepository;

	public JpaMessageRepository(MessageMapper messageMapper, SpringDataMessageRepository springDataMsgRepository) {
		super();
		this.messageMapper = messageMapper;
		this.springDataMsgRepository = springDataMsgRepository;
	}

	@Override
	public Message save(Message message) {
		MessageEntity entity = messageMapper.toEntity(message);
		MessageEntity savedEntity = springDataMsgRepository.save(entity);
		return messageMapper.toDomain(savedEntity);
	}

}
