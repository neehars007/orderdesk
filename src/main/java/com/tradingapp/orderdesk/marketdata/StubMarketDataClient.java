package com.tradingapp.orderdesk.marketdata;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;

@Component
public class StubMarketDataClient implements MarketDataClient {

    private static final Map<String, BigDecimal> PRICES = Map.of(
            "AAPL", new BigDecimal("190.00"),
            "MSFT", new BigDecimal("410.00"),
            "GOOG", new BigDecimal("172.50"),
            "TSLA", new BigDecimal("245.00"));

    @Override
    public BigDecimal lastPrice(String symbol) {
        return PRICES.get(symbol);
    }
}