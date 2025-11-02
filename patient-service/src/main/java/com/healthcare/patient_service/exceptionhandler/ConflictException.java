package com.healthcare.patient_service.exceptionhandler;

public class ConflictException extends RuntimeException{

	private static final long serialVersionUID = 1L;
	
	ConflictException(String message){
		super(message);
	}
	
}
