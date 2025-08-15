package com.insurance.common.service;

import com.insurance.common.entity.Estimate;

public interface EstimateService {

	Estimate createEstimate(Estimate estimate);
	
	Estimate getEstimateByClaim(Long claimId);
}
