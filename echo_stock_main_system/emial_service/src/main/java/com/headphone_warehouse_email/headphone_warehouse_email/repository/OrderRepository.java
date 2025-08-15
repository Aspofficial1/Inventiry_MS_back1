package com.headphone_warehouse_email.headphone_warehouse_email.repository;

import com.headphone_warehouse_email.headphone_warehouse_email.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {
}
