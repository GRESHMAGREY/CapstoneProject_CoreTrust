package com.learn.user_service.dto;

import lombok.Data;

@Data
public class AdminProfileRequestDTO {
    private String fullName;
    private String email;
    private String phoneNumber;
    private String address;
}
