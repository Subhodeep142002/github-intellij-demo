package com.insurance.common.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.insurance.common.entity.Claim;
import com.insurance.common.entity.ClaimStatus;
import com.insurance.common.repository.ClaimRepository;

@Service
public class ClaimServiceImpl implements ClaimService{

	private final ClaimRepository claimRepository;
	
	public ClaimServiceImpl(ClaimRepository claimRepository) {
		this.claimRepository = claimRepository;
	}
	
	@Override
	public Claim fileClaim(Claim claim) {
		claim.setStatus(ClaimStatus.PENDING);
		claim.setClaimDate(LocalDate.now());
		return claimRepository.save(claim);
	}

	@Override
	public Claim approveClaim(long claimId) {
		Claim claim= claimRepository.findById(claimId).orElseThrow(() -> new RuntimeException("Claim not found with Id: "+claimId));
		claim.setStatus(ClaimStatus.APPROVED);
		return claimRepository.save(claim);
	}

	@Override
	public Claim rejectClaim(long claimId) {
		Claim claim=claimRepository.findById(claimId).orElseThrow(() -> new RuntimeException("Clai not found with Id: "+claimId));
		claim.setStatus(ClaimStatus.REJECTED);
		return claimRepository.save(claim);
	}

	@Override
	public List<Claim> getClaimByUser(long userId) {
		return claimRepository.findUserById(userId);
	}

	@Override
	public List<Claim> getClaimByPolicy(long policyId) {
		List<Claim> claim= claimRepository.findByInsurancePolicyId(policyId);
		return claim;
	}

	@Override
	public List<Claim> getPendingClaims() {
		List<Claim> claim= claimRepository.findByStatus(ClaimStatus.PENDING);
		return claim;
	}
	
}
