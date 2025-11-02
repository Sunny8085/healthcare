package com.healthcare.patient_service.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
	
	private T data;
	private String message;
	private boolean status;
	private LocalDateTime timeStamp;
	
	public ApiResponse(T data, String message, boolean status) {
		super();
		this.data = data;
		this.message = message;
		this.status = status;
		this.timeStamp = LocalDateTime.now();
	}
	
}
