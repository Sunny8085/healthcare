package com.healthcare.appointment_service.exception;

public class FeignExceptionError extends RuntimeException{

	private static final long serialVersionUID = 1L;
	
	public FeignExceptionError(String message) {
		super(message);
	}
	
}
