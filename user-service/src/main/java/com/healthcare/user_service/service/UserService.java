package com.healthcare.user_service.service;

import com.healthcare.user_service.dto.UserDto;
import com.healthcare.user_service.model.User;

public interface UserService {

	User getUser(String userName);

	UserDto addUser(UserDto user);

	Boolean checkUsers(Long userId);

}
