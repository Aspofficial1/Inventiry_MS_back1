package com.headphone_stock_management.controller;

import com.headphone_stock_management.model.Transaction;
import com.headphone_stock_management.model.TransactionType;
import com.headphone_stock_management.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "http://localhost:3000")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping
    public Transaction recordTransaction(@RequestBody Map<String, Object> body) {
        Long productId = Long.parseLong(body.get("productId").toString());
        TransactionType type = TransactionType.valueOf(body.get("type").toString());
        int quantity = Integer.parseInt(body.get("quantity").toString());

        //  Extract projectName if available
        String projectName = body.get("projectName") != null ? body.get("projectName").toString() : null;

        return service.createTransaction(productId, type, quantity, projectName);
    }

    @GetMapping
    public List<Transaction> getAllTransactions() {
        return service.getAllTransactions();
    }
}
