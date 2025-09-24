package com.bank_application.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bank_application.dto.AccountDTO;
import com.bank_application.entity.Account;
import com.bank_application.mapper.AccountMapper;
import com.bank_application.repository.AccountRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements AccountService {

	private AccountRepository repo;
	
	
	@Override
	public AccountDTO createAccount(AccountDTO accountDTO) {
		Account account = AccountMapper.mapToAccount(accountDTO);
		Account savedAccount = repo.save(account);
		return AccountMapper.mapToAccountDTO(savedAccount);
	}


	@Override
	public AccountDTO getAccountById(Long id) {
		Account account = repo.findById(id).orElseThrow(() -> new RuntimeException("Account Not Found!"));
		return AccountMapper.mapToAccountDTO(account);
	}


	@Override
	public AccountDTO deposit(Long id, double amount) {
		
		Account account = repo.findById(id).orElseThrow(() -> new RuntimeException("Account Not Found!"));
		
		double total = amount + account.getBalance();
		account.setBalance(total);
		
		Account savedAccount = repo.save(account);
		AccountDTO accountDTO = AccountMapper.mapToAccountDTO(savedAccount);
		
		return accountDTO;
	}


	@Override
	public AccountDTO withdraw(Long id, double amount) {
		
		Account account = repo.findById(id).orElseThrow(() -> new RuntimeException("Account Not Found!"));
		if (amount > account.getBalance()) {
			throw new RuntimeException("Insufficent Balance!");
		}
		
		double total = account.getBalance() - amount;
		account.setBalance(total);
		
		Account savedAccount = repo.save(account);
		AccountDTO accountDTO = AccountMapper.mapToAccountDTO(savedAccount);
	
		return accountDTO;
	}


	@Override
	public List<AccountDTO> getAllAccounts() {
		List<Account> accounts = repo.findAll();
		return accounts.stream().map((account) -> AccountMapper.mapToAccountDTO(account))
				.collect(Collectors.toList());
				
	}
	
	public AccountDTO update(Long id, AccountDTO accountDTO) {
		Account account = repo.findById(id).orElseThrow(() -> new RuntimeException("Account Not Found!"));
		account.setAccountHolderName(accountDTO.getAccountHolderName());
		account.setBalance(accountDTO.getBalance());
		
		Account savedAccount = repo.save(account);
		
		AccountDTO accountDto = AccountMapper.mapToAccountDTO(savedAccount);
		return accountDto;
	}


	@Override
	public void deleteAccountById(Long id) {
		Account account = repo.findById(id).orElseThrow(() -> new RuntimeException("Account Not Found!"));
		repo.deleteById(id);
	}

}
