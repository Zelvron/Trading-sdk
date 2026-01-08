package com.bajaj.trading.service;

import com.bajaj.trading.model.Trade;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TradeService {

    private final List<Trade> trades = new ArrayList<>();

    // Add a Trade object directly
    public void addTrade(Trade trade) {
        trades.add(trade);
    }

    // Overloaded method using tradeId, orderId, symbol, quantity, price
    public void addTrade(String tradeId, String orderId, String symbol, int quantity, double price) {
        // Uses the new convenience constructor with default orderType ("BUY")
        Trade trade = new Trade(tradeId, orderId, symbol, quantity, price);
        trades.add(trade);
    }

    public List<Trade> getAllTrades() {
        return trades;
    }
}

