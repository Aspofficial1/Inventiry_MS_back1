package com.headphone_stock_management.service;

import com.headphone_stock_management.model.IncomeStock;
import com.headphone_stock_management.model.Product;
import com.headphone_stock_management.repository.IncomeStockRepository;
import com.headphone_stock_management.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class IncomeStockService {

    private final IncomeStockRepository incomeStockRepository;
    private final ProductRepository productRepository;

    @Autowired
    public IncomeStockService(IncomeStockRepository incomeStockRepository,
                              ProductRepository productRepository) {
        this.incomeStockRepository = incomeStockRepository;
        this.productRepository = productRepository;
    }

    /**
     * Persist a new IncomeStock entry <strong>and</strong> increment the
     * corresponding Product's quantity atomically.
     *
     * @param incomeStock the record to save
     * @return the saved IncomeStock entity
     */
    @Transactional
    public IncomeStock saveIncomeStock(IncomeStock incomeStock) {
        // Persist the income‑stock row first (so we have an ID if needed)
        IncomeStock savedIncome = incomeStockRepository.save(incomeStock);

        //Find the related product (throws if not found)
        Product product = productRepository.findById(
                        incomeStock.getProduct().getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Product not found: " + incomeStock.getProduct().getId()));

        //Increase the product's quantity
        int updatedQty = product.getQuantity() + incomeStock.getQuantity();
        product.setQuantity(updatedQty);

        //Persist the updated product
        productRepository.save(product);

        return savedIncome;
    }

    /**
     * Update an existing IncomeStock entry and adjust product quantities accordingly.
     */
    @Transactional
    public IncomeStock updateIncomeStock(Long id, IncomeStock updatedStock) {
        return incomeStockRepository.findById(id).map(existing -> {
            // Roll back previous quantity from old product
            Product oldProduct = productRepository.findById(existing.getProduct().getId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Old product not found: " + existing.getProduct().getId()));
            oldProduct.setQuantity(oldProduct.getQuantity() - existing.getQuantity());
            productRepository.save(oldProduct);

            // Add new quantity to updated product
            Product newProduct = productRepository.findById(updatedStock.getProduct().getId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "New product not found: " + updatedStock.getProduct().getId()));
            newProduct.setQuantity(newProduct.getQuantity() + updatedStock.getQuantity());
            productRepository.save(newProduct);

            // Update the income stock record
            existing.setCompanyName(updatedStock.getCompanyName());
            existing.setDriverName(updatedStock.getDriverName());
            existing.setDriverNIC(updatedStock.getDriverNIC());
            existing.setDriverNumber(updatedStock.getDriverNumber());
            existing.setTransactionDate(updatedStock.getTransactionDate());
            existing.setTransactionTime(updatedStock.getTransactionTime());
            existing.setQuantity(updatedStock.getQuantity());
            existing.setProduct(newProduct);

            return incomeStockRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Income stock not found with ID: " + id));
    }

    /**
     * Retrieve all income‑stock records.
     */
    public List<IncomeStock> getAllIncomeStock() {
        return incomeStockRepository.findAll();
    }

    /**
     * Retrieve a single income‑stock record by ID.
     */
    public Optional<IncomeStock> getIncomeStockById(Long id) {
        return incomeStockRepository.findById(id);
    }

    /**
     * Delete an income‑stock record. (If you need to roll back stock
     * quantities on delete, add that logic here.)
     */
    @Transactional
    public void deleteIncomeStock(Long id) {
        incomeStockRepository.deleteById(id);
    }
}
