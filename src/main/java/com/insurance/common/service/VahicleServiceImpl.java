package com.insurance.common.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.insurance.common.entity.Vehicle;
import com.insurance.common.repository.VehicleRepository;

@Service
public class VahicleServiceImpl implements VehicleService{

	private VehicleRepository vehicleRepository;
	
	public VahicleServiceImpl(VehicleRepository vehicleRepository) {
		this.vehicleRepository = vehicleRepository;
	}


	@Override
	public Vehicle addVehicle(Vehicle vehicle) {
		return vehicleRepository.save(vehicle);
	}

	@Override
	public Vehicle getVehicleById(Long id) {
		return vehicleRepository.findById(id).orElseThrow(() -> new RuntimeException("Vehicle not found with id: "+id));
	}

	@Override
	public Vehicle getVehicleByRegistrationNumber(String registrationNumber) {
		return vehicleRepository.findByRegistrationNumber(registrationNumber);
	}

	@Override
	public List<Vehicle> getVehicleByUser(Long userId) {
		return vehicleRepository.findByUserId(userId);
	}

	@Override
	public List<Vehicle> getAllVehicles() {
		return vehicleRepository.findAll();
	}

	@Override
	public Vehicle updateVehicle(Long id, Vehicle updateVehicle) {
		Vehicle vehicle = getVehicleById(id);
		vehicle.setModel(updateVehicle.getModel());
		vehicle.setRegistrationNumber(updateVehicle.getRegistrationNumber());
		vehicle.setAge(updateVehicle.getAge());
		vehicle.setUser(updateVehicle.getUser());
		
		return vehicleRepository.save(vehicle);
	}

	@Override
	public void deleteVehicle(Long registrationNumber) {
		vehicleRepository.deleteById(registrationNumber);
		
	}
	
}
