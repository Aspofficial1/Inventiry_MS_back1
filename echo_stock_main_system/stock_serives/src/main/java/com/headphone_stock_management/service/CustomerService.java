package com.headphone_stock_management.service;

import com.headphone_stock_management.model.Customer;
import com.headphone_stock_management.model.Product;
import com.headphone_stock_management.repository.CustomerRepository;
import com.headphone_stock_management.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    public CustomerService(CustomerRepository customerRepository, ProductRepository productRepository) {
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Optional<Customer> getCustomerById(Long id) {
        return customerRepository.findById(id);
    }

    public Customer addCustomer(Customer customer) {
        Long productId = customer.getProductId();
        int requestedQty = customer.getQuantity();

        // Fetch product
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + productId));

        // Check stock availability
        if (product.getQuantity() < requestedQty) {
            throw new RuntimeException("Not enough stock for product: " + product.getBrand() + " " + product.getModel());
        }

        // Deduct quantity from product and save
        product.setQuantity(product.getQuantity() - requestedQty);
        productRepository.save(product);

        // Set product name in customer (brand + model)
        customer.setProductName(product.getBrand() + " " + product.getModel());

        // Save customer record
        return customerRepository.save(customer);
    }

    // update code
    public Customer updateCustomer(Long id, Customer updatedCustomer) {
        Customer existingCustomer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + id));

        // Roll back stock from old product
        Long oldProductId = existingCustomer.getProductId();
        int oldQuantity = existingCustomer.getQuantity();

        if (oldProductId != null) {
            Product oldProduct = productRepository.findById(oldProductId)
                    .orElseThrow(() -> new RuntimeException("Product not found with ID: " + oldProductId));
            oldProduct.setQuantity(oldProduct.getQuantity() + oldQuantity);
            productRepository.save(oldProduct);
        }

        // Deduct stock from new product
        Long newProductId = updatedCustomer.getProductId();
        int newQuantity = updatedCustomer.getQuantity();

        Product newProduct = productRepository.findById(newProductId)
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + newProductId));

        if (newProduct.getQuantity() < newQuantity) {
            throw new RuntimeException("Not enough stock for product: " + newProduct.getBrand() + " " + newProduct.getModel());
        }

        newProduct.setQuantity(newProduct.getQuantity() - newQuantity);
        productRepository.save(newProduct);

        // Update customer info
        existingCustomer.setName(updatedCustomer.getName());
        existingCustomer.setAddress(updatedCustomer.getAddress());
        existingCustomer.setProductId(newProductId);
        existingCustomer.setProductName(newProduct.getBrand() + " " + newProduct.getModel());
        existingCustomer.setQuantity(newQuantity);

        return customerRepository.save(existingCustomer);
    }

    public void deleteCustomer(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + id));

        // Return stock to product when deleting customer
        if (customer.getProductId() != null) {
            Product product = productRepository.findById(customer.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found with ID: " + customer.getProductId()));
            product.setQuantity(product.getQuantity() + customer.getQuantity());
            productRepository.save(product);
        }

        customerRepository.deleteById(id);
    }
}
