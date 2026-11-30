package com.tradingapp.orderdesk.order;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {

    List<OrderEntity> findBySymbolIgnoreCaseOrderById(String symbol);
}
