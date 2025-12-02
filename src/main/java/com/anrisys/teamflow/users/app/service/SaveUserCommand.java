package com.anrisys.teamflow.users.app.service;

import java.time.Instant;

import com.anrisys.teamflow.shared.objects.UserId;

public record SaveUserCommand(String email, String fullName, String hashPassword, Instant createdAt) {

}
