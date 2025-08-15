package com.insurance.common.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insurance.common.entity.Estimate;

public interface EstimateRepository extends JpaRepository<Estimate, Long>{
	Estimate findByClaimId(Long claimId);
}