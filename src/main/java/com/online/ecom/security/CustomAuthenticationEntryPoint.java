package com.online.ecom.security;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint {

	private final ObjectMapper objectMapper = new ObjectMapper();

	@Override
	public void commence(HttpServletRequest request, HttpServletResponse response,
						 AuthenticationException authException) throws IOException {

		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		response.setContentType("application/json");

		String errorMessage;
		String errorCode;

		switch (authException.getClass().getSimpleName()) {
			case "UsernameNotFoundException" -> {
				errorMessage = "User not found.";
				errorCode = "USER_NOT_FOUND";
			}
			case "BadCredentialsException" -> {
				errorMessage = "Invalid username or password.";
				errorCode = "BAD_CREDENTIALS";
			}
			case "LockedException" -> {
				errorMessage = "User is restricted from logging in.";
				errorCode = "ACCOUNT_LOCKED";
			}
			case "DisabledException" -> {
				errorMessage = "User account is disabled.";
				errorCode = "ACCOUNT_DISABLED";
			}
			case "OAuth2AuthenticationException" -> {
				errorMessage = "Invalid or revoked token.";
				errorCode = "TOKEN_INVALID";
			}
			default -> {
				errorMessage = "Authentication failed: " + authException.getMessage();
				errorCode = "AUTH_FAILED";
			}
		}

		Map<String, Object> errorResponse = new HashMap<>();
		errorResponse.put("status", 401);
		errorResponse.put("error", errorCode);
		errorResponse.put("message", errorMessage);

		response.getWriter().write(objectMapper.writeValueAsString(errorResponse));
	}
}
