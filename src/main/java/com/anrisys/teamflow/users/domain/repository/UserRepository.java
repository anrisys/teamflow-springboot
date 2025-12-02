package com.anrisys.teamflow.users.domain.repository;

import java.util.Optional;

import com.anrisys.teamflow.shared.objects.UserId;
import com.anrisys.teamflow.users.domain.model.User;

public interface UserRepository {
	User save(User user);
	Optional<User> findByEmail(String email);
	Optional<User> findByPublicId(UserId id);
	Boolean existsByEmail(String email);
}
