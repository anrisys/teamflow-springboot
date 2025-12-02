package com.anrisys.teamflow.users.exceptions;

import com.anrisys.teamflow.shared.exceptions.common.BusinessLogicException;

public class UserInfoNotExistException extends BusinessLogicException {

	public UserInfoNotExistException() {
		super("user info not found");
	}
}
