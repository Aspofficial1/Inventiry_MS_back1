package com.headphone_stock_management.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Product product;

    @Enumerated(EnumType.STRING)
    private TransactionType type;

    private int quantity;

    private double unitPrice;

    private String projectName;

    private LocalDateTime date;

    public Transaction() {}

    public Transaction(Long id, Product product, TransactionType type, int quantity,
                       double unitPrice, String projectName, LocalDateTime date) {
        this.id = id;
        this.product = product;
        this.type = type;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.projectName = projectName;
        this.date = date;
    }

    // Getters and Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public TransactionType getType() { return type; }
    public void setType(TransactionType type) { this.type = type; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }
}
