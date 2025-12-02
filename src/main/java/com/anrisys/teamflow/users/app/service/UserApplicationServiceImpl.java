package com.anrisys.teamflow.users.app.service;

import com.anrisys.teamflow.shared.objects.UserId;
import com.anrisys.teamflow.users.domain.model.User;
import com.anrisys.teamflow.users.domain.repository.UserRepository;

public class UserApplicationServiceImpl implements UserApplicationService {
	private final UserRepository userRepository;

	public UserApplicationServiceImpl(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}

	@Override
	public User save(User command) {
		return userRepository.save(command);
	}

	@Override
	public User findByEmail(String email) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public User findByPublicId(UserId id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Boolean existsByEmail(String email) {
		// TODO Auto-generated method stub
		return null;
	}

}
