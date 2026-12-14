package com.online.ecom.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidatorResult;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

@Component
public class CustomTokenValidator implements OAuth2TokenValidator<Jwt> {

	private final TokenStoreService tokenStoreService;

	@Value("${spring.authorization-server.issuer}")
	private String issuer;

	public CustomTokenValidator(TokenStoreService tokenStoreService) {
		this.tokenStoreService = tokenStoreService;
	}

	@Override
	public OAuth2TokenValidatorResult validate(Jwt jwt) {
		
		if (!tokenStoreService.isTokenActive(jwt.getTokenValue())) {
			return OAuth2TokenValidatorResult.failure(new OAuth2Error("invalid_token", "Token is revoked", null));
		}
		return OAuth2TokenValidatorResult.success();
	}

}
