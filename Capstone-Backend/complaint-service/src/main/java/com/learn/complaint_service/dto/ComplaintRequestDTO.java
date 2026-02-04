package com.learn.complaint_service.dto;

import lombok.Data;

@Data
public class ComplaintRequestDTO {

    private Long userId;
    private String subject;
    private String description;
}
