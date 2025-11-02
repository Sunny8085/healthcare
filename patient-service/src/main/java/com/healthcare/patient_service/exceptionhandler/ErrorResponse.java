package com.healthcare.patient_service.exceptionhandler;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorResponse {
	
	private String detail;
	private String message;
	private LocalDateTime timeStamp;
	
}
