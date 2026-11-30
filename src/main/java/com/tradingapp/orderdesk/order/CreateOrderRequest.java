package com.tradingapp.orderdesk.order;

import java.math.BigDecimal;

public record CreateOrderRequest(String symbol, Side side, int quantity,
                                 BigDecimal price, String trader) {
}