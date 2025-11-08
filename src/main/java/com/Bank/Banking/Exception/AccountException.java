package com.Bank.Banking.Exception;

import org.springframework.stereotype.Component;

@Component
public class AccountException extends RuntimeException{
	
	public AccountException(String msg) {
		super(msg);
	}
	
	public AccountException() {
		
	}

}
