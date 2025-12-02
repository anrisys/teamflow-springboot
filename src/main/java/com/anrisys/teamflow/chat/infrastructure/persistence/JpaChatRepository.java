package com.anrisys.teamflow.chat.infrastructure.persistence;

import java.util.Optional;

import com.anrisys.teamflow.chat.domain.model.Chat;
import com.anrisys.teamflow.chat.domain.model.ChatId;
import com.anrisys.teamflow.chat.domain.repository.ChatRepository;
import com.anrisys.teamflow.chat.infrastructure.entity.ChatEntity;
import com.anrisys.teamflow.chat.infrastructure.persistence.mapper.ChatMapper;
import com.anrisys.teamflow.shared.objects.UserId;

public class JpaChatRepository implements ChatRepository {
	private final ChatMapper chatMapper;
	private final SpringDataChatRepository springChatRepo;
	
	private JpaChatRepository(ChatMapper mapper, SpringDataChatRepository springChatRepo) {
		super();
		this.chatMapper = mapper;
		this.springChatRepo = springChatRepo;
	}

	@Override
	public Chat save(Chat chat) {
		ChatEntity entity = chatMapper.toEntity(chat);
		ChatEntity savedEntity = springChatRepo.save(entity);
		return chatMapper.toDomain(savedEntity);
	}

	@Override
	public Optional<Chat> findById(ChatId id) {
		return springChatRepo.findByPublicId(id.getValue()).map(chatMapper::toDomain);
	}

	@Override
	public Optional<Chat> findPersonalChatBetween(UserId sender, UserId recipient) {
		return springChatRepo.findPersonalChatBetweenUsers(sender.value(), recipient.value()).map(chatMapper::toDomain);
	}
}
