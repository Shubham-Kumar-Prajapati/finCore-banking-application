package com.jspider.finecore_banking_app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jspider.finecore_banking_app.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long>{

	Optional<Account> findByAccountNumber(String accountNumber);
	List<Account> findByUserId(Long userId);
	boolean existsByAccountNumber(String accountNumber);
}
