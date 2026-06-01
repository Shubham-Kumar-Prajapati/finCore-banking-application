package com.jspider.finecore_banking_app.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiResponse<T> {

	private boolean success;
	private String message;
	private T data;
	
	public static <T> ApiResponse<T> success(String message, T data){
		return new ApiResponse<>(true, message, data);
	}
	
	public static <T> ApiResponse<T> error(String msg){
		return new ApiResponse<>(false,msg,null);
	}
}
