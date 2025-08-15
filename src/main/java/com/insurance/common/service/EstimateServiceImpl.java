package com.insurance.common.service;

import org.springframework.stereotype.Service;

import com.insurance.common.entity.Estimate;
import com.insurance.common.repository.EstimateRepository;

@Service
public class EstimateServiceImpl implements EstimateService{

	private final EstimateRepository estimateRepository;
	
	public EstimateServiceImpl(EstimateRepository estimateRepository) {
		this.estimateRepository = estimateRepository;
	}
	
	@Override
	public Estimate createEstimate(Estimate estimate) {
		return estimateRepository.save(estimate);
	}

	@Override
	public Estimate getEstimateByClaim(Long claimId) {
		return estimateRepository.findByClaimId(claimId);
	}

	
}
