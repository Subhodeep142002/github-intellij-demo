package com.insurance.admin.controller;

import com.insurance.admin.dto.ApproveClaimRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/claims")
public class AdminClaimController {

    @PutMapping("/approve")
    public ResponseEntity<String> approveClaim(@RequestBody ApproveClaimRequest request) {
        if (request.isApproved()) {
            return ResponseEntity.ok("Claim ID " + request.getClaimId() + " approved successfully.");
        } else {
            return ResponseEntity.ok("Claim ID " + request.getClaimId() + " rejected.");
        }
    }
}