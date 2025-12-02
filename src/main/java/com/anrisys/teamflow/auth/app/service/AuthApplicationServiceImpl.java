package com.anrisys.teamflow.auth.app.service;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.anrisys.teamflow.auth.app.comands.LoginCommand;
import com.anrisys.teamflow.auth.app.comands.RegisterCommand;
import com.anrisys.teamflow.auth.domain.entity.AuthSession;
import com.anrisys.teamflow.auth.domain.entity.LoginResult;
import com.anrisys.teamflow.auth.domain.repository.AuthRepository;
import com.anrisys.teamflow.auth.domain.service.AccessTokenService;
import com.anrisys.teamflow.auth.domain.service.TokenHasher;
import com.anrisys.teamflow.auth.domain.valueobjects.HashedToken;
import com.anrisys.teamflow.auth.domain.valueobjects.SessionId;
import com.anrisys.teamflow.auth.exceptions.InvalidCredentialsException;
import com.anrisys.teamflow.auth.exceptions.InvalidTokenException;
import com.anrisys.teamflow.auth.exceptions.TokenExpiredException;
import com.anrisys.teamflow.auth.infrastructure.service.RefreshTokenGenerator;
import com.anrisys.teamflow.shared.security.PasswordEncoder;
import com.anrisys.teamflow.users.app.service.UserApplicationService;
import com.anrisys.teamflow.users.domain.model.User;
import com.anrisys.teamflow.users.domain.repository.UserRepository;
import com.anrisys.teamflow.users.exceptions.EmailAlreadyExistsException;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class AuthApplicationServiceImpl implements AuthApplicationService{

	private final AuthRepository authRepository;
	private final UserApplicationService userService;
	private final PasswordEncoder passwordEncoder;
	private final AccessTokenService accessTokenService;
	private final RefreshTokenGenerator refreshTokenGenerator;
	private final TokenHasher tokenHasher;
	@Value("${app.jwt.refresh-token-expiration}")
	private Duration refreshTokenExpiration;

	public AuthApplicationServiceImpl(AuthRepository authRepository, UserApplicationService userService,
			PasswordEncoder passwordEncoder, AccessTokenService accessTokenImpl, RefreshTokenGenerator refreshTokenGenerator, TokenHasher tokenHasher,
			Duration refreshTokenExpiration) {
		super();
		this.authRepository = authRepository;
		this.userService = userService;
		this.passwordEncoder = passwordEncoder;
		this.accessTokenService = accessTokenImpl;
		this.refreshTokenGenerator = refreshTokenGenerator;
		this.tokenHasher = tokenHasher;
		this.refreshTokenExpiration = refreshTokenExpiration;
	}

	@Override
	public User register(RegisterCommand command) {
		if (userService.existsByEmail(command.email())) {
			throw new EmailAlreadyExistsException();
		}
		
		User user = User.create(command.email(), command.fullName(), command.password(), passwordEncoder);
		
		return userService.save(user);
	}
	
	@Override
	public LoginResult login(LoginCommand command) {
		User user = userService.findByEmail(command.email());
		
		if (!user.verifyPassword(command.password(), passwordEncoder)) {
			throw new InvalidCredentialsException("Invalid email or password ");
		}
		
		String accessToken = accessTokenService.generateAccessToken(user.getId(), user.getFullName());
		String rawRefreshToken = refreshTokenGenerator.generateRawToken();
		HashedToken hashedRefreshToken = tokenHasher.hash(rawRefreshToken);
		
		AuthSession session = AuthSession.createNew(user.getId(), hashedRefreshToken, refreshTokenExpiration);
		
		AuthSession savedSession = authRepository.save(session);
		
		return new LoginResult(user.getId().toString(), user.getFullName(), accessToken, session.getSessionId().toString(), rawRefreshToken, refreshTokenExpiration);
	}

	@Override
	public LoginResult refreshToken(String refreshToken) {
		String[] splitToken = refreshTokenGenerator.splitCookieValue(refreshToken);
		
		AuthSession session = authRepository.findBySessionId(SessionId.fromString(splitToken[0])).orElseThrow(() -> new InvalidTokenException("refresh token is not valid"));
		
		boolean isRefreshTokenExpired = session.isExpired();
		
		if (isRefreshTokenExpired) {
			authRepository.deleteRefreshToken(session);
			throw new TokenExpiredException("refresh token is expired. please re-login");
		}
		
		boolean isRefreshTokenValid = tokenHasher.verify(splitToken[0], session.getRefreshTokenHash());
		
		if (!isRefreshTokenValid) {
			throw new InvalidTokenException("Token is not valid");
		}
		// PERSONAL NOTE: Change into get full name by public id
		User user = userService.findByPublicId(session.getUserId());
		
		String accessToken = accessTokenService.generateAccessToken(user.getId(), user.getFullName());
		String newRawRefreshToken = refreshTokenGenerator.generateRawToken();
		HashedToken newHashedRefreshToken = tokenHasher.hash(newRawRefreshToken);
		
		session.refresh(newHashedRefreshToken, refreshTokenExpiration);
		
		authRepository.save(session);
		
		return new LoginResult(user.getId().toString(), user.getFullName(), accessToken, session.getSessionId().toString(), newRawRefreshToken, refreshTokenExpiration);
	}

	@Override
	public void logout(String refreshToken) {
		String[] splitToken = refreshTokenGenerator.splitCookieValue(refreshToken);
		
		AuthSession session = authRepository.findBySessionId(SessionId.fromString(splitToken[0])).orElseThrow(() -> new InvalidTokenException("refresh token is not valid"));
		
		authRepository.deleteRefreshToken(session);
	}
}
