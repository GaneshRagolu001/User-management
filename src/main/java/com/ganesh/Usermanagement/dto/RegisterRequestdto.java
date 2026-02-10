package com.ganesh.Usermanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequestdto {

    @NotBlank
    @Size(min = 3 , max = 60)
    private String username;

    @NotBlank
    @Size(min = 3,max = 70)
    @Email
    private String email;

    @NotBlank
    @Size(min = 3,max = 15)
    private String password;
}
