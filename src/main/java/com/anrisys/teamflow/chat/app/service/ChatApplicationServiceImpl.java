package com.anrisys.teamflow.chat.app.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.anrisys.teamflow.auth.domain.repository.AuthRepository;
import com.anrisys.teamflow.chat.app.service.command.NewPersonalChatCommand;
import com.anrisys.teamflow.chat.domain.model.Chat;
import com.anrisys.teamflow.chat.domain.model.Message;
import com.anrisys.teamflow.chat.domain.repository.ChatRepository;
import com.anrisys.teamflow.chat.domain.repository.MessageRepository;
import com.anrisys.teamflow.chat.exceptions.InvalidParticipantException;
import com.anrisys.teamflow.shared.objects.UserId;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ChatApplicationServiceImpl implements ChatApplicationService {
	private final ChatRepository chatRepo;
	private final AuthRepository authRepo;
	private final MessageRepository messageRepo;
	
	public ChatApplicationServiceImpl(ChatRepository chatRepo, AuthRepository authRepo,
			MessageRepository messageRepo) {
		this.chatRepo = chatRepo;
		this.authRepo = authRepo;
		this.messageRepo = messageRepo;
	}

	@Override
	public Chat startPersonalChat(NewPersonalChatCommand command) {
		UserId sender = UserId.fromString(command.sender());
		UserId recipient = UserId.fromString(command.recipient());
		
		validateUserExists(sender);
		validateUserExists(recipient);
		
		Optional<Chat> existingChat = chatRepo.findPersonalChatBetween(sender, recipient);
		
		if (existingChat.isPresent()) {
			Chat chat = existingChat.get();
			Message message = chat.sendMessage(sender, recipient, command.message());
			messageRepo.save(message);
			return chatRepo.save(chat);
		}
		
		Chat newChat = Chat.createPersonalChat(sender, recipient, command.message());
		Message msg = newChat.sendMessage(sender, recipient, command.message());
		messageRepo.save(msg);
		return chatRepo.save(newChat);
	}
	
	private void validateUserExists(UserId recipient) {
		Boolean isUserExist = authRepo.findById(recipient.toString()).isEmpty();
		if (!isUserExist) {
			throw new InvalidParticipantException();
		}
	}

}
