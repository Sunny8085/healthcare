package com.healthcare.user_service.exceptionhandler;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorResponse {
	
	private LocalDateTime timeStamp;
	private String message;
	private String details;
	
}
