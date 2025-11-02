package com.healthcare.medical_record_service.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> {

	private T data;
	private String message;
	private Boolean status;
	private LocalDateTime timeStamp;
	
	public ApiResponse(T data, String message, Boolean status) {
		super();
		this.data = data;
		this.message = message;
		this.status = status;
		this.timeStamp = LocalDateTime.now();
	}
	
}
