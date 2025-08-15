package com.insurance.admin.service;

import com.insurance.admin.dto.ApproveClaimRequest;
import com.insurance.common.entity.Claim;
import com.insurance.common.repository.ClaimRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminClaimService {

    @Autowired
    private ClaimRepository claimRepository;

    public String approveClaim(ApproveClaimRequest request) {
        Claim claim = claimRepository.findById(request.getClaimId())
            .orElseThrow(() -> new RuntimeException(
                    "Claim not found with ID: " + request.getClaimId()
            ));

        claim.setApproved(request.isApproved());
        claim.setRemarks(request.getRemarks());
        claimRepository.save(claim);

        return request.isApproved()
                ? "Claim ID " + request.getClaimId() + " approved successfully."
                : "Claim ID " + request.getClaimId() + " rejected.";
}
}