package com.online.ecom.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import com.online.ecom.model.User;
import com.online.ecom.repository.UserRepository;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {
	
	public CustomOAuth2UserService() {
        System.out.println("CustomOAuth2UserService bean initialized");
    }

    @Autowired
    private UserRepository userRepository;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest request) throws OAuth2AuthenticationException {
        OAuth2User oauthUser = super.loadUser(request);

        String email = oauthUser.getAttribute("email");
        String name = oauthUser.getAttribute("name");

        System.out.println("OAuth2 login triggered for: " + email + " - " + name);
        System.out.println("All attributes: " + oauthUser.getAttributes());

        User savedUser = userRepository.findByEmail(email).orElseGet(() -> {
            User user = new User();
            user.setEmail(email);
            user.setUsername(name);
            return userRepository.save(user);
        });

        System.out.println("✅ User saved: " + savedUser.getEmail());
        return oauthUser;
    }
}

