package com.insurance.common.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insurance.common.entity.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

	List<Vehicle> findByUserId(Long userId);
	
	Vehicle findByRegistrationNumber(String registrationNumber);
	
}