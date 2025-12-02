package com.anrisys.teamflow.chat.domain.repository;

import com.anrisys.teamflow.chat.domain.model.Message;

public interface MessageRepository {
	Message save(Message message);
}
