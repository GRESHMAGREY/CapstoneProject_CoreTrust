package com.learn.complaint_service.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.learn.complaint_service.dto.ComplaintRequestDTO;
import com.learn.complaint_service.enums.ComplaintStatus;
import com.learn.complaint_service.model.Complaint;
import com.learn.complaint_service.service.ComplaintService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ComplaintController.class)
@AutoConfigureMockMvc(addFilters = false)
@ActiveProfiles("test")
class ComplaintControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ComplaintService complaintService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createComplaint_shouldReturnComplaint() throws Exception {

        ComplaintRequestDTO dto = new ComplaintRequestDTO();
        dto.setUserId(1L);
        dto.setSubject("ATM Issue");
        dto.setDescription("Money debited");

        Complaint complaint = new Complaint();
        complaint.setStatus(ComplaintStatus.OPEN);

        when(complaintService.createComplaint(any()))
                .thenReturn(complaint);

        mockMvc.perform(post("/complaints")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("OPEN"));
    }

    @Test
    void getUserComplaints_shouldReturnList() throws Exception {

        when(complaintService.getUserComplaints(1L))
                .thenReturn(List.of(new Complaint()));

        mockMvc.perform(get("/complaints/user/1"))
                .andExpect(status().isOk());
    }

    @Test
    void getAllComplaints_shouldReturnList() throws Exception {

        when(complaintService.getAllComplaints())
                .thenReturn(List.of(new Complaint()));

        mockMvc.perform(get("/complaints/admin/all"))
                .andExpect(status().isOk());
    }

    @Test
    void updateComplaintStatus_shouldUpdate() throws Exception {

        Complaint complaint = new Complaint();
        complaint.setStatus(ComplaintStatus.RESOLVED);

        when(complaintService.updateComplaintStatus(1L, ComplaintStatus.RESOLVED))
                .thenReturn(complaint);

        mockMvc.perform(put("/complaints/admin/1")
                        .param("status", "RESOLVED"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("RESOLVED"));
    }
}
