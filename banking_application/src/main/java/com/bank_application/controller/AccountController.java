package com.bank_application.controller;

import org.springframework.web.bind.annotation.RequestMapping;

import com.bank_application.dto.AccountDTO;
import com.bank_application.service.AccountService;

import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/account")
@AllArgsConstructor
public class AccountController {
	
	private AccountService accountService;
	
	// add account REST API
	@PostMapping
	public ResponseEntity<AccountDTO> addAccount(@RequestBody AccountDTO accountDTO) {
		return new ResponseEntity<>(accountService.createAccount(accountDTO), HttpStatus.CREATED);
	}
	
	
	// Get Account REST API
	@GetMapping("/{id}")
	public ResponseEntity<AccountDTO> getAcountById(@PathVariable Long id) {
		return new ResponseEntity<>(accountService.getAccountById(id), HttpStatus.OK);
	}
	
	
	// Deposit REST API
	@PutMapping("/{id}/deposit")
	public ResponseEntity<AccountDTO> deposit(@PathVariable Long id, @RequestBody Map<String, Double> request) {
		
		Double amount = request.get("amount");
		AccountDTO accountDTO = accountService.deposit(id, amount);
		return ResponseEntity.ok(accountDTO);
	}
	
	
	// Withdraw REST API
	@PutMapping("/{id}/withdraw")
	public ResponseEntity<AccountDTO> withdraw(@PathVariable Long id, @RequestBody Map<String, Double> request) {
		Double amount = request.get("amount");
		AccountDTO accountDTO = accountService.withdraw(id, amount);
		return ResponseEntity.ok(accountDTO);
	}
	
	
	// Get All Accounts REST API
	@GetMapping
	public ResponseEntity<List<AccountDTO>> getAllAccounts() {
		List<AccountDTO> accounts = accountService.getAllAccounts();
		return ResponseEntity.ok(accounts);
	}
	
	
	// Update Account REST API
	@PutMapping("/{id}/update")
	public ResponseEntity<AccountDTO> update(@PathVariable Long id, @RequestBody AccountDTO accountDTO) {
		AccountDTO accountDto = accountService.update(id, accountDTO);
		return ResponseEntity.ok(accountDto);
	}
	
	
	// Delete Account REST API
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteAccountById(@PathVariable Long id) {
		accountService.deleteAccountById(id);
		return ResponseEntity.ok("Account Deleted Successfully!");
	}
	
}
