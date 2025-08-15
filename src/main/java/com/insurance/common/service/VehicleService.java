package com.insurance.common.service;

import java.util.List;

import com.insurance.common.entity.Vehicle;

public interface VehicleService {

	Vehicle addVehicle(Vehicle vehicle);
	
	Vehicle getVehicleById(Long id);
	
	Vehicle getVehicleByRegistrationNumber(String registrationNumber);
	
	List<Vehicle> getVehicleByUser(Long userId);
	
	List<Vehicle> getAllVehicles();
	
	Vehicle updateVehicle(Long id, Vehicle updateVehicle);
	
	void deleteVehicle(Long registrationNumber);
}
