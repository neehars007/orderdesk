package com.tradingapp.orderdesk.order;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public class OrderStore {

    private final OrderRepository repository;

    public OrderStore(OrderRepository repository) {
        this.repository = repository;
    }

    public Order save(String symbol, Side side, int quantity, BigDecimal price, String trader) {
        return repository.save(new OrderEntity(symbol, side, quantity, price, trader)).toOrder();
    }

    public List<Order> findAll() {
        return repository.findAll(Sort.by("id")).stream()
                .map(OrderEntity::toOrder)
                .toList();
    }

    public List<Order> findBySymbol(String symbol) {
        return repository.findBySymbolIgnoreCaseOrderById(symbol).stream()
                .map(OrderEntity::toOrder)
                .toList();
    }

    public Optional<Order> findById(long id) {
        return repository.findById(id).map(OrderEntity::toOrder);
    }

    public long count() {
        return repository.count();
    }
}
