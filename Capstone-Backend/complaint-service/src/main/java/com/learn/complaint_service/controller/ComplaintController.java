package com.learn.complaint_service.controller;

import com.learn.complaint_service.dto.ComplaintRequestDTO;
import com.learn.complaint_service.enums.ComplaintStatus;
import com.learn.complaint_service.model.Complaint;
import com.learn.complaint_service.service.ComplaintService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/complaints")
public class ComplaintController {

    private final ComplaintService complaintService;

    public ComplaintController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    // USER
    @PostMapping
    public Complaint createComplaint(@RequestBody ComplaintRequestDTO dto) {
        Complaint complaint = new Complaint();
        complaint.setUserId(dto.getUserId());
        complaint.setSubject(dto.getSubject());
        complaint.setDescription(dto.getDescription());
        return complaintService.createComplaint(complaint);
    }

    @GetMapping("/user/{userId}")
    public List<Complaint> getUserComplaints(@PathVariable Long userId) {
        return complaintService.getUserComplaints(userId);
    }

    // ADMIN
    @GetMapping("/admin/all")
    public List<Complaint> getAllComplaints() {
        return complaintService.getAllComplaints();
    }

    @PutMapping("/admin/{complaintId}")
    public Complaint updateComplaintStatus(
            @PathVariable Long complaintId,
            @RequestParam ComplaintStatus status
    ) {
        return complaintService.updateComplaintStatus(complaintId, status);
    }
}
