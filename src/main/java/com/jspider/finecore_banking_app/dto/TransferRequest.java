package com.jspider.finecore_banking_app.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TransferRequest {

	@NotBlank
	private String fromAccountNumber;
	@NotBlank
	private String toAccountNumber;
	
	@DecimalMin(value="1.0", message="Minimum transfer Rs. 1")
	private BigDecimal amount;
	
	private String description;
}
