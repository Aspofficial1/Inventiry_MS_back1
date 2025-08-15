package com.headphone_stock_management.service;

import com.headphone_stock_management.model.Product;
import com.headphone_stock_management.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product getProduct(Long id) {
        Optional<Product> product = repository.findById(id);
        return product.orElse(null);
    }

    public Product addProduct(Product product) {
        return repository.save(product);
    }

    public Product updateProduct(Long id, Product newProduct) {
        Optional<Product> existing = repository.findById(id);
        if (existing.isPresent()) {
            Product p = existing.get();
            p.setBrand(newProduct.getBrand());
            p.setModel(newProduct.getModel());
            p.setCategory(newProduct.getCategory());
            p.setQuantity(newProduct.getQuantity());
            p.setPrice(newProduct.getPrice());
            p.setReorderLevel(newProduct.getReorderLevel());
            return repository.save(p);
        }
        return null;
    }

    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }

    public List<Product> getLowStockProducts(int threshold) {
        return repository.findByQuantityLessThanEqual(threshold);
    }
}
