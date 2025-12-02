package com.anrisys.teamflow.chat.infrastructure.persistence.mapper;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.anrisys.teamflow.chat.domain.model.Chat;
import com.anrisys.teamflow.chat.domain.model.Participant;
import com.anrisys.teamflow.chat.infrastructure.entity.ChatEntity;
import com.anrisys.teamflow.chat.infrastructure.entity.ParticipantEntity;

@Component
public class ChatMapper {
	private final ParticipantMapper participantMapper;

	public ChatMapper(ParticipantMapper participantMapper) {
		super();
		this.participantMapper = participantMapper;
	}
	
	public ChatEntity toEntity(Chat chat) {
		ChatEntity entity = new ChatEntity();
		
		entity.setPublicId(chat.getId().getValue());
		entity.setCreatedAt(chat.getCreatedAt());
		entity.setType(chat.getType().toString());
		entity.setName(chat.getName());
		entity.setLastMessagePreview(chat.getLastMessagePreview());
		entity.setLastMessageTimestamp(chat.getLastMessageTimestamp());
		
		Set<ParticipantEntity> participantEntities = chat.getParticipants().stream()
				.map(p -> participantMapper.toEntity(p, entity))
				.collect(Collectors.toSet());
		
		entity.setParticipants(participantEntities);
		return entity;
	}
	
	public Chat toDomain(ChatEntity entity) {
		Set<Participant> participants= participantMapper.toDomainSet(entity.getParticipants());
		
		return Chat.fromDB(entity, participants);
	}
}
