package com.tradingapp.orderdesk.order;

import java.math.BigDecimal;
import java.util.Map;

public record OrderStats(int orderCount, BigDecimal totalNotional,
                         Map<String, Integer> quantityBySymbol, Long largestOrderId) {
}