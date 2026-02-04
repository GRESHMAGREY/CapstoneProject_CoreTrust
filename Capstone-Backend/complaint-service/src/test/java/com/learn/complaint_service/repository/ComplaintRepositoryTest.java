package com.learn.complaint_service.repository;

import com.learn.complaint_service.enums.ComplaintStatus;
import com.learn.complaint_service.model.Complaint;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class ComplaintRepositoryTest {

    @Autowired
    private ComplaintRepository repository;

    @Test
    void findByUserId_shouldReturnData() {

        Complaint complaint = new Complaint();
        complaint.setUserId(1L);
        complaint.setSubject("Test");
        complaint.setDescription("Test Desc");
        complaint.setStatus(ComplaintStatus.OPEN); 

        repository.save(complaint);

        assertFalse(repository.findByUserId(1L).isEmpty());
    }
}

