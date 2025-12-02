package com.anrisys.teamflow.chat.domain.repository;

import java.util.Optional;

import com.anrisys.teamflow.chat.domain.model.Chat;
import com.anrisys.teamflow.chat.domain.model.ChatId;
import com.anrisys.teamflow.shared.objects.UserId;

public interface ChatRepository {
	Chat save(Chat chat);
	Optional<Chat> findById(ChatId id);
	Optional<Chat> findPersonalChatBetween(UserId sender, UserId recipient);
}
