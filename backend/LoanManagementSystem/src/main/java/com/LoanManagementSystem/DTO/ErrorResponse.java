package com.LoanManagementSystem.DTO;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ErrorResponse {

	private int status;

	private String error;

	private String message;

	private String path;

	private List<String> validationErrors;

	@Builder.Default
	private LocalDateTime timestamp = LocalDateTime.now();

}