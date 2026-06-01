package com.jspider.finecore_banking_app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jspider.finecore_banking_app.dto.ApiResponse;
import com.jspider.finecore_banking_app.dto.TransferRequest;
import com.jspider.finecore_banking_app.entity.Transaction;
import com.jspider.finecore_banking_app.servise.TransactionService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequestMapping("/api/transactions")
@RequiredArgsConstructor
@RestController
public class TransactionController {

	private final TransactionService transactionService;
	
	@PostMapping("/transfer")
	public ResponseEntity<ApiResponse<String>> transfer(@Valid @RequestBody TransferRequest req){
		return ResponseEntity.ok(transactionService.transfer(req));
	}
	
	@GetMapping("/statement/{accountNumber}")
	public ResponseEntity<List<Transaction>> getMiniStatement(@PathVariable String accountNumber){
		return ResponseEntity.ok(transactionService.getMiniStatement(accountNumber));
	}
}
