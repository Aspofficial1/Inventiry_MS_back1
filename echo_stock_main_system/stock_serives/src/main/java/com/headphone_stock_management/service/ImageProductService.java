package com.headphone_stock_management.service;

import com.headphone_stock_management.model.ImageProduct;
import com.headphone_stock_management.repository.ImageProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ImageProductService {

    private final ImageProductRepository repository;

    public ImageProductService(ImageProductRepository repository) {
        this.repository = repository;
    }

    public List<ImageProduct> getAll() {
        return repository.findAll();
    }

    public ImageProduct getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public ImageProduct insert(ImageProduct imageProduct) {
        return repository.save(imageProduct);
    }

    public ImageProduct update(Long id, ImageProduct newData) {
        Optional<ImageProduct> existing = repository.findById(id);
        if (existing.isPresent()) {
            ImageProduct ip = existing.get();
            ip.setProductName(newData.getProductName());
            ip.setProductQuantity(newData.getProductQuantity());
            ip.setProductPrice(newData.getProductPrice());
            ip.setImage(newData.getImage());
            ip.setDescription(newData.getDescription());
            return repository.save(ip);
        }
        return null;
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
