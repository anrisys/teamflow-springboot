package com.anrisys.teamflow.chat.exceptions;

import com.anrisys.teamflow.shared.exceptions.common.BusinessLogicException;

public class NotChatParticipantException extends BusinessLogicException {

	public NotChatParticipantException(Throwable cause) {
		super("user is not chat participant", cause);
	}
	
	public NotChatParticipantException() {
		super("user is not chat participant");
	}
	
}
