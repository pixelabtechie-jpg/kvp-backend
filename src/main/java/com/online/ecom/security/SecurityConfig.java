package com.online.ecom.security;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.online.ecom.service.impl.CustomOidcUserService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Value("${oauth.jwt.decode.uri}")
	private String jwtDecodeUri;

	@Value("${server.servlet.context-path}")
	private String contextPath;

	@Autowired
	private CustomOidcUserService customOidcUserService;


	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
		.cors(cors -> cors.configurationSource(corsConfigurationSource()))
		.csrf().disable()
				.authorizeHttpRequests(authz -> authz.requestMatchers(anonymousRequestEndpoints())
				.permitAll().requestMatchers(contextPath + "/.well-known/jwks.json").permitAll()
				.requestMatchers(contextPath + "/oauth/token")
				.permitAll().requestMatchers(contextPath + "/oauth/login").permitAll()
				.requestMatchers(
					    "/v3/api-docs/**",
					    "/swagger-ui.html",
					    "/swagger-ui/**",
					    "/swagger-resources/**",
					    "/webjars/**"
						
					).permitAll()
//			      .requestMatchers("/api/game-join-requests/**").authenticated()
//			      .anyRequest().permitAll()
				.requestMatchers(contextPath + "/admin/**").hasRole("ADMIN").requestMatchers(contextPath + "/common/**")
				.hasAnyRole("ADMIN", "USER").anyRequest().authenticated())
				// Enable both JWT and OAuth2 login
				.oauth2ResourceServer(
						oauth2 -> oauth2.jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter())))
				.formLogin(form -> form.permitAll())
				.oauth2Login(oauth2 -> oauth2.defaultSuccessUrl("/api/user/dashboard/landing", true)
			    .userInfoEndpoint(userInfo -> userInfo
			    		.oidcUserService(customOidcUserService)
			    		)
			    );

		return http.build();
	}
//
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration configuration = new CorsConfiguration();
		configuration.setAllowedOrigins(Arrays.asList(
				"http://localhost:3000",
				"http://localhost:3001",
				"http://localhost:8081",
				"http://localhost:8080",

				"http://localhost:8082"));
		configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"));
		configuration.setAllowedHeaders(Arrays.asList("*"));
		configuration.setAllowCredentials(true);
		configuration.setMaxAge(3600L);

		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", configuration);
		return source;
	}

	@Bean
	public JwtDecoder jwtDecoder() {
		return NimbusJwtDecoder.withJwkSetUri(jwtDecodeUri).build();
	}

	@Bean
	public JwtAuthenticationConverter jwtAuthenticationConverter() {
		JwtGrantedAuthoritiesConverter authoritiesConverter = new JwtGrantedAuthoritiesConverter();
		authoritiesConverter.setAuthoritiesClaimName("authorities");
		authoritiesConverter.setAuthorityPrefix(""); // No ROLE_ prefix

		JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
		converter.setJwtGrantedAuthoritiesConverter(authoritiesConverter);
		return converter;
	}

	public String[] anonymousRequestEndpoints() {
		return new String[] {
				"/v3/api-docs/**",
		        "/swagger-ui.html",
		        "/swagger-ui/**",
		        "/swagger-resources/**",
		        	"/webjars/**",
				"/admin/ourServices/**", "/oauth2/authorization/google", "/login/oauth2/code/google",
				"/admin/auth/send-otp", "/admin/auth/verify-otp", "/push-notification/**", "/api/**",
				
		};
	}
	

}
