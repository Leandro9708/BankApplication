package com.devsu.hackerearth.backend.account.model.dto;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountDto {

	private Long id;

	@NotBlank(message = "Account number is required")
	@Size(max = 20, message = "Max length is 20 characters")
	private String number;

	@NotBlank(message = "Account type is required ")
	private String type;

	@DecimalMin(value = "0.0", inclusive = true, message = "Initial amount must be positive")
	@NotNull(message = "InitialAmount type is required ")
	private double initialAmount;

	@JsonProperty("isActive")
	private boolean isActive;

	@NotNull(message = "ClientId is required")
	private Long clientId;
}
