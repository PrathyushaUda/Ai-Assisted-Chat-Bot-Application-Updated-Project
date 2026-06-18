package com.springFramework.VehicleManagementSystem.Model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@Table(name = "vehicle_service")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long serviceId;

    private String vehicleNumber;

    private String ownerName;

    private String vehicleType;

    private String serviceType;

    private LocalDate serviceDate;

    private Double serviceCost;

    private String serviceStatus;

    private LocalDate nextServiceDate;
}
