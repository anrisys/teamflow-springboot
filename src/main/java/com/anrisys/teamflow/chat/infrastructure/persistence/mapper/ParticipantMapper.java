package com.anrisys.teamflow.chat.infrastructure.persistence.mapper;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;
import com.anrisys.teamflow.chat.domain.model.Participant;
import com.anrisys.teamflow.chat.infrastructure.entity.ChatEntity;
import com.anrisys.teamflow.chat.infrastructure.entity.ParticipantEntity;

@Component
public class ParticipantMapper {
	public Participant toDomain(ParticipantEntity entity) {
		return Participant.fromDB(entity);
	}
	
	public ParticipantEntity toEntity(Participant participant, ChatEntity chatEntity) {
        ParticipantEntity e = new ParticipantEntity();
        e.setChat(chatEntity);
        e.setUserId(participant.getUserId().value());
        e.setRole(participant.getRole());
        e.setJoinedAt(participant.getJoinedAt());
        return e;
	}
	
	public Set<Participant> toDomainSet(Set<ParticipantEntity> entities) {
		return entities.stream()
				.map(this::toDomain)
				.collect(Collectors.toSet());
	}
}
