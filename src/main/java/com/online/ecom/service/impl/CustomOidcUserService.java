package com.online.ecom.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;

import com.online.ecom.model.User;
import com.online.ecom.repository.UserRepository;

@Service
public class CustomOidcUserService extends OidcUserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public OidcUser loadUser(OidcUserRequest request) throws OAuth2AuthenticationException {
        OidcUser oidcUser = super.loadUser(request);

        String email = oidcUser.getAttribute("email");
        String name = oidcUser.getAttribute("name");

        System.out.println("OIDC login triggered for: " + email + " - " + name);
        System.out.println("All attributes: " + oidcUser.getAttributes());

        User savedUser = userRepository.findByEmail(email).orElseGet(() -> {
            User user = new User();
            user.setEmail(email);
            user.setUsername(name);
            return userRepository.save(user);
        });

        System.out.println("	User saved: " + savedUser.getEmail());
        return oidcUser;
    }
}
