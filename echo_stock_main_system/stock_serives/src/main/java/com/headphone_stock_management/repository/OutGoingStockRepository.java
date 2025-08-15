package com.headphone_stock_management.repository;

import com.headphone_stock_management.model.OutGoingStock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OutGoingStockRepository extends JpaRepository<OutGoingStock, Long> {
}
