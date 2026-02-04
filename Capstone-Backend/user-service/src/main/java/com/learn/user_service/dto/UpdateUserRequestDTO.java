package com.learn.user_service.dto;

import lombok.Data;

@Data
public class UpdateUserRequestDTO {
    private String username;
    private String role; // ADMIN or CUSTOMER
}
