package com.devsu.hackerearth.backend.account.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PartialAccountDto {

	// se agrega @JsonProperty para evitar que Jackson se confunda a la hora de
	// mapear
	@JsonProperty("isActive")
	private boolean isActive;
}
