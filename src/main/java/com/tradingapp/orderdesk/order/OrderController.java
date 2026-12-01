package com.tradingapp.orderdesk.order;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderStore store;
    private final OrderAnalytics analytics;
    private final PriceCheckService priceCheck;

    public OrderController(OrderStore store, OrderAnalytics analytics,
                           PriceCheckService priceCheck) {
        this.store = store;
        this.analytics = analytics;
        this.priceCheck = priceCheck;
    }

    @GetMapping
    public List<Order> all(@RequestParam(required = false) String symbol) {
        if (symbol == null) {
            return store.findAll();
        }
        return store.findBySymbol(symbol.trim());
    }

    @GetMapping("/buys")
    public List<Order> buys() {
        return analytics.buys(store.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> byId(@PathVariable long id) {
        return store.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Order> create(@RequestBody CreateOrderRequest req, Principal principal) {
        String trader = principal.getName();
        Order candidate = new Order(0, req.symbol(), req.side(), req.quantity(),
                req.price(), trader);

        if (!priceCheck.isPriceReasonable(candidate)) {
            throw new OrderRejectedException("Price " + req.price()
                    + " is more than 5% away from market for " + req.symbol());
        }

        Order saved = store.save(req.symbol(), req.side(), req.quantity(),
                req.price(), trader);
        return ResponseEntity.created(URI.create("/api/orders/" + saved.id())).body(saved);
    }

    @GetMapping("/stats")
    public OrderStats stats() {
        List<Order> orders = store.findAll();
        return new OrderStats(
                orders.size(),
                analytics.totalNotional(orders),
                analytics.quantityBySymbol(orders),
                analytics.largestOrder(orders).map(Order::id).orElse(null));
    }
}