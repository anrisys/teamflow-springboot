package com.anrisys.teamflow.users.domain.model;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

import com.anrisys.teamflow.shared.objects.UserId;
import com.anrisys.teamflow.shared.security.PasswordEncoder;

public class User {
	private final UserId id;
	private final String email;
	private String fullName;
	private String hashPassword;
	private final Instant createdAt;

	public User(UserId id, String email, String fullName, String hashPassword, Instant createdAt) {
		super();
		this.id = id;
		this.email = email;
		this.fullName = fullName;
		this.hashPassword = hashPassword;
		this.createdAt = createdAt;
	}
	public static User fromDB(UUID id, String email, String fullName, String hashPassword, Instant createdAt) {
		return new User(new UserId(id), email, fullName, hashPassword, createdAt);
	}
	
	public static User create(String email, String fullName, String rawPassword, PasswordEncoder encoder) {
		Instant created_at = Instant.now();
		return new User(UserId.generate(), email, fullName, encoder.encode(rawPassword), created_at);
	}
	
	public boolean verifyPassword(String rawPassword, PasswordEncoder encoder) {
		return encoder.matches(rawPassword, hashPassword);
	}
	
	public String getFullName() {
		return fullName;
	}
	
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	
	public String getHashPassword() {
		return hashPassword;
	}
	
	public void setHashPassword(String hashPassword) {
		this.hashPassword = hashPassword;
	}
	
	public UserId getId() {
		return id;
	}
	
	public String getEmail() {
		return email;
	}
	
	public Instant getCreatedAt() {
		return createdAt;
	}
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		User other = (User) obj;
		return Objects.equals(id, other.id);
	}
}
