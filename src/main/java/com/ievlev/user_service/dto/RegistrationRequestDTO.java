package com.ievlev.user_service.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class RegistrationRequestDTO {

    private String fullName;

    private String email;

    private String password;

    private String phoneNumber;

    private Set<String> roles;
}
