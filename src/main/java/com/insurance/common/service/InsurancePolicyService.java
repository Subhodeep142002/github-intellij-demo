package com.insurance.common.service;

import java.util.List;

import com.insurance.common.entity.InsurancePolicy;

public interface InsurancePolicyService {

	InsurancePolicy createPolicy(InsurancePolicy policy);
	
	InsurancePolicy getPolicyById(Long id);
	
	InsurancePolicy getPolicyByNumber(String policyNumber);
	
	List<InsurancePolicy> getAllPolicies();
	
	List<InsurancePolicy> getActivePolicies();
	
	InsurancePolicy updatePolicy(Long policyId, InsurancePolicy updatePolicy);
	
	void deletePolicy(Long policyId);
	
}
