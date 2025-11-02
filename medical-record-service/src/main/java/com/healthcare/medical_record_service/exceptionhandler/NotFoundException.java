package com.healthcare.medical_record_service.exceptionhandler;

public class NotFoundException extends RuntimeException{

	private static final long serialVersionUID = 1L;
	
	public NotFoundException(String message){
		super(message);
	}

}
