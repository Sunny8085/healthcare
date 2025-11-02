package com.healthcare.consultation_service.exception;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorResponse {
	
	private String message;
	private String details;
	private LocalDateTime timeStamp;
	
}
