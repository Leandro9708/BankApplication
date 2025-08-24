package com.devsu.hackerearth.backend.client.model.dto;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClientDto {

	private Long id;

	@NotBlank(message = "Dni is required")
	// Aqui pudiera ir validacion por cantidad de digitos en dependencia del pais
	private String dni;

	@NotBlank(message = "Name is required")
	@Size(max = 80, message = "Name must be at most 80 characters")
	private String name;

	@NotBlank(message = "Password is required")
	@Size(min = 8, message = "Password must be at least 8 characters")
	private String password;

	@NotBlank(message = "Gender is required")
	@Pattern(regexp = "^(M|F$)", message = "Gender must be 'M' or 'F'")
	private String gender;

	@Min(value = 18, message = "Age must be at least 18")
	private int age;

	@NotBlank(message = "Address is required")
	@Size(max = 200, message = "Address must be at most 150 characters")
	private String address;

	@NotBlank(message = "phone is required")
	@Pattern(regexp = "^\\d{9,10}$", message = "Phone must be 9-10 digits")
	private String phone;

	@JsonProperty("isActive")
	private boolean isActive;
}
