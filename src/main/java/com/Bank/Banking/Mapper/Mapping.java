package com.Bank.Banking.Mapper;

import org.springframework.stereotype.Component;

import com.Bank.Banking.DTO.AccountDto;
import com.Bank.Banking.Entity.Account;

@Component
public class Mapping {
	
	public static AccountDto toAccountDto(Account account) {
		
		AccountDto dto = new AccountDto(
					account.getId(),
					account.getAccountHolderName(),
					account.getBalance()
				);
		
		
		return dto;
		
	}
	
	public static Account toAccount(AccountDto dto) {
		
		Account acc = new Account(
					dto.getId(),
					dto.getAccountHolderName(),
					dto.getBalance()
				);
		return acc;
		
	}
}
