package com.springFramework.VehicleManagementSystem.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springFramework.VehicleManagementSystem.Model.Vehicle;
import com.springFramework.VehicleManagementSystem.Service.VehicleService;

@RestController
@RequestMapping("/api/services")
@CrossOrigin(origins = "http://localhost:3000")
public class VehicleController {
@Autowired
VehicleService vehicleService;
@PostMapping("/")
public Vehicle insertVehicle(@RequestBody Vehicle vehicle) {
	return vehicleService.addService(vehicle);
}
@GetMapping("/retrive/{id}")
public Vehicle getById(@PathVariable Long id) {
    return vehicleService.getVehicleById(id);
}

@GetMapping()
public List<Vehicle> getAllServices(){
	return vehicleService. getAllServices();
}
@PutMapping("/update/{id}")
public Vehicle updateService(
        @PathVariable Long id, @RequestBody Vehicle vehicle) {
    return vehicleService.updateService(id,vehicle);
}
@DeleteMapping("/delete/{id}")
public String deleteService(@PathVariable Long id) {

    vehicleService.deleteService(id);

    return "Service Deleted Successfully";
}
}
