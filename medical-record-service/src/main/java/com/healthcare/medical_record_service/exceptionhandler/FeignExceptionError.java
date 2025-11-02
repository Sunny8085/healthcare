package com.healthcare.medical_record_service.exceptionhandler;

public class FeignExceptionError extends RuntimeException{

	private static final long serialVersionUID = 1L;
	
	public FeignExceptionError(String message) {
		super(message);
	}
	
}
