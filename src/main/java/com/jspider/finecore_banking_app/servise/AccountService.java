package com.jspider.finecore_banking_app.servise;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.jspider.finecore_banking_app.dto.ApiResponse;
import com.jspider.finecore_banking_app.entity.Account;
import com.jspider.finecore_banking_app.entity.User;
import com.jspider.finecore_banking_app.repository.AccountRepository;
import com.jspider.finecore_banking_app.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class AccountService {

	private final AccountRepository accountRepository;
	private final UserRepository userRepository;
	
	public ApiResponse<Account> createAccount(Long userId,String type){
		User user  = userRepository.findById(userId).orElseThrow(()->new RuntimeException("User not found"));
		Account account = Account.builder()
				.accountNumber(generateAccountNumber())
				.accountType(Account.AccountType.valueOf(type.toUpperCase()))
				.balance(BigDecimal.ZERO)
				.user(user)
				.build();
		accountRepository.save(account);
		return ApiResponse.success("Account created", account);
	}
	
	public ApiResponse<BigDecimal> getBalance(String accountNumber){
		 Account account = accountRepository
				 .findByAccountNumber(accountNumber)
				 .orElseThrow(()-> new RuntimeException("account not found"));
		 return ApiResponse.success("Balance fetched", account.getBalance());
	}
	
	public List<Account> getUserAccounts(Long userId){
		return accountRepository.findByUserId(userId);
	}
	private String generateAccountNumber() {
		return "ACC"+(100000000 + new Random().nextInt(900000000));
	}
}
