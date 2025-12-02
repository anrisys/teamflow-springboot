package com.anrisys.teamflow.auth.infrastructure.jwt;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.anrisys.teamflow.auth.domain.entity.JwtClaims;
import com.anrisys.teamflow.auth.domain.entity.UserAuthPrincipal;
import com.anrisys.teamflow.auth.domain.service.AccessTokenService;
import com.anrisys.teamflow.auth.exceptions.InvalidTokenException;
import com.anrisys.teamflow.auth.exceptions.JwtException;
import com.anrisys.teamflow.auth.exceptions.TokenExpiredException;

import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
	private final AccessTokenService jwtService;

	protected JwtAuthenticationFilter(AccessTokenService jwtService) {
		this.jwtService = jwtService;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String authHeader = request.getHeader("Authorization");
		
		if (authHeader != null && authHeader.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			return;
		}
		
		String token = authHeader.substring(7);
		
		try {
            JwtClaims claims = jwtService.validateAccessToken(token);

            // Only set authentication if no authentication present yet
            if (SecurityContextHolder.getContext().getAuthentication() == null) {

                UserAuthPrincipal principal =
                    new UserAuthPrincipal(claims.userId(), claims.fullName());

                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(principal, null, List.of());

                authentication.setDetails(
                    new WebAuthenticationDetailsSource().buildDetails(request)
                );

                SecurityContextHolder.getContext().setAuthentication(authentication);
            }

        } catch (ExpiredJwtException e) {
            throw new TokenExpiredException("Token has expired", e);
        } catch (JwtException e) {
        	throw new InvalidTokenException("Invalid token", e);
        }

        filterChain.doFilter(request, response);
	}

}
