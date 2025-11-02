package com.healthcare.user_service.controller;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.healthcare.user_service.dto.ApiResponse;
import com.healthcare.user_service.dto.UserDto;
import com.healthcare.user_service.model.User;
import com.healthcare.user_service.service.UserService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {
	
	private static final Logger logger = LogManager.getLogger(UserController.class);
	@Autowired private UserService userService;
	
	@CircuitBreaker(name = "userServiceCB", fallbackMethod = "getUserFallback")
	@RateLimiter(name = "userRateLimiter")
	@Retry(name = "userRetry")
	@GetMapping("/{userName}")
	public ResponseEntity<ApiResponse<User>> getUser(@RequestHeader("healthcare-correlation-id") String correlationId, 
			@PathVariable("userName") String userName){
		logger.info("Controller - Featch User BY UserName: {} correlationId : {}", userName, correlationId);
		
		User user = userService.getUser(userName);
		boolean userExists = user != null;
		String message = userExists ? "User found successfully" : "User not found";
		return new ResponseEntity<>(new ApiResponse<>(user, userExists, message), HttpStatus.OK);
	}
	
	@PostMapping
	public ResponseEntity<ApiResponse<UserDto>> addUser(@RequestHeader("healthcare-correlation-id") String correlationId,
			@Valid @RequestBody UserDto user){
		logger.info("Controller - Add User {} correlationId : {} ", user, correlationId);
		return new ResponseEntity<>(
				new ApiResponse<>(userService.addUser(user),true, "User Save Successfully"),HttpStatus.CREATED);
	}
	
	@GetMapping("/check-user/{userId}")
	public ResponseEntity<ApiResponse<Boolean>> checkUser(@RequestHeader("healthcare-correlation-id") String correlationId,
			@PathVariable("userId") Long userId){
		logger.info("Controller - Check User BY ID: {} correlationId : {}", userId, correlationId);
		return new ResponseEntity<>(
				new ApiResponse<>(userService.checkUsers(userId),true, "User retrieved successfully"),HttpStatus.OK);
	}
	
	
	// Fallback method
	public ResponseEntity<ApiResponse<User>> getUserFallback(String userName, Throwable t) {
	    logger.error("Fallback triggered for getUser due to: {}", t.getMessage());
	    ApiResponse<User> response = new ApiResponse<>(null, false, "User service is unavailable. Please try again later.");
	    return new ResponseEntity<>(response, HttpStatus.SERVICE_UNAVAILABLE);
	}
	
}








