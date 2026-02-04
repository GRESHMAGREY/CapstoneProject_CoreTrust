package com.learn.complaint_service.model;

import com.learn.complaint_service.enums.ComplaintStatus;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "complaint")
@Data
public class Complaint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long complaintId;

    private Long userId;

    private String subject;

    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ComplaintStatus status;
}
