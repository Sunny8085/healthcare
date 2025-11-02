package com.healthcare.user_service.serviceImpl;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.healthcare.user_service.dto.UserDto;
import com.healthcare.user_service.enums.Roles;
import com.healthcare.user_service.exceptionhandler.ConflictException;
import com.healthcare.user_service.model.User;
import com.healthcare.user_service.repoitory.UserRepo;
import com.healthcare.user_service.service.UserService;

@Service
public class UserServiceImpl implements UserService {
	
	private static final Logger logger = LogManager.getLogger(UserService.class);
	@Autowired private UserRepo userRepo;
	
	@Override
	public User getUser(String userName) {
		logger.info("Service - Getting User by UserName: {}", userName);
		return userRepo.findByUserName(userName).orElse(null);
	}
	
	@Override
	public UserDto addUser(UserDto user) {
		logger.info("Service - Getting User by UserName: {}", user);
		userRepo.findByUserName(user.getUserNmae())
				.ifPresent(u -> { throw new ConflictException("User already exists");});
		
		logger.info("Service - Save User Details: {}", user);
		User newUser = userRepo.save(DTOToUser(user));
		return userToDTO(newUser);
	}
	
	@Override
	public Boolean checkUsers(Long userId) {
		logger.info("Service - Getting User by ID: {}", userId);
		return userRepo.existsById(userId);
	}
	
	///mapper
	private UserDto userToDTO(User user) {
		UserDto userDto = new UserDto();
		userDto.setEmail(user.getEmail());
		userDto.setPassword(user.getPassword());
		userDto.setUserNmae(user.getUserName());
		userDto.setRole(user.getRole().toString());
		return userDto;
	}
	
	private User DTOToUser(UserDto userDTO) {
		User user = new User();
		user.setUserName(userDTO.getUserNmae());
		user.setEmail(userDTO.getEmail());
		user.setPassword(userDTO.getPassword());
		user.setRole(Roles.valueOf(userDTO.getRole()));
		return user;
	}

}






