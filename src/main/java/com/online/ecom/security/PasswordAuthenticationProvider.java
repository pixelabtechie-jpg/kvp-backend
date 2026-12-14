package com.online.ecom.security;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.security.oauth2.core.OAuth2AccessToken.TokenType;
import org.springframework.security.oauth2.core.OAuth2RefreshToken;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.server.authorization.authentication.OAuth2AccessTokenAuthenticationToken;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.stereotype.Component;

import com.online.ecom.model.User;
import com.online.ecom.repository.UserRepository;


@Component
public class PasswordAuthenticationProvider
		implements org.springframework.security.authentication.AuthenticationProvider {

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JwtEncoder jwtEncoder;

	@Autowired
	private RegisteredClientRepository registeredClientRepository;

	@Autowired
	private UserRepository userRepository;

	@Value("${baseurl}")
	private String baseUrl;

	@Value("${oauth.client.name}")
	private String clientName;

	@Autowired
	private TokenStoreService tokenStoreService;

	@Override
	public Authentication authenticate(Authentication authentication) throws AuthenticationException {
		OAuth2PasswordGrantAuthenticationToken passwordAuth = (OAuth2PasswordGrantAuthenticationToken) authentication;

		Authentication userAuth = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(passwordAuth.getName(), passwordAuth.getCredentials()));

		RegisteredClient registeredClient = registeredClientRepository.findByClientId(clientName);
		Instant now = Instant.now();

		org.springframework.security.core.userdetails.User userDetails = (org.springframework.security.core.userdetails.User) userAuth
				.getPrincipal();

		Optional<User> user = userRepository.findByUsername(userDetails.getUsername());
		System.out.println(user.get());

		if (user.get().getIsActive() != null &&!user.get().getIsActive()) {
			throw new LockedException("User is restricted from logging in");
		}

		JwtClaimsSet accessTokenClaims = JwtClaimsSet.builder().subject(userAuth.getName())
				.claim("authorities",
						userAuth.getAuthorities().stream().map(GrantedAuthority::getAuthority)
								.collect(Collectors.toList()))
				.claim("username", userDetails.getUsername()).claim("firstname", user.get().getFirstName())
				.claim("lastname", user.get().getLastName()).claim("userId", user.get().getId())
				.claim("message", "Login Successfully").claim("status", 200)
//            .claim("tenantId", user.get().getTenantId())
				.issuedAt(now).expiresAt(now.plus(1, ChronoUnit.HOURS)).build();

		Jwt accessJwt = jwtEncoder.encode(JwtEncoderParameters.from(accessTokenClaims));

		OAuth2AccessToken accessToken = new OAuth2AccessToken(TokenType.BEARER, accessJwt.getTokenValue(),
				accessJwt.getIssuedAt(), accessJwt.getExpiresAt());

		tokenStoreService.storeToken(user.get().getId().toString(), accessJwt.getTokenValue());

		JwtClaimsSet refreshTokenClaims = JwtClaimsSet.builder().issuer(baseUrl).subject(userAuth.getName())
				.claim("type", "refresh_token").issuedAt(now).expiresAt(now.plus(30, ChronoUnit.DAYS)).build();

		Jwt refreshJwt = jwtEncoder.encode(JwtEncoderParameters.from(refreshTokenClaims));

		OAuth2RefreshToken refreshToken = new OAuth2RefreshToken(refreshJwt.getTokenValue(), refreshJwt.getIssuedAt(),
				refreshJwt.getExpiresAt());

		return new OAuth2AccessTokenAuthenticationToken(registeredClient, userAuth, accessToken, refreshToken,
				accessJwt.getClaims());
	}

	@Override
	public boolean supports(Class<?> authentication) {
		return OAuth2PasswordGrantAuthenticationToken.class.isAssignableFrom(authentication);
	}
}
