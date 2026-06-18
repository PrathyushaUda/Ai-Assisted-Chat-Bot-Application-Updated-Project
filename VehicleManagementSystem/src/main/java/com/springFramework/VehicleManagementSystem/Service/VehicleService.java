package com.springFramework.VehicleManagementSystem.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springFramework.VehicleManagementSystem.Model.Vehicle;
import com.springFramework.VehicleManagementSystem.Repository.VehicleRepo;
@Service
public class VehicleService implements VehicleInf{
	
@Autowired
VehicleRepo vehicleRepo;
	@Override
	public Vehicle addService(Vehicle vehicle) {
		
		return vehicleRepo.save(vehicle);
	}

	@Override
	public List<Vehicle> getAllServices() {
		
		return vehicleRepo.findAll();
	}

	@Override
	public Vehicle getVehicleById(Long id) {
		
		return vehicleRepo.findById(id).orElseThrow();
	}

	@Override
	public Vehicle updateService(Long id, Vehicle vehicle) {
		Vehicle existing=getVehicleById(id);
		existing.setVehicleNumber(
                vehicle.getVehicleNumber());

        existing.setOwnerName(
                vehicle.getOwnerName());

        existing.setVehicleType(
                vehicle.getVehicleType());

        existing.setServiceType(
                vehicle.getServiceType());

        existing.setServiceDate(
                vehicle.getServiceDate());

        existing.setServiceCost(
                vehicle.getServiceCost());

        existing.setServiceStatus(
                vehicle.getServiceStatus());

        existing.setNextServiceDate(
                vehicle.getNextServiceDate());
		return vehicleRepo.save(existing);
	}

	@Override
	public void deleteService(Long id) {
		Vehicle vehi=getVehicleById(id);
		vehicleRepo.delete(vehi);
	}

	

}
