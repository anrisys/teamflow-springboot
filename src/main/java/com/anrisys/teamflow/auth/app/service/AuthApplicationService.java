package com.anrisys.teamflow.auth.app.service;

import com.anrisys.teamflow.auth.app.comands.LoginCommand;
import com.anrisys.teamflow.auth.app.comands.RegisterCommand;
import com.anrisys.teamflow.auth.domain.entity.LoginResult;
import com.anrisys.teamflow.users.domain.model.User;

public interface AuthApplicationService {
	User register(RegisterCommand command);
	LoginResult login(LoginCommand command);
	public LoginResult refreshToken(String refreshToken);
	public void logout(String refreshToken);
}
