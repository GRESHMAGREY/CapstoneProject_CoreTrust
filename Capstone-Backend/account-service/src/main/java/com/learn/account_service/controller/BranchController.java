package com.learn.account_service.controller;

import com.learn.account_service.model.Branch;
import com.learn.account_service.repository.BranchRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/branches")
public class BranchController {

    private final BranchRepository branchRepository;

    public BranchController(BranchRepository branchRepository) {
        this.branchRepository = branchRepository;
    }

    // CUSTOMER – view branches
    @GetMapping
    public List<Branch> getAllBranches() {
        return branchRepository.findAll();
    }
}
