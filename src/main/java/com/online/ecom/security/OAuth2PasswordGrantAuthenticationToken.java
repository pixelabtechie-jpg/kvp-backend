package com.online.ecom.security;

import org.springframework.security.authentication.AbstractAuthenticationToken;

public class OAuth2PasswordGrantAuthenticationToken extends AbstractAuthenticationToken {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final String username;
    private final String password;

    public OAuth2PasswordGrantAuthenticationToken(String username, String password) {
        super(null);
        this.username = username;
        this.password = password;
        setAuthenticated(false);
    }

    @Override
    public Object getCredentials() {
        return this.password;
    }

    @Override
    public Object getPrincipal() {
        return this.username;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}



