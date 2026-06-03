package com.manish.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterRequest {

	@NotBlank(message = "FullName is required")
	private String fullName;

	@NotBlank(message = "email is requred")
	@Email(message = "Invalid email format")
	private String email;

	@NotBlank(message = "password is required")
	private String password;

}
