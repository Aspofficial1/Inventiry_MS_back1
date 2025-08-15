package com.headphone_warehouse_email.headphone_warehouse_email.service;

import com.headphone_warehouse_email.headphone_warehouse_email.model.Order;
import com.headphone_warehouse_email.headphone_warehouse_email.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository repository;

    @Override
    public Order saveOrder(Order order) {
        return repository.save(order);
    }

    @Override
    public Order updateOrder(Order order) {
        Optional<Order> existingOrderOpt = repository.findById(order.getId());
        if (existingOrderOpt.isPresent()) {
            Order existingOrder = existingOrderOpt.get();

            existingOrder.setProductName(order.getProductName());
            existingOrder.setQuantity(order.getQuantity());
            existingOrder.setPrice(order.getPrice());
            existingOrder.setTotal(order.getTotal());
            existingOrder.setFullName(order.getFullName());
            existingOrder.setMobileNumber(order.getMobileNumber());
            existingOrder.setDeliveryAddress(order.getDeliveryAddress());
            existingOrder.setPaymentLink(order.getPaymentLink());
            existingOrder.setDeliverySection(order.getDeliverySection()); // new field

            return repository.save(existingOrder);
        } else {
            return null; // or throw custom exception if preferred
        }
    }

    @Override
    public void deleteOrder(int id) {
        repository.deleteById(id);
    }

    @Override
    public Order getOrderById(int id) {
        Optional<Order> optional = repository.findById(id);
        return optional.orElse(null);
    }

    @Override
    public List<Order> getAllOrders() {
        return repository.findAll();
    }
}
