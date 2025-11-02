package com.healthcare.user_service.exceptionhandler;

public class ConflictException extends RuntimeException{

	private static final long serialVersionUID = 1L;
	
	public ConflictException(String message){
		super(message);
	}
	
}
