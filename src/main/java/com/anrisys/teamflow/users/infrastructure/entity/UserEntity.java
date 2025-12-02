package com.anrisys.teamflow.users.infrastructure.entity;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class UserEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "user_id")
	private Integer userId;

	@Column(name = "public_id", nullable = false, updatable = false)
	private UUID publicId;

	@Column(unique = true, nullable = false)
	private String email;
	
	@Column(name = "full_name", nullable = false)
	private String fullName;

	@Column(name = "hash_password", nullable = false)
	private String hashPassword;

	@Column(name = "created_at", nullable = false, updatable = false)
	private Instant createdAt;

	public UserEntity() {}

	public UserEntity(UUID publicId, String email, String fullName, String hashPassword, Instant createdAt) {
		this.publicId = publicId;
		this.email = email;
		this.fullName = fullName;
		this.hashPassword = hashPassword;
		this.createdAt = createdAt;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public UUID getPublicId() {
		return publicId;
	}

	public void setPublicId(UUID publicId) {
		this.publicId = publicId;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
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

	public Instant getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}
}
