package com.devsu.hackerearth.backend.client.model;

import javax.persistence.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Client extends Person {
    private String password;
	private boolean isActive;

	public Client(String dni, String name, String password, String gender, int age, String address,
            String phone, boolean active) {
				
		this.setDni(dni);
		this.setName(name);
		this.setPassword(password);
		this.setGender(gender);
		this.setAge(age);
		this.setAddress(address);
		this.setPhone(phone);
		this.setActive(active);
    }
}
