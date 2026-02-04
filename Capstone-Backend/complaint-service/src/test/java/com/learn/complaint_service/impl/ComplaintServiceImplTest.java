package com.learn.complaint_service.impl;

import com.learn.complaint_service.enums.ComplaintStatus;
import com.learn.complaint_service.exception.ResourceNotFoundException;
import com.learn.complaint_service.model.Complaint;
import com.learn.complaint_service.repository.ComplaintRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ComplaintServiceImplTest {

    @Mock
    private ComplaintRepository complaintRepository;

    @InjectMocks
    private ComplaintServiceImpl complaintService;

    @Test
    void createComplaint_shouldSetStatusOpen() {

        Complaint complaint = new Complaint();
        complaint.setUserId(1L);

        when(complaintRepository.save(any()))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Complaint saved = complaintService.createComplaint(complaint);

        assertEquals(ComplaintStatus.OPEN, saved.getStatus());
    }

    @Test
    void getUserComplaints_shouldReturnList() {

        when(complaintRepository.findByUserId(1L))
                .thenReturn(List.of(new Complaint()));

        List<Complaint> complaints = complaintService.getUserComplaints(1L);

        assertEquals(1, complaints.size());
    }

    @Test
    void getAllComplaints_shouldReturnAll() {

        when(complaintRepository.findAll())
                .thenReturn(List.of(new Complaint(), new Complaint()));

        List<Complaint> complaints = complaintService.getAllComplaints();

        assertEquals(2, complaints.size());
    }

    @Test
    void updateComplaintStatus_shouldUpdateStatus() {

        Complaint complaint = new Complaint();
        complaint.setStatus(ComplaintStatus.OPEN);

        when(complaintRepository.findById(1L))
                .thenReturn(Optional.of(complaint));

        when(complaintRepository.save(any()))
                .thenReturn(complaint);

        Complaint updated =
                complaintService.updateComplaintStatus(1L, ComplaintStatus.RESOLVED);

        assertEquals(ComplaintStatus.RESOLVED, updated.getStatus());
    }

    @Test
    void updateComplaintStatus_shouldThrowException() {

        when(complaintRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () ->
                complaintService.updateComplaintStatus(1L, ComplaintStatus.RESOLVED));
    }
}

