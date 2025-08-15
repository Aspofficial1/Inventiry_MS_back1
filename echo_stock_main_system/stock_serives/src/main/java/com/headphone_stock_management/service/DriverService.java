package com.headphone_stock_management.service;

import com.headphone_stock_management.model.Driver;
import com.headphone_stock_management.repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DriverService {

    private final DriverRepository driverRepository;

    @Autowired
    public DriverService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    // Get all drivers
    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    // Add a new driver
    public Driver addDriver(Driver driver) {
        return driverRepository.save(driver);
    }

    // Get driver by ID
    public Optional<Driver> getDriverById(Long id) {
        return driverRepository.findById(id);
    }

    // Update existing driver
    public Driver updateDriver(Long id, Driver updatedDriver) {
        return driverRepository.findById(id).map(existing -> {
            existing.setName(updatedDriver.getName());
            existing.setAddress(updatedDriver.getAddress());
            existing.setMobile(updatedDriver.getMobile());
            existing.setNic(updatedDriver.getNic());
            existing.setLicense(updatedDriver.getLicense());
            existing.setVehicleId(updatedDriver.getVehicleId());
            existing.setVehicleName(updatedDriver.getVehicleName());
            return driverRepository.save(existing);
        }).orElse(null);
    }

    // Delete driver
    public boolean deleteDriver(Long id) {
        if (driverRepository.existsById(id)) {
            driverRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
