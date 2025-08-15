package com.insurance.common.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insurance.common.entity.InsurancePolicy;

import com.insurance.common.entity.Status;

public interface InsurancePolicyRepository extends JpaRepository<InsurancePolicy, Long> {

	List<InsurancePolicy> findByStatus(Status active);
	
	InsurancePolicy findByPolicyNumber(String policyNo);

}