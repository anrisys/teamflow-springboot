package com.anrisys.teamflow.users.app.service;

import com.anrisys.teamflow.shared.objects.UserId;
import com.anrisys.teamflow.users.domain.model.User;

public interface UserApplicationService {
	User save(User command);
	User findByEmail(String email);
	User findByPublicId(UserId id);
	Boolean existsByEmail(String email);
}
