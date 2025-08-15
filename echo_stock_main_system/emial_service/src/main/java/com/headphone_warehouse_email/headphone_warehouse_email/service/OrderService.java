package com.headphone_warehouse_email.headphone_warehouse_email.service;

import com.headphone_warehouse_email.headphone_warehouse_email.model.Order;
import java.util.List;

public interface OrderService {
    Order saveOrder(Order order);
    Order updateOrder(Order order);
    void deleteOrder(int id);
    Order getOrderById(int id);
    List<Order> getAllOrders();
}
