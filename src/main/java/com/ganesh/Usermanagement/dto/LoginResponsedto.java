package com.ganesh.Usermanagement.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponsedto {

    private String jwttoken;
    private Userdto userdto;
}
