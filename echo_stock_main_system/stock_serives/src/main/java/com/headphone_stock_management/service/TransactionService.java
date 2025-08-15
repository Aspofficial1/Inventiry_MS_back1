package com.headphone_stock_management.service;

import com.headphone_stock_management.model.*;
import com.headphone_stock_management.repository.ProductRepository;
import com.headphone_stock_management.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepo;
    private final ProductRepository productRepo;

    public TransactionService(TransactionRepository transactionRepo, ProductRepository productRepo) {
        this.transactionRepo = transactionRepo;
        this.productRepo = productRepo;
    }

    // Updated method to accept projectName
    public Transaction createTransaction(Long productId, TransactionType type, int quantity, String projectName) {
        Product product = productRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (type == TransactionType.SALE) {
            if (product.getQuantity() < quantity) {
                throw new RuntimeException("Not enough stock");
            }
            product.setQuantity(product.getQuantity() - quantity);
        } else if (type == TransactionType.PURCHASE) {
            product.setQuantity(product.getQuantity() + quantity);
        }

        productRepo.save(product);

        Transaction t = new Transaction();
        t.setProduct(product);
        t.setType(type);
        t.setQuantity(quantity);
        t.setUnitPrice(product.getPrice()); // Save current unit price
        t.setProjectName(type == TransactionType.SALE ? projectName : null); // Only for SALE (2nd page)
        t.setDate(LocalDateTime.now());

        return transactionRepo.save(t);
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepo.findAll();
    }
}
