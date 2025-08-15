package com.headphone_stock_management.controller;

import com.headphone_stock_management.model.IncomeStock;
import com.headphone_stock_management.service.IncomeStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/income")
@CrossOrigin(origins = "http://localhost:3000")
public class IncomeStockController {

    private final IncomeStockService incomeStockService;

    @Autowired
    public IncomeStockController(IncomeStockService incomeStockService) {
        this.incomeStockService = incomeStockService;
    }

    // 🔹 POST: Save new income stock
    @PostMapping
    public ResponseEntity<IncomeStock> createIncomeStock(@RequestBody IncomeStock incomeStock) {
        IncomeStock saved = incomeStockService.saveIncomeStock(incomeStock);
        return ResponseEntity.ok(saved);
    }

    // GET: Get all income stock
    @GetMapping
    public ResponseEntity<List<IncomeStock>> getAllIncomeStock() {
        return ResponseEntity.ok(incomeStockService.getAllIncomeStock());
    }

    // GET: Get single income stock by ID
    @GetMapping("/{id}")
    public ResponseEntity<IncomeStock> getById(@PathVariable Long id) {
        return incomeStockService.getIncomeStockById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // PUT: Update income stock by ID
    @PutMapping("/{id}")
    public ResponseEntity<IncomeStock> updateIncomeStock(@PathVariable Long id, @RequestBody IncomeStock incomeStock) {
        try {
            IncomeStock updated = incomeStockService.updateIncomeStock(id, incomeStock);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE: Delete by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        incomeStockService.deleteIncomeStock(id);
        return ResponseEntity.noContent().build();
    }
}
