package com.bank_application.service;

import java.util.List;

import com.bank_application.dto.AccountDTO;
//import com.bank_application.entity.Account;

public interface AccountService {
	
	AccountDTO createAccount(AccountDTO accountDTO);
	
	AccountDTO getAccountById(Long id);
	
	AccountDTO deposit(Long id, double amount);
	
	AccountDTO withdraw(Long id, double amount);
	
	List<AccountDTO> getAllAccounts();
	
	AccountDTO update(Long id, AccountDTO accountDTO);
	
	void deleteAccountById(Long id);
}
