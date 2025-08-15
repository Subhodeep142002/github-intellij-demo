package com.insurance.common.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.insurance.common.entity.InsurancePolicy;
import com.insurance.common.entity.Status;
import com.insurance.common.repository.InsurancePolicyRepository;

@Service
public class InsurancePolicyServiceImpl implements InsurancePolicyService{

	private InsurancePolicyRepository insurancePolicyRepository;
	
	public InsurancePolicyServiceImpl(InsurancePolicyRepository insurancePolicyRepository) {
		this.insurancePolicyRepository = insurancePolicyRepository;
	}

	@Override
	public InsurancePolicy createPolicy(InsurancePolicy policy) {
		return insurancePolicyRepository.save(policy);
	}

	@Override
	public InsurancePolicy getPolicyById(Long id) {
		return insurancePolicyRepository.findById(id).orElseThrow(() -> new RuntimeException("Policy not found with Id: "+id));
	}

	@Override
	public InsurancePolicy getPolicyByNumber(String policyNumber) {
		
		return insurancePolicyRepository.findByPolicyNumber(policyNumber);
	}

	@Override
	public List<InsurancePolicy> getAllPolicies() {
		return insurancePolicyRepository.findAll();
	}

	@Override
	public List<InsurancePolicy> getActivePolicies() {
		
		return insurancePolicyRepository.findByStatus(Status.ACTIVE);
	}

	@Override
	public InsurancePolicy updatePolicy(Long policyId, InsurancePolicy updatePolicy) {
		InsurancePolicy existingPolicy = getPolicyById(policyId);
		existingPolicy.setPolicyNumber(updatePolicy.getPolicyNumber());
		existingPolicy.setStatus(updatePolicy.getStatus());
		existingPolicy.setType(updatePolicy.getType());
		existingPolicy.setVehicle(updatePolicy.getVehicle());
		
		return insurancePolicyRepository.save(existingPolicy);
	}

	@Override
	public void deletePolicy(Long policyId) {
		insurancePolicyRepository.deleteById(policyId);
		
	}
	
}
