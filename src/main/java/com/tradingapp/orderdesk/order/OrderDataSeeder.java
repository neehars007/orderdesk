package com.tradingapp.orderdesk.order;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class OrderDataSeeder implements CommandLineRunner {

    private final OrderStore store;

    public OrderDataSeeder(OrderStore store) {
        this.store = store;
    }

    @Override
    public void run(String... args) {
        if (store.count() == 0) {
            OrderSamples.orders().forEach(o ->
                    store.save(o.symbol(), o.side(), o.quantity(), o.price(), o.trader()));
        }
    }
}
