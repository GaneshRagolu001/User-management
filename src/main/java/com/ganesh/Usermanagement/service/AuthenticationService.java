package com.ganesh.Usermanagement.service;


import com.ganesh.Usermanagement.JWT.JwtUtils;
import com.ganesh.Usermanagement.dto.LoginRequestdto;
import com.ganesh.Usermanagement.dto.LoginResponsedto;
import com.ganesh.Usermanagement.dto.RegisterRequestdto;
import com.ganesh.Usermanagement.dto.Userdto;
import com.ganesh.Usermanagement.entity.User;
import com.ganesh.Usermanagement.repository.UserRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class AuthenticationService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtils jwtservice;


    public Userdto registerNormalUser(RegisterRequestdto registerRequestdto) {

        System.out.println(">>>>>> Inside register controller  " + registerRequestdto );

        if(userRepository.findByUsername(registerRequestdto.getUsername()).isPresent()){
            throw new RuntimeException("User already present..");
        }

        Set<String> roles = new HashSet<>();
        roles.add("ROLE_USER");

        User user = new User();
        user.setEmail(registerRequestdto.getEmail());
        user.setUsername(registerRequestdto.getUsername());
        user.setPassword(passwordEncoder.encode(registerRequestdto.getPassword()));
        user.setRoles(roles);

        User saveduser = userRepository.save(user);

        return convertusertodto(saveduser);
    }

    public Userdto convertusertodto(User user) {
        Userdto userdto = new Userdto();
        userdto.setId(user.getId());
        userdto.setUsername(user.getUsername());
        userdto.setEmail(user.getEmail());

        return userdto;
    }

    public LoginResponsedto login(LoginRequestdto loginRequestdto) {
        User user = userRepository.findByUsername(loginRequestdto.getUsername())
                .orElseThrow(() -> new RuntimeException("user not found by " + loginRequestdto.getUsername()));

        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestdto.getUsername(),loginRequestdto.getPassword()));
        String jwtToken = jwtservice.generateToken(user);

        return LoginResponsedto.builder()
                .jwttoken(jwtToken)
                .userdto(convertusertodto(user))
                .build();
    }



    public @Nullable Userdto registerAdminUser(RegisterRequestdto registerRequestdto) {
        if(userRepository.findByUsername(registerRequestdto.getUsername()).isPresent()){
            throw new RuntimeException("User already present..");
        }

        Set<String> roles = new HashSet<>();
        roles.add("ROLE_ADMIN");
        roles.add("ROLE_USER");

        User user = new User();
        user.setEmail(registerRequestdto.getEmail());
        user.setUsername(registerRequestdto.getUsername());
        user.setPassword(passwordEncoder.encode(registerRequestdto.getPassword()));
        user.setRoles(roles);

        User saveduser = userRepository.save(user);

        return convertusertodto(saveduser);
    }

    public ResponseEntity<String> logout() {

        ResponseCookie responseCookie = ResponseCookie.from("JWT","")
                .httpOnly(true)
                .secure(true)
                .path("/")
                .maxAge(0)
                .sameSite("Strict")
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE,responseCookie.toString())
                .body("User successfully logedout...");
    }
}
