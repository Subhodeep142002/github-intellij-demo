package com.insurance.common.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insurance.common.entity.Claim;
import com.insurance.common.entity.ClaimStatus;

import java.util.List;
public interface ClaimRepository extends JpaRepository<Claim, Long>{
	
	List<Claim> findUserById(Long userId);
	List<Claim> findByInsurancePolicyId(Long policyId);
	
	List<Claim> findByStatus(ClaimStatus status);

}