package com.anrisys.teamflow.api.auth;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.anrisys.teamflow.api.auth.dto.request.LoginRequest;
import com.anrisys.teamflow.api.auth.dto.request.RegisterRequest;
import com.anrisys.teamflow.api.auth.dto.response.LoginResponse;
import com.anrisys.teamflow.api.auth.dto.response.RegisterResponse;
import com.anrisys.teamflow.auth.app.comands.LoginCommand;
import com.anrisys.teamflow.auth.app.comands.RegisterCommand;
import com.anrisys.teamflow.auth.app.service.AuthApplicationService;
import com.anrisys.teamflow.auth.domain.entity.LoginResult;
import com.anrisys.teamflow.auth.exceptions.InvalidTokenException;
import com.anrisys.teamflow.shared.common.ApiSuccessResponse;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/auth")
public class AuthController {
	private final AuthApplicationService authApplicationService;
	@Value("${app.cookie.secure}")
	private boolean cookieSecure;

	protected AuthController(AuthApplicationService authApplicationService) {
		super();
		this.authApplicationService = authApplicationService;
	}
	
	@PostMapping("/register")
	public ResponseEntity<ApiSuccessResponse<RegisterResponse>> register(@Valid @RequestBody RegisterRequest request) {
		RegisterCommand command = new RegisterCommand(request.email(), request.fullName(), request.password(), request.confirmPassword());
		
		authApplicationService.register(command);
		
		ApiSuccessResponse<RegisterResponse> response = ApiSuccessResponse.created("User registered successfully", RegisterResponse.create());
		
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@PostMapping("/login")
	public ResponseEntity<ApiSuccessResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest request) {
	    LoginCommand command = new LoginCommand(request.email(), request.password());
	    LoginResult result = authApplicationService.login(command);
	    
	    LoginResponse loginData = LoginResponse.of(
	        result.userId(),
	        result.fullName(),
	        result.accessToken()
	    );
	    
	    ResponseCookie cookie = ResponseCookie.from("refreshToken", result.refreshToken())
	    		.httpOnly(true)
	    		.secure(true)
	    		.sameSite("Strict")
	    		.path("/api/auth/refresh")
	    		.maxAge(result.refreshTokenExpiration())
	    		.build();
	    
	    ApiSuccessResponse<LoginResponse> response = 
	        ApiSuccessResponse.success("Login successful", loginData);
	    
	    return ResponseEntity.ok()
	    		.header(HttpHeaders.SET_COOKIE, cookie.toString())
	    		.body(response);
	}
	
    @PostMapping("/refresh")
    public ResponseEntity<ApiSuccessResponse<LoginResponse>> refresh(
            @CookieValue(required = false) String refreshToken) {

        if (refreshToken == null) {
            throw new InvalidTokenException("Refresh token cookie is missing");
        }

        LoginResult result = authApplicationService.refreshToken(refreshToken);

        // New access token
        LoginResponse loginResponse = LoginResponse.of(
                result.userId(),
                result.fullName(),
                result.accessToken()
        );

        // Rotate refresh token
        ResponseCookie cookie = ResponseCookie.from("refreshToken", result.refreshToken())
                .httpOnly(true)
                .secure(true)
                .sameSite("Strict")
                .path("/api/auth/refresh")
                .maxAge(result.refreshTokenExpiration())
                .build();

        ApiSuccessResponse<LoginResponse> response =
                ApiSuccessResponse.success("Token refreshed successfully", loginResponse);

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(response);
    }
	
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(
            @CookieValue(required = false) String refreshToken) {

        if (refreshToken != null) {
            authApplicationService.logout(refreshToken);
        }

        ResponseCookie deleteCookie = ResponseCookie.from("refreshToken", "")
                .httpOnly(true)
                .secure(true)
                .sameSite("Strict")
                .path("/api/auth/refresh")
                .maxAge(0)
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, deleteCookie.toString())
                .build();
    }
	
}
