package com.jspider.finecore_banking_app.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jspider.finecore_banking_app.dto.ApiResponse;
import com.jspider.finecore_banking_app.dto.LoginRequest;
import com.jspider.finecore_banking_app.dto.RegisterRequest;
import com.jspider.finecore_banking_app.servise.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

	private final AuthService authService;
	
	@PostMapping("/register")
	public ResponseEntity<ApiResponse<String>> register(@Valid @RequestBody RegisterRequest req){
		return ResponseEntity.ok(authService.register(req));
	}
	
	@PostMapping("/login")
	public ResponseEntity<ApiResponse<String>> login(
	        @RequestBody LoginRequest req){

	    ApiResponse<String> response = authService.login(req);

	    if(response.isSuccess()) {
	        return ResponseEntity.ok(response);
	    }

	    return ResponseEntity.status(401).body(response);
	}
}
