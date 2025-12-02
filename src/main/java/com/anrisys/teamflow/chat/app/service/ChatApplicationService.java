package com.anrisys.teamflow.chat.app.service;

import com.anrisys.teamflow.chat.app.service.command.NewPersonalChatCommand;
import com.anrisys.teamflow.chat.domain.model.Chat;

public interface ChatApplicationService {
	Chat startPersonalChat(NewPersonalChatCommand command);
}
