package com.anrisys.teamflow.users.infrastructure.persistence;

import java.util.Optional;

import com.anrisys.teamflow.shared.objects.UserId;
import com.anrisys.teamflow.users.domain.model.User;
import com.anrisys.teamflow.users.domain.repository.UserRepository;
import com.anrisys.teamflow.users.infrastructure.entity.UserEntity;
import com.anrisys.teamflow.users.infrastructure.mapper.UserMapper;

public class JpaUserRepository implements UserRepository{
	private final SpringDataUserRepository springDataUserRepo;
	private final UserMapper userMapper;

	public JpaUserRepository(SpringDataUserRepository springDataUserRepo, UserMapper userMapper) {
		super();
		this.springDataUserRepo = springDataUserRepo;
		this.userMapper = userMapper;
	}

	@Override
	public User save(User user) {
		UserEntity entity = userMapper.toEntity(user);
		UserEntity savedEntity = springDataUserRepo.save(entity);
		return userMapper.toDomain(savedEntity);
	}

	@Override
	public Optional<User> findByEmail(String email) {
		return springDataUserRepo.findByEmail(email).map(userMapper::toDomain);
	}

	@Override
	public Optional<User> findByPublicId(UserId id) {
		return springDataUserRepo.findByPublicId(id.value()).map(userMapper::toDomain);
	}

	@Override
	public Boolean existsByEmail(String email) {
		return springDataUserRepo.existsByEmail(email);
	}

}
