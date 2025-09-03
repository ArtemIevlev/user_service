package com.ievlev.user_service.controller;

import com.ievlev.user_service.dto.ResponseUserDTO;

import com.ievlev.user_service.security.CustomUserDetails;
import com.ievlev.user_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserController {
    
    
    private final UserService userService;

    @GetMapping("/user")
    public ResponseEntity<ResponseUserDTO> userInfo(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null){
            return ResponseEntity.status(401).body(null);
        }else {
            CustomUserDetails userDetails = (CustomUserDetails)authentication.getPrincipal();
            return ResponseEntity.ok(userService.findUserByDetails(userDetails));
        }
    }
}
