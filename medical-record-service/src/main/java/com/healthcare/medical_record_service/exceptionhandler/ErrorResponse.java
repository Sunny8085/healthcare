package com.healthcare.medical_record_service.exceptionhandler;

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
