package com.headphone_stock_management.controller;

import com.headphone_stock_management.model.OutGoingStock;
import com.headphone_stock_management.service.OutGoingStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/outgoing-stock")
@CrossOrigin(origins = "*")
public class OutGoingStockController {

    private final OutGoingStockService service;

    @Autowired
    public OutGoingStockController(OutGoingStockService service) {
        this.service = service;
    }

    @GetMapping
    public List<OutGoingStock> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<OutGoingStock> getById(@PathVariable Long id) {
        Optional<OutGoingStock> stock = service.getById(id);
        return stock.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<OutGoingStock> insert(@RequestBody OutGoingStock stock) {
        try {
            OutGoingStock created = service.insert(stock);
            return ResponseEntity.ok(created);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<OutGoingStock> update(@PathVariable Long id, @RequestBody OutGoingStock stock) {
        try {
            OutGoingStock updated = service.update(id, stock);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean deleted = service.delete(id);
        if (deleted) return ResponseEntity.noContent().build();
        else return ResponseEntity.notFound().build();
    }
}
