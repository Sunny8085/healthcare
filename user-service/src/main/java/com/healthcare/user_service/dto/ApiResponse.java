package com.healthcare.user_service.dto;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ApiResponse<T> {
	
	private T data;
	private boolean success;
	private String message;
	private LocalDateTime timeStamp;
	
	public ApiResponse(T data, boolean success, String message) {
		super();
		this.data = data;
		this.success = success;
		this.message = message;
		this.timeStamp = LocalDateTime.now();
	}
	
}
