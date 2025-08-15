package com.headphone_stock_management.service;

import com.headphone_stock_management.model.OutGoingStock;
import com.headphone_stock_management.model.Product;
import com.headphone_stock_management.model.Driver;
import com.headphone_stock_management.model.Vehicle;
import com.headphone_stock_management.repository.OutGoingStockRepository;
import com.headphone_stock_management.repository.ProductRepository;
import com.headphone_stock_management.repository.DriverRepository;
import com.headphone_stock_management.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class OutGoingStockService {

    private final OutGoingStockRepository outGoingStockRepository;
    private final ProductRepository productRepository;
    private final DriverRepository driverRepository;
    private final VehicleRepository vehicleRepository;

    @Autowired
    public OutGoingStockService(OutGoingStockRepository outGoingStockRepository,
                                ProductRepository productRepository,
                                DriverRepository driverRepository,
                                VehicleRepository vehicleRepository) {
        this.outGoingStockRepository = outGoingStockRepository;
        this.productRepository = productRepository;
        this.driverRepository = driverRepository;
        this.vehicleRepository = vehicleRepository;
    }

    public List<OutGoingStock> getAll() {
        return outGoingStockRepository.findAll();
    }

    public Optional<OutGoingStock> getById(Long id) {
        return outGoingStockRepository.findById(id);
    }

    public OutGoingStock insert(OutGoingStock stock) {
        // Fetch product info
        Product product = productRepository.findById(stock.getProductId()).orElse(null);
        if (product == null) {
            throw new RuntimeException("Product not found");
        }

        // Fetch driver info
        Driver driver = driverRepository.findById(stock.getDriverId()).orElse(null);
        if (driver == null) {
            throw new RuntimeException("Driver not found");
        }

        // Fetch vehicle info
        Vehicle vehicle = vehicleRepository.findById(stock.getVehicleId()).orElse(null);
        if (vehicle == null) {
            throw new RuntimeException("Vehicle not found");
        }

        // Update stock with names for easy frontend display
        stock.setProductName(product.getModel() + " (" + product.getBrand() + ")");
        stock.setDriverName(driver.getName());
        stock.setVehicleName(vehicle.getName());

        // Set current datetime if not set
        if (stock.getDateTime() == null) {
            stock.setDateTime(LocalDateTime.now());
        }

        // Update product quantity (reduce quantity by stock.quantity)
        int newQuantity = product.getQuantity() - stock.getQuantity();
        if (newQuantity < 0) {
            throw new RuntimeException("Insufficient product quantity");
        }
        product.setQuantity(newQuantity);
        productRepository.save(product);

        return outGoingStockRepository.save(stock);
    }

    public OutGoingStock update(Long id, OutGoingStock updatedStock) {
        return outGoingStockRepository.findById(id).map(existing -> {
            // If quantity or product changed, update product stock accordingly

            // Fetch old product
            Product oldProduct = productRepository.findById(existing.getProductId()).orElse(null);
            Product newProduct = productRepository.findById(updatedStock.getProductId()).orElse(null);
            if (oldProduct == null || newProduct == null) {
                throw new RuntimeException("Product not found");
            }

            // Restore old product quantity first
            oldProduct.setQuantity(oldProduct.getQuantity() + existing.getQuantity());
            productRepository.save(oldProduct);

            // Deduct new quantity from new product
            int newQty = newProduct.getQuantity() - updatedStock.getQuantity();
            if (newQty < 0) {
                throw new RuntimeException("Insufficient product quantity");
            }
            newProduct.setQuantity(newQty);
            productRepository.save(newProduct);

            existing.setCompanyName(updatedStock.getCompanyName());
            existing.setProductId(updatedStock.getProductId());
            existing.setProductName(newProduct.getModel() + " (" + newProduct.getBrand() + ")");
            existing.setQuantity(updatedStock.getQuantity());

            // Driver
            Driver driver = driverRepository.findById(updatedStock.getDriverId()).orElse(null);
            if (driver == null) throw new RuntimeException("Driver not found");
            existing.setDriverId(updatedStock.getDriverId());
            existing.setDriverName(driver.getName());

            // Vehicle
            Vehicle vehicle = vehicleRepository.findById(updatedStock.getVehicleId()).orElse(null);
            if (vehicle == null) throw new RuntimeException("Vehicle not found");
            existing.setVehicleId(updatedStock.getVehicleId());
            existing.setVehicleName(vehicle.getName());

            existing.setDateTime(updatedStock.getDateTime());

            return outGoingStockRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Outgoing stock not found"));
    }

    public boolean delete(Long id) {
        Optional<OutGoingStock> existingOpt = outGoingStockRepository.findById(id);
        if (existingOpt.isPresent()) {
            OutGoingStock existing = existingOpt.get();

            // Restore product quantity
            Product product = productRepository.findById(existing.getProductId()).orElse(null);
            if (product != null) {
                product.setQuantity(product.getQuantity() + existing.getQuantity());
                productRepository.save(product);
            }

            outGoingStockRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
