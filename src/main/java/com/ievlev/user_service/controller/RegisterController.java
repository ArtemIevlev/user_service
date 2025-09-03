package com.ievlev.user_service.controller;

import com.ievlev.user_service.dto.RegistrationRequestDTO;

import com.ievlev.user_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
public class RegisterController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegistrationRequestDTO requestDTO) {
        userService.registerUser(requestDTO);
        return ResponseEntity.ok("User registered successfully");
    }
}
