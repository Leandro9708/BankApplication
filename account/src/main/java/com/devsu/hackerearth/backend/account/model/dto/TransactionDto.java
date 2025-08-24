package com.devsu.hackerearth.backend.account.model.dto;

import java.util.Date;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionDto {

	private Long id;
	private Date date;

	@NotBlank(message = "transaction type is required")
	private String type;

	@NotNull(message = "amount is required")
	private double amount;

	private double balance;
	
	@NotNull(message = "Account Id is required")
	private Long accountId;
}
