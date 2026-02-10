package com.ganesh.Usermanagement.dto;

import lombok.Data;

@Data
public class ChangePasswroddto {
	
	private String currentpassword;
	private String newpasswrod;
	private String confirmpasswrod;
}
