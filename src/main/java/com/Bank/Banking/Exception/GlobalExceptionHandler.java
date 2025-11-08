package com.Bank.Banking.Exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(AccountException.class)
	public ResponseEntity<ErrorDetails> handle (AccountException act, WebRequest webreq){
		ErrorDetails err = new ErrorDetails(
					LocalDateTime.now(),
					act.getMessage(),
					webreq.getDescription(false),
					"Account_Not_Found"
				);
		return new ResponseEntity<>(err,HttpStatus.NOT_FOUND);
			
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorDetails> handle (Exception act, WebRequest webreq){
		ErrorDetails err = new ErrorDetails(
					LocalDateTime.now(),
					act.getMessage(),
					webreq.getDescription(false),
					"Internal_Server_Error"
				);
		return new ResponseEntity<>(err,HttpStatus.INTERNAL_SERVER_ERROR);
			
	}
	
	

}
