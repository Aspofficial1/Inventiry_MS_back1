package com.headphone_stock_management.repository;

import com.headphone_stock_management.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    Optional<Vehicle> findByVehicleId(String vehicleId);

    void deleteByVehicleId(String vehicleId);

    boolean existsByVehicleId(String vehicleId);
}
