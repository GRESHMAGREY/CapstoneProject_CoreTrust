package com.learn.auth_service.dto;

import lombok.Data;

@Data
public class AdminRegisterRequestDTO {
    private String username;
    private String password;
    private String secretKey;
}