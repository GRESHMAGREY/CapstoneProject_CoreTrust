package com.learn.complaint_service.service;

import com.learn.complaint_service.enums.ComplaintStatus;
import com.learn.complaint_service.model.Complaint;

import java.util.List;

public interface ComplaintService {

	Complaint createComplaint(Complaint complaint);

	List<Complaint> getUserComplaints(Long userId);

	List<Complaint> getAllComplaints();

	Complaint updateComplaintStatus(Long complaintId, ComplaintStatus status);
}
