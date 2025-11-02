package com.healthcare.appointment_service.exception;

public class ConflictException extends RuntimeException{

	private static final long serialVersionUID = 1L;
	
	public ConflictException(String msessage){
		super(msessage);
	}

}
