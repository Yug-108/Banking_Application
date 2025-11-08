package com.Bank.Banking.Service;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Bank.Banking.DTO.AccountDto;
import com.Bank.Banking.Entity.Account;
import com.Bank.Banking.Exception.AccountException;
import com.Bank.Banking.Mapper.Mapping;
import com.Bank.Banking.Repo.BankRepo;

@Service
public class BankService {

   
	
	@Autowired
	BankRepo repo;

   
	
	public AccountDto createAccount(Account acc) {
		
		Account createdAcc = repo.save(acc);
		
		return Mapping.toAccountDto(createdAcc);
	}
	
	public AccountDto getAccountById(Long id) {
		
		Account acc = repo.findById(id).orElseThrow(()-> new AccountException("Account Doesn't Exist with Id "+id));
		
		return Mapping.toAccountDto(acc);
	}
	
	
	public AccountDto deposit(Long id,Double Balance) {
		
		Account acc = repo.findById(id).orElseThrow(()-> new AccountException("Account Doesn't Exist with Id "+id));
		acc.setBalance(acc.getBalance()+Balance);
		Account saveAccount = repo.save(acc);
		return Mapping.toAccountDto(saveAccount);
	}
	
	public AccountDto withDraw(Long id,Double Balance) {
		Account acc = repo.findById(id).orElseThrow(()-> new AccountException("Account Doesn't Exist with Id "+id));
		if(acc.getBalance()<Balance) {
			new RuntimeException("Insufficient Balance");
		}
		
		acc.setBalance(acc.getBalance()-Balance);
		Account saveAccount = repo.save(acc);
		return Mapping.toAccountDto(saveAccount);
	}
	
	public List<AccountDto> getAllAccounts(){
		
		return repo.findAll().stream().map((acc)-> Mapping.toAccountDto(acc)).collect(Collectors.toList());
		
	}
	
	public void deleteAccount(Long id) {
		
		Account acc = repo.findById(id).orElseThrow(()-> new AccountException("Account Doesn't Exist with Id "+id));
		repo.deleteById(id);
		
	}
}
