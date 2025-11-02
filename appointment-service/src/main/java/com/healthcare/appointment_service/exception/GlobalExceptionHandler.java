package com.healthcare.appointment_service.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleGlobalException(Exception ex, WebRequest request){
		ErrorResponse error = new ErrorResponse(
				request.getDescription(false), ex.getMessage(), LocalDateTime.now());
		return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(ConflictException.class)
	public ResponseEntity<ErrorResponse> handleConflictException(Exception ex, WebRequest request){
		ErrorResponse error = new ErrorResponse(
				request.getDescription(false), ex.getMessage(), LocalDateTime.now());
		return new ResponseEntity<>(error,HttpStatus.CONFLICT);
	}
	
	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<ErrorResponse> handleNotFoundException(Exception ex, WebRequest request){
		ErrorResponse error = new ErrorResponse(
				request.getDescription(false), ex.getMessage(), LocalDateTime.now());
		return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(FeignExceptionError.class)
	public ResponseEntity<ErrorResponse> handleFeignExceptionError(Exception ex, WebRequest request){
		ErrorResponse error = new ErrorResponse(
				request.getDescription(false), ex.getMessage(), LocalDateTime.now());
		return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
}








