package com.Bank.Banking.Controller;


import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Bank.Banking.DTO.AccountDto;
import com.Bank.Banking.Mapper.Mapping;
import com.Bank.Banking.Service.BankService;

@RestController
@RequestMapping("/api/Bank")
public class BankController {
	
	@Autowired
	BankService service;
	
	@PostMapping("/create")
	public ResponseEntity<AccountDto> createBankAccount(@RequestBody AccountDto dto) {
		
		AccountDto createdDto = service.createAccount(Mapping.toAccount(dto));
		
		return new ResponseEntity<>(createdDto, HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}/get")
	public ResponseEntity<AccountDto> getAccountByID(@PathVariable Long id){
		
		AccountDto dto = service.getAccountById(id);
		
		return new ResponseEntity<>(dto, HttpStatus.OK);
		
	}
	
	@PutMapping("/{id}/deposit")
	public ResponseEntity<AccountDto> deposit(@PathVariable Long id, @RequestBody Map<String, Double> bal){
		
		AccountDto dto = service.deposit(id, bal.get("balance"));
		return new ResponseEntity<>(dto,HttpStatus.OK);
		
	}
	
	@PutMapping("/{id}/WithDraw")
	public ResponseEntity<AccountDto> withdraw(@PathVariable Long id, @RequestBody Map<String, Double> bal){
		
		AccountDto dto = service.withDraw(id, bal.get("balance"));
		return new ResponseEntity<>(dto,HttpStatus.OK);
		
	}
	
	@GetMapping("/all")
	public ResponseEntity< List<AccountDto> > getAll(){
		
		
		return new ResponseEntity<>(service.getAllAccounts(), HttpStatus.OK);
		
	}
	
	@DeleteMapping("/{id}/Delete")
	public ResponseEntity<String> delete(@PathVariable Long id){
		
		service.deleteAccount(id);
		return ResponseEntity.ok("Deleted Bank Account with id "+id);
		
	}
}
