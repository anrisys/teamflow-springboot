package com.anrisys.teamflow.auth.domain.service;

import com.anrisys.teamflow.auth.domain.valueobjects.HashedToken;

public interface TokenHasher {
	HashedToken hash(String rawToken);
	boolean verify(String rawToken, HashedToken hashedToken);
}
