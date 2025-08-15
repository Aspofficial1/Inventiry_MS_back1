package com.headphone_stock_management.controller;

import com.headphone_stock_management.model.ImageProduct;
import com.headphone_stock_management.service.ImageProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/image-products")
@CrossOrigin(origins = "*")
//@CrossOrigin(origins = "http://localhost:3000")
public class ImageProductController {

    private final ImageProductService service;

    public ImageProductController(ImageProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<ImageProduct> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ImageProduct get(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public ImageProduct insert(@RequestBody ImageProduct imageProduct) {
        return service.insert(imageProduct);
    }

    @PutMapping("/{id}")
    public ImageProduct update(@PathVariable Long id, @RequestBody ImageProduct imageProduct) {
        return service.update(id, imageProduct);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
