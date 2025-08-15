package com.insurance.common.service;

import java.util.List;

import com.insurance.common.entity.Claim;

public interface ClaimService {

	Claim fileClaim(Claim claim);
	
	Claim approveClaim(long claimId);
	
	Claim rejectClaim(long claimId);
	
	List<Claim> getClaimByUser(long userId);
	
	List<Claim> getClaimByPolicy(long policyId);
	
	List<Claim> getPendingClaims();
}
