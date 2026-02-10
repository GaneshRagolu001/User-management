package com.ganesh.Usermanagement.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class Userdto {


	private Long id;

	@NotBlank
	@Size(min = 3,max = 50)
	private String username;

	@NotBlank
	@Size(min = 3,max = 70)
	@Email
	private String email;
	
}
