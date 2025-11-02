package com.healthcare.user_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto {
	
	@NotBlank(message = "Username is required")
	private String userNmae;
	
	@NotBlank(message = "Password is required")
	private String password;
	
	@NotBlank(message = "Email is required")
	@Email(message = "Email should be valid")
	private String email;
	
	@NotBlank(message = "Role is required")
	private String role;
		
}








