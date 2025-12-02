package com.anrisys.teamflow.auth.infrastructure.jwt;

import java.time.Instant;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.anrisys.teamflow.auth.domain.entity.JwtClaims;
import com.anrisys.teamflow.auth.domain.repository.AuthRepository;
import com.anrisys.teamflow.auth.domain.service.AccessTokenService;
import com.anrisys.teamflow.auth.exceptions.InvalidTokenException;
import com.anrisys.teamflow.auth.exceptions.TokenExpiredException;
import com.anrisys.teamflow.shared.objects.UserId;
import com.anrisys.teamflow.shared.security.PasswordEncoder;
import com.anrisys.teamflow.users.domain.model.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtServiceImpl implements AccessTokenService {
	@Value("${app.jwt.secret}")
	private String secretKey;
	
	@Value("${app.jwt.access-token-expiration}")
	private long accessTokenExpiration;

	private SecretKey getSigningKey() {
        byte[] keyBytes = secretKey.getBytes();
        if (keyBytes.length < 32) {
            // Pad the key if it's too short
            byte[] paddedKey = new byte[32];
            System.arraycopy(keyBytes, 0, paddedKey, 0, Math.min(keyBytes.length, 32));
            keyBytes = paddedKey;
        }
        return Keys.hmacShaKeyFor(keyBytes);
	}

	@Override
	public String generateAccessToken(UserId userId, String fullName) {
		Instant now = Instant.now();
		Instant accessTokenExpiry = now.plusSeconds(accessTokenExpiration);
		
		String accessToken = buildAccessToken(userId, fullName, now, accessTokenExpiry);
		
	    return accessToken;
	}

	@Override
	public JwtClaims validateAccessToken(String token) {
        try {
            Jws<Claims> jws = Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token);
            
            Claims claims = jws.getPayload();
            return JwtClaims.fromJwtClaims(claims);
            
        } catch (JwtException e) {
            throw e;
        }
	}
	
	private String buildAccessToken(UserId userId, String fullName, Instant issuedAt, Instant expiresAt) {
	    return Jwts.builder()
	    	.issuer("quicket")
	        .subject(userId.toString())
	        .audience().add("quicket-web").and()
	        .expiration(Date.from(expiresAt))
	        .issuedAt(Date.from(issuedAt))
	        .claim("name", fullName)
	        .signWith(getSigningKey())
	        .compact();
	}

	@Override
	public String extractUserId(String token) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public java.sql.Date extractExpiration(String token) {
		// TODO Auto-generated method stub
		return null;
	}
}
