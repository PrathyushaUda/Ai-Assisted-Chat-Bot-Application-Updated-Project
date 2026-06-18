package com.springFramework.VehicleManagementSystem.Service;

import java.util.List;

import com.springFramework.VehicleManagementSystem.Model.Vehicle;

public interface VehicleInf {
	 Vehicle addService(Vehicle service);

	    List<Vehicle> getAllServices();

	    Vehicle getVehicleById(Long id);

	    Vehicle updateService(Long id,Vehicle service);

	    void deleteService(Long id);

		
}
