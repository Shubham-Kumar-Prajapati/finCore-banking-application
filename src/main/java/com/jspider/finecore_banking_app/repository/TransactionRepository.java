package com.jspider.finecore_banking_app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jspider.finecore_banking_app.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long>{

	@Query("SELECT t FROM Transaction t WHERE " +
	           "t.senderAccount.accountNumber = :accNo OR " +
	           "t.receiverAccount.accountNumber = :accNo " +
	           "ORDER BY t.createdAt DESC")
	List<Transaction> findTop10AccountNumber(@Param("accNo") String accNo);
	
	List<Transaction> findBySenderAccount_Id(Long accountId);
}
