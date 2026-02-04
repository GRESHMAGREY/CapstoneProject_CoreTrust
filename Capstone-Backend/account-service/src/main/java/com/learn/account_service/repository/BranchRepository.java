package com.learn.account_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.learn.account_service.model.Branch;

public interface BranchRepository extends JpaRepository<Branch, Long> {
}
