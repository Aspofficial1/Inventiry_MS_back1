package com.headphone_stock_management.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "outgoing_stock")
public class OutGoingStock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String companyName;

    private Long productId;
    private String productName;

    private int quantity;

    private Long driverId;
    private String driverName;

    private Long vehicleId;
    private String vehicleName;

    private LocalDateTime dateTime;

    public OutGoingStock() {}

    // Constructors, getters, setters

    public OutGoingStock(String companyName, Long productId, String productName, int quantity,
                         Long driverId, String driverName, Long vehicleId, String vehicleName,
                         LocalDateTime dateTime) {
        this.companyName = companyName;
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.driverId = driverId;
        this.driverName = driverName;
        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.dateTime = dateTime;
    }

    // All getters and setters below...
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public Long getDriverId() { return driverId; }
    public void setDriverId(Long driverId) { this.driverId = driverId; }

    public String getDriverName() { return driverName; }
    public void setDriverName(String driverName) { this.driverName = driverName; }

    public Long getVehicleId() { return vehicleId; }
    public void setVehicleId(Long vehicleId) { this.vehicleId = vehicleId; }

    public String getVehicleName() { return vehicleName; }
    public void setVehicleName(String vehicleName) { this.vehicleName = vehicleName; }

    public LocalDateTime getDateTime() { return dateTime; }
    public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }
}
