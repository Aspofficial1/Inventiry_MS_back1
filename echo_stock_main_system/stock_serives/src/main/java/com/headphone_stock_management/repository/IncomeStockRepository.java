package com.headphone_stock_management.repository;

import com.headphone_stock_management.model.IncomeStock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IncomeStockRepository extends JpaRepository<IncomeStock, Long> {

}
