package com.online.ecom.serviceinterface;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.online.ecom.dto.ChangePasswordDto;
import com.online.ecom.dto.UserDto;
import com.online.ecom.model.User;


public interface IUserService {
	
	UserDto save(UserDto source);

	Object createUser(UserDto source);
	
	UserDto getById(UUID id);

	List<UserDto> getAll();

	boolean delete(UUID id);

	UserDto update(UserDto source);

	Object createAdmin(UserDto source);

	Boolean checkExists(String userName);
	
	UserDto updateIsActiveStatusById(UUID id, Boolean isActive);

	UserDto updateDeletedStatusById(UUID id, Boolean deleted);
	
	String changePassword(ChangePasswordDto passwordChange);
 	
	List<UserDto> getAllUsers();
	
	UserDto updateIsActiveStatusById(UUID id);
	
    Optional<User> getUserByPhoneNumber(String phoneNumber);
	
	/* UserDto createUsers(UserDto source); */

}
