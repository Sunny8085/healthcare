package com.healthcare.patient_service.exceptionhandler;

public class NotFoundException extends RuntimeException{

	private static final long serialVersionUID = 1L;
	
	NotFoundException(String message){
		super(message);
	}
	
}
