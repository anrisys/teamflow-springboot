package com.anrisys.teamflow.auth.domain.entity;

import com.anrisys.teamflow.shared.objects.UserId;

public record UserAuthPrincipal(UserId userId, String fullName) {}
