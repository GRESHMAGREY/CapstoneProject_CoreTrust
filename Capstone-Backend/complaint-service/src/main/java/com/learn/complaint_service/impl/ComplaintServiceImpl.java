package com.learn.complaint_service.impl;

import com.learn.complaint_service.enums.ComplaintStatus;
import com.learn.complaint_service.exception.ResourceNotFoundException;
import com.learn.complaint_service.model.Complaint;
import com.learn.complaint_service.repository.ComplaintRepository;
import com.learn.complaint_service.service.ComplaintService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ComplaintServiceImpl implements ComplaintService {

    private final ComplaintRepository complaintRepository;

    public ComplaintServiceImpl(ComplaintRepository complaintRepository) {
        this.complaintRepository = complaintRepository;
    }

    // USER: Create complaint
    @Override
    public Complaint createComplaint(Complaint complaint) {
        complaint.setStatus(ComplaintStatus.OPEN);
        return complaintRepository.save(complaint);
    }

    // USER: View own complaints
    @Override
    public List<Complaint> getUserComplaints(Long userId) {
        return complaintRepository.findByUserId(userId);
    }

    // ADMIN: View all complaints
    @Override
    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }

    // ADMIN: Update complaint status
    @Override
    public Complaint updateComplaintStatus(Long complaintId, ComplaintStatus status) {

        Optional<Complaint> optionalComplaint = complaintRepository.findById(complaintId);

        if (optionalComplaint.isEmpty()) {
            throw new ResourceNotFoundException("Complaint not found");
        }

        Complaint complaint = optionalComplaint.get();
        complaint.setStatus(status);

        return complaintRepository.save(complaint);
    }
}
