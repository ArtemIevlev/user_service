package com.ievlev.user_service.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;
import java.util.UUID;

@Getter
@Setter
public class ResponseUserDTO {

    private UUID id;

    private String fullName;

    private String email;

    private String phoneNumber;

    private Set<String> roles;
}
