package com.anrisys.teamflow.users.infrastructure.mapper;

import org.springframework.stereotype.Component;

import com.anrisys.teamflow.users.domain.model.User;
import com.anrisys.teamflow.users.infrastructure.entity.UserEntity;

@Component
public class UserMapper {
	public User toDomain(UserEntity entity) {
		return User.fromDB(entity.getPublicId(), entity.getEmail(), entity.getFullName(), entity.getHashPassword(), entity.getCreatedAt());
	}
	
	public UserEntity toEntity(User user) {
		UserEntity entity = new UserEntity();
		entity.setPublicId(user.getId().value());
		entity.setEmail(user.getEmail());
		entity.setFullName(user.getFullName());
		entity.setHashPassword(user.getHashPassword());
		entity.setCreatedAt(user.getCreatedAt());
		return entity;
	}
}
