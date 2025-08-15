package com.headphone_stock_management.service;

import com.headphone_stock_management.model.Vehicle;
import com.headphone_stock_management.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    @Autowired
    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    public Optional<Vehicle> getVehicleByVehicleId(String vehicleId) {
        return vehicleRepository.findByVehicleId(vehicleId);
    }

    @Transactional
    public Vehicle saveVehicle(Vehicle vehicle) {
        if (vehicleRepository.existsByVehicleId(vehicle.getVehicleId())) {
            throw new IllegalArgumentException("Vehicle ID already exists: " + vehicle.getVehicleId());
        }
        return vehicleRepository.save(vehicle);
    }

    @Transactional
    public Vehicle updateVehicle(String vehicleId, Vehicle vehicleDetails) {
        Vehicle existingVehicle = vehicleRepository.findByVehicleId(vehicleId)
                .orElseThrow(() -> new IllegalArgumentException("Vehicle not found with ID: " + vehicleId));

        existingVehicle.setName(vehicleDetails.getName());
        existingVehicle.setModel(vehicleDetails.getModel());
        existingVehicle.setLicensePlate(vehicleDetails.getLicensePlate());
        existingVehicle.setDriverId(vehicleDetails.getDriverId());
        existingVehicle.setDriverName(vehicleDetails.getDriverName());
        existingVehicle.setDriverNumber(vehicleDetails.getDriverNumber());
        existingVehicle.setPurchaseDate(vehicleDetails.getPurchaseDate());

        return vehicleRepository.save(existingVehicle);
    }

    @Transactional
    public void deleteVehicleByVehicleId(String vehicleId) {
        vehicleRepository.deleteByVehicleId(vehicleId);
    }
}
