package com.ganesh.Usermanagement.controller;

import com.ganesh.Usermanagement.dto.RegisterRequestdto;
import com.ganesh.Usermanagement.dto.Userdto;
import com.ganesh.Usermanagement.service.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
@PreAuthorize("R0LE_ADMIN")
public class AdminController {

    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping("/registeradminuser")
    public ResponseEntity<Userdto> registerAdminUser(@RequestBody RegisterRequestdto registerRequestdto){

        return ResponseEntity.ok(authenticationService.registerAdminUser(registerRequestdto));
    }

}
