package com.jspider.finecore_banking_app.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jspider.finecore_banking_app.dto.ApiResponse;
import com.jspider.finecore_banking_app.entity.Account;
import com.jspider.finecore_banking_app.servise.AccountService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

	private final AccountService accountService;
	
	@PostMapping("/create")
	public ResponseEntity<ApiResponse<Account>> createAccount(
												@RequestParam Long userId, 
												@RequestParam String type){
		
		return ResponseEntity.ok(accountService.createAccount(userId, type));
		
	}
	
	@GetMapping("/balance/{accountNumber}")
	public ResponseEntity<ApiResponse<BigDecimal>> getBalance(@PathVariable String accountNumber){
		return ResponseEntity.ok(accountService.getBalance(accountNumber));
	}
	
	@GetMapping("/user/{userId}")
	public ResponseEntity<List<Account>> getUserAccounts(@PathVariable Long userId){
		return ResponseEntity.ok(accountService.getUserAccounts(userId));
	}
}
