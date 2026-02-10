package com.ganesh.Usermanagement.controller;

import com.ganesh.Usermanagement.dto.LoginRequestdto;
import com.ganesh.Usermanagement.dto.LoginResponsedto;
import com.ganesh.Usermanagement.dto.RegisterRequestdto;
import com.ganesh.Usermanagement.dto.Userdto;
import com.ganesh.Usermanagement.entity.User;
import com.ganesh.Usermanagement.repository.UserRepository;
import com.ganesh.Usermanagement.service.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationService authenticationService;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/registernormaluser")
    public ResponseEntity<Userdto> registerNormalUser(@RequestBody RegisterRequestdto registerRequestdto){

        System.out.println(">>>>>> Inside register controller");

        return ResponseEntity.ok(authenticationService.registerNormalUser(registerRequestdto));
    }

    @PostMapping("/login")
    public ResponseEntity<Userdto> login(@RequestBody LoginRequestdto loginRequestdto){
        LoginResponsedto loginResponsedto = authenticationService.login(loginRequestdto);

        ResponseCookie responseCookie = ResponseCookie.from("JWT",loginResponsedto.getJwttoken())
                .httpOnly(true)
                .secure(true)
                .path("/")
                .maxAge(1 * 60 * 60)
                .sameSite("Strict")
                .build();

        return  ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE,responseCookie.toString())
                .body(loginResponsedto.getUserdto());

    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout() {

        return authenticationService.logout();
    }

    @GetMapping("/getcurrentuser")
    public ResponseEntity<?> getCurrentUser(Authentication authentication){
        if(authentication == null){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not authenticated");
        }

        String username = authentication.getPrincipal().toString();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("user not found by " + username));

        return ResponseEntity.ok(convertusertodto(user));
    }

    public Userdto convertusertodto(User user) {
        Userdto userdto = new Userdto();
        userdto.setId(user.getId());
        userdto.setUsername(user.getUsername());
        userdto.setEmail(user.getEmail());

        return userdto;
    }
}
