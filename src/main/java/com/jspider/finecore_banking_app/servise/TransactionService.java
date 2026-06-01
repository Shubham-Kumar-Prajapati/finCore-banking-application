package com.jspider.finecore_banking_app.servise;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jspider.finecore_banking_app.dto.ApiResponse;
import com.jspider.finecore_banking_app.dto.TransferRequest;
import com.jspider.finecore_banking_app.entity.Account;
import com.jspider.finecore_banking_app.entity.Transaction;
import com.jspider.finecore_banking_app.repository.AccountRepository;
import com.jspider.finecore_banking_app.repository.TransactionRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TransactionService {

	private final AccountRepository accountRepository;
	private final TransactionRepository transactionRepository;
	
	@Transactional
	public ApiResponse<String> transfer(TransferRequest req){
		Account sender = accountRepository
				.findByAccountNumber(req.getFromAccountNumber())
				.orElseThrow(()->new RuntimeException("sender account not found"));
		
		Account receiver = accountRepository
				.findByAccountNumber(req.getToAccountNumber())
				.orElseThrow(()-> new RuntimeException("Receiver account not found"));

		if(sender.getBalance().compareTo(req.getAmount())<0) {
			return ApiResponse.error("Insufficient balance");
		}
		
		if(!"ACTIVE".equals(sender.getStatus())) {
			return ApiResponse.error(" Sender account is not active");
		}
		
		sender.setBalance(sender.getBalance().subtract(req.getAmount()));
		
		receiver.setBalance(receiver.getBalance().add(req.getAmount()));
		
		accountRepository.save(sender);
		accountRepository.save(receiver);
		
		Transaction txn = Transaction.builder()
				.senderAccount(sender)
				.receiverAccount(receiver)
				.amount(req.getAmount())
				.type(Transaction.TransactionType.TRANSFER)
				.description(req.getDescription())
				.status("SUCCESS")
				.build();
		transactionRepository.save(txn);
		
		return ApiResponse.success("Transaction successful! TXN "+txn.getTransactionId(), null);
	}
	
	public List<Transaction> getMiniStatement(String accountNumber){
		return transactionRepository.findTop10AccountNumber(accountNumber);
	}
	
	public List<Transaction> getTransactionsByAccountId(Long accountId) {

	    return transactionRepository.findBySenderAccount_Id(accountId);
	}
}
