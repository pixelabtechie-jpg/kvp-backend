package com.online.ecom.security;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.online.ecom.dto.UserDto;
import com.online.ecom.serviceinterface.IUserService;



@Service

public class TokenStoreService {

	@Autowired
	private IUserService userService;

	private final Map<String, String> userTokenMap = new ConcurrentHashMap<>();

	public void storeToken(String userId, String token) {
		userTokenMap.put(userId, token);
	}

	public void revokeToken(String userId) {
		userTokenMap.remove(userId);
	}

	public boolean isTokenActive(String token) {
		return userTokenMap.containsValue(token);
	}

	public String getUserIdByToken(String token) {
		return userTokenMap.entrySet().stream().filter(entry -> entry.getValue().equals(token)).map(Map.Entry::getKey)
				.findFirst().orElse(null);
	}

	public List<UserInfo> getActiveUsers() {

		List<UserDto> allUsers = userService.getAllUsers();

		return allUsers.stream().filter(user -> userTokenMap.containsKey(user.getId().toString()))
				.map(user -> new UserInfo(user.getId().toString(), user.getUsername())).collect(Collectors.toList());

	}

	public static class UserInfo {
		private final String userId;
		private final String username;

		public UserInfo(String userId, String username) {
			this.userId = userId;
			this.username = username;
		}

		public String getUserId() {
			return userId;
		}

		public String getUsername() {
			return username;
		}
	}

}
