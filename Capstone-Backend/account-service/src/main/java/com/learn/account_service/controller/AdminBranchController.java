package com.learn.account_service.controller;

import com.learn.account_service.model.Branch;
import com.learn.account_service.repository.BranchRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/branches")
public class AdminBranchController {

    private final BranchRepository branchRepository;

    public AdminBranchController(BranchRepository branchRepository) {
        this.branchRepository = branchRepository;
    }

    // ADMIN – add branch
    @PostMapping
    public Branch addBranch(@RequestBody Branch branch) {
        return branchRepository.save(branch);
    }
}
