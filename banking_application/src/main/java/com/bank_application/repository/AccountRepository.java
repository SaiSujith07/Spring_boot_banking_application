package com.bank_application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank_application.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long>{

}
