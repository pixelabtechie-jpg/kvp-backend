	package com.online.ecom.service.impl;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.online.ecom.dto.ChangePasswordDto;
import com.online.ecom.dto.UserDto;
import com.online.ecom.enums.AuthProvider;
import com.online.ecom.enums.Role;
import com.online.ecom.enums.UserType;
import com.online.ecom.model.User;
import com.online.ecom.model.UserAuth;
import com.online.ecom.model.UserRole;
import com.online.ecom.repository.UserAuthRepository;
import com.online.ecom.repository.UserRepository;
import com.online.ecom.serviceinterface.IUserService;



@Service
public class UserService implements UserDetailsService, IUserService {

	@Autowired
	private UserRepository repo;

	@Autowired
	private UserAuthRepository userAuthRepo;

	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Override
	@Transactional
	public UserDto save(UserDto source) {
		User target = new User();
		BeanUtils.copyProperties(source, target, "id");
		repo.save(target);
		source.setId(target.getId());
		return source;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		Optional<User> optUser = repo.findByEmailOrPhoneNumber(username, username);

		if (optUser.isEmpty()) {
			throw new UsernameNotFoundException("Username: " + username + " not found");
		}
		User source = optUser.get();
		if (Boolean.TRUE.equals(source.getDeleted())) { // More concise null/boolean check
			throw new UsernameNotFoundException("Username: " + username + " not found");
		}
		UserDto target = new UserDto();
		BeanUtils.copyProperties(source, target);
		UserAuth activeAuth = source.getUserAuths().stream().filter(UserAuth::isActive).findFirst().orElse(null);
		if (activeAuth == null) {
			throw new UsernameNotFoundException("No active authentication found for user: " + username);
		}
		target.setToken(activeAuth.getPassword());

		User user = repo.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("User not found"));
		return new org.springframework.security.core.userdetails.User(user.getEmail(), activeAuth.getPassword(),
				user.getRoles().stream().map(role -> new SimpleGrantedAuthority(role.getRole().name()))
						.collect(Collectors.toList()));
	}

	@Transactional
	@Override
	public Object createUser(UserDto source) {
		Optional<User> userExsits = repo.findByUsername(source.getEmail());
		if (userExsits.isPresent()) {
			return null;
		}
		User user = prepareUser(source, Role.ROLE_USER, UserType.USER);
		repo.save(user);
		source.setId(user.getId());
		return source;
	}
	
	/*
	 * @Override
	 * 
	 * @Transactional public UserDto createUsers(UserDto source) { Optional<User>
	 * userExists = repo.findByUsername(source.getEmail()); if
	 * (userExists.isPresent()) { return null; // Conflict: user already exists }
	 * 
	 * User user = prepareUser(source, Role.ROLE_USER, UserType.USER);
	 * repo.save(user);
	 * 
	 * source.setId(user.getId()); return source; }
	 */

	private User prepareUser(UserDto source, Role role, UserType type) {
		User user = new User();
		BeanUtils.copyProperties(source, user, "id");
		List<UserAuth> authList = new ArrayList<>();
		if (StringUtils.hasText(source.getEmail())) {
			authList.add(prepareUserAuth(user, AuthProvider.local, source.getEmail(), source.getToken()));
		}
		user.setUserAuths(authList);
		Set<UserRole> userRoles = new HashSet<>();
		userRoles.add(prepareUserRole(user, role));
		user.setRoles(userRoles);
		user.setIsActive(true);
		user.setDeleted(false);
		user.setSource(source.getSource());
		user.setTitle(source.getTitle());
		user.setUserType(type);
		user.setUsername(source.getEmail());
		user.setDescription(source.getDescription());
		user.setFirebaseToken(source.getFirebaseToken());
		user.setProfileImage(source.getProfileImage());

		return user;
	}

	private UserAuth prepareUserAuth(User user, AuthProvider authProvider, String username, String token) {
		UserAuth auth = new UserAuth();
		auth.setActive(true);
		auth.setAuthProvider(authProvider);
		auth.setAuthProviderId(username);
		if (StringUtils.hasText(token)) {
			auth.setPassword(passwordEncoder.encode(token));
		}
		auth.setUser(user);
		userAuthRepo.save(auth);
		return auth;
	}

	private UserRole prepareUserRole(User user, Role role) {
		UserRole userRole = new UserRole();
		userRole.setRole(role);
		userRole.setUser(user);
		return userRole;
	}

	@Override
	public UserDto getById(UUID id) {
		Optional<User> entity = repo.findById(id);
		if (entity.isPresent()) {
			UserDto dto = new UserDto();
			BeanUtils.copyProperties(entity.get(), dto);
			return dto;
		}
		return null;
	}

	@Override
	public List<UserDto> getAll() {
		List<User> list = repo.findAll();
		List<UserDto> result = new ArrayList<>();
		if (!list.isEmpty()) {
			list.stream().forEach(function -> {
				UserDto dto = new UserDto();
				BeanUtils.copyProperties(function, dto);
				result.add(dto);
			});
		}
		return result;
	}

	@Override
	@Transactional
	public boolean delete(UUID id) {
		if (repo.existsById(id)) {
			repo.deleteById(id);
			return true;
		}
		return false;
	}
	
	@Override
	@Transactional
	public UserDto update(UserDto source) {
	    if (source.getId() == null) {
	        throw new IllegalArgumentException("User ID is required for update");
	    }

	    Optional<User> optionalUser = repo.findById(source.getId());
	    if (optionalUser.isEmpty()) {
	        return null;
	    }

	    User user = optionalUser.get();

	    // Copy only non-null simple fields from DTO to entity
	    if (source.getFirstName() != null) user.setFirstName(source.getFirstName());
	    if (source.getLastName() != null) user.setLastName(source.getLastName());
	    if (source.getEmail() != null) user.setEmail(source.getEmail());
	    if (source.getGender() != null) user.setGender(source.getGender());
	    if (source.getPhoneNumber() != null) user.setPhoneNumber(source.getPhoneNumber());
	    if (source.getPhoneNumber2() != null) user.setPhoneNumber2(source.getPhoneNumber2());
	    if (source.getDateofBirth() != null) user.setDateOfBirth(source.getDateofBirth());
	    if (source.getSource() != null) user.setSource(source.getSource());
	    if (source.getTitle() != null) user.setTitle(source.getTitle());
	    if (source.getUsername() != null) user.setUsername(source.getUsername());
	    if (source.getUserType() != null) user.setUserType(source.getUserType());
	    if (source.getTenantId() != null) user.setTenantId(source.getTenantId());
	    if (source.getDescription() !=null) user.setDescription(source.getDescription());
	    if (source.getFirebaseToken() != null) {
	        user.setFirebaseToken(source.getFirebaseToken());
	    }

	    if (source.getProfileImage() != null) user.setProfileImage(source.getProfileImage());


	    // Update password if provided
	    if (source.getToken() != null && user.getUserAuths() != null) {
	        user.getUserAuths().stream()
	            .filter(UserAuth::isActive)
	            .forEach(auth -> auth.setPassword(passwordEncoder.encode(source.getToken())));
	    }

	    repo.save(user);

	    // Map back to DTO
	    UserDto dto = new UserDto();
	    BeanUtils.copyProperties(user, dto);
	    return dto;
	}


	@Transactional
	@Override
	public Object createAdmin(UserDto source) {
		Optional<User> userExsits = repo.findByUsername(source.getEmail());
		if (userExsits.isPresent()) {
			return null;
		}
		User user = prepareUser(source, Role.ROLE_ADMIN, UserType.USER);
		repo.save(user);
		source.setId(user.getId());
		return source;
	}

	@Override
	public Boolean checkExists(String userName) {
		Optional<User> userExsits = repo.findByUsername(userName);
		if (userExsits.isPresent()) {
			return true;
		}
		return false;
	}

	@Override
	@Transactional
	public UserDto updateIsActiveStatusById(UUID id, Boolean isActive) {
		Optional<User> optionalUser = repo.findById(id);
		if (optionalUser.isEmpty()) {
			return null;
		}

		User user = optionalUser.get();
		user.setIsActive(isActive);
		repo.save(user);

		UserDto dto = new UserDto();
		BeanUtils.copyProperties(user, dto);
		return dto;
	}

	@Override
	@Transactional
	public UserDto updateDeletedStatusById(UUID id, Boolean deleted) {
		Optional<User> optionalUser = repo.findById(id);
		if (optionalUser.isEmpty()) {
			return null;
		}

		User user = optionalUser.get();
		user.setDeleted(deleted);
		repo.save(user);

		UserDto dto = new UserDto();
		BeanUtils.copyProperties(user, dto);
		return dto;
	}

	@Override
	@Transactional
	public String changePassword(ChangePasswordDto passwordChange) {
		Optional<UserAuth> user = userAuthRepo.getUser(passwordChange.getUserId());
		if (user.isPresent()) {
			UserAuth newuser = user.get();
			if (passwordChange.getNewPassword().equals(passwordChange.getConfirmPassword())) {
				newuser.setPassword(getEncodedPass(passwordChange.getNewPassword()));
				userAuthRepo.save(newuser);
				return "password changed successfully";
			} else {
				return "password is not matched";
			}
		} else {
			return "failed";
		}

	}

	public String getEncodedPass(String password) {
		return passwordEncoder.encode(password);
	}

	@Override
	public List<UserDto> getAllUsers() {
		List<User> list = repo.findAll();
		List<UserDto> result = new ArrayList<>();
		if (!list.isEmpty()) {
			list.stream().forEach(menuConfig -> {
				UserDto dto = new UserDto();
				BeanUtils.copyProperties(menuConfig, dto);
				result.add(dto);
			});
		}
		return result;
	}

	@Override
	@Transactional
	public UserDto updateIsActiveStatusById(UUID id) {
		Optional<User> optionalUser = repo.findById(id);
		if (optionalUser.isEmpty()) {
			return null;
		}

		User user = optionalUser.get();
		boolean active = user.getIsActive() != null ? !user.getIsActive() : false;
		user.setIsActive(active);
		repo.save(user);

		UserDto dto = new UserDto();
		BeanUtils.copyProperties(user, dto);
		return dto;
	}
	
	@Override
    public Optional<User> getUserByPhoneNumber(String phoneNumber) {
        return repo.findByPhoneNumber(phoneNumber);
    }
	


}
