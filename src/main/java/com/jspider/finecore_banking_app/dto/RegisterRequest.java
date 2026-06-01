package com.jspider.finecore_banking_app.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

	@NotBlank(message = "Full name is required")
	private String fullName;
	
	@Email(message = "Valid email required")
	@NotBlank
	private String email;
	
	@Size(min = 8, message = "Password must be 8 + characters")
	private String password;
	
	@Pattern(regexp="^[0-9]{10}$",message = "10 digit phone required")
	private String phone;
}
