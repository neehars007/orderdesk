package com.tradingapp.orderdesk.order;

import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class OrderStore {

    private final Map<Long, Order> orders = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public OrderStore() {
        OrderSamples.orders().forEach(o ->
                save(o.symbol(), o.side(), o.quantity(), o.price(), o.trader()));
    }

    public Order save(String symbol, Side side, int quantity, BigDecimal price, String trader) {
        long id = nextId.getAndIncrement();
        Order order = new Order(id, symbol, side, quantity, price, trader);
        orders.put(id, order);
        return order;
    }

    public List<Order> findAll() {
        return orders.values().stream()
                .sorted(Comparator.comparing(Order::id))
                .toList();
    }

    public Optional<Order> findById(long id) {
        return Optional.ofNullable(orders.get(id));
    }
}