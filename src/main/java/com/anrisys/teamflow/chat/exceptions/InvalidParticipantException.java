package com.anrisys.teamflow.chat.exceptions;

import com.anrisys.teamflow.shared.exceptions.common.BusinessLogicException;

public class InvalidParticipantException extends BusinessLogicException {

	public InvalidParticipantException(Throwable cause) {
		super("user is not chat participant", cause);
	}
	
	public InvalidParticipantException() {
		super("user is not chat participant");
	}
	
}
