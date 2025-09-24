package com.bank_application.mapper;

import com.bank_application.dto.AccountDTO;
import com.bank_application.entity.Account;

public class AccountMapper {
	
	public static Account mapToAccount(AccountDTO accountDTO) {
		Account account = new Account(
				accountDTO.getId(),
				accountDTO.getAccountHolderName(),
				accountDTO.getBalance() != null ? accountDTO.getBalance() : 0.0
		);
		
		return account;
				
	}
	
	public static AccountDTO mapToAccountDTO(Account account) {
		AccountDTO accountDTO = new AccountDTO(
				account.getId(),
				account.getAccountHolderName(),
				account.getBalance()
		);
		
		return accountDTO;
	}
}
