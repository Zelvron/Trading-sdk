package com.bajaj.trading.service;

import com.bajaj.trading.model.Order;
import com.bajaj.trading.model.Trade;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class OrderService {

    private final List<Order> orders = new ArrayList<>();
    private final TradeService tradeService;

    // Fixed market price for simulation
    private static final double DEFAULT_MARKET_PRICE = 1000.0;

    public OrderService(TradeService tradeService) {
        this.tradeService = tradeService;
    }

    public Order placeOrder(Order order) {

        // Validate order type
        if (!"BUY".equalsIgnoreCase(order.getOrderType()) &&
            !"SELL".equalsIgnoreCase(order.getOrderType())) {
            throw new IllegalArgumentException("Order type must be BUY or SELL");
        }

        // Validate order style
        if (!"MARKET".equalsIgnoreCase(order.getOrderStyle()) &&
            !"LIMIT".equalsIgnoreCase(order.getOrderStyle())) {
            throw new IllegalArgumentException("Order style must be MARKET or LIMIT");
        }

        // Validate quantity
        if (order.getQuantity() <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }

        // Validate price for LIMIT orders
        if ("LIMIT".equalsIgnoreCase(order.getOrderStyle()) && order.getPrice() <= 0) {
            throw new IllegalArgumentException("Price must be greater than 0 for LIMIT order");
        }

        // Assign orderId and initial status
        order.setOrderId(UUID.randomUUID().toString());
        order.setStatus("PLACED");
        orders.add(order);

        // Execute MARKET orders immediately
        if ("MARKET".equalsIgnoreCase(order.getOrderStyle())) {
            executeTrade(order, DEFAULT_MARKET_PRICE);
        }

        // Execute LIMIT orders if they match market conditions
        if ("LIMIT".equalsIgnoreCase(order.getOrderStyle())) {
            boolean shouldExecute = false;
            if ("BUY".equalsIgnoreCase(order.getOrderType()) && order.getPrice() >= DEFAULT_MARKET_PRICE) {
                shouldExecute = true;
            } else if ("SELL".equalsIgnoreCase(order.getOrderType()) && order.getPrice() <= DEFAULT_MARKET_PRICE) {
                shouldExecute = true;
            }

            if (shouldExecute) {
                executeTrade(order, order.getPrice());
            }
        }

        return order;
    }

    private void executeTrade(Order order, double executedPrice) {
        order.setStatus("EXECUTED");

        Trade trade = new Trade(
                UUID.randomUUID().toString(),
                order.getOrderId(),
                order.getSymbol(),
                order.getOrderType(),
                order.getQuantity(),
                executedPrice
        );

        tradeService.addTrade(trade);
    }

    public Optional<Order> getOrderById(String orderId) {
        return orders.stream()
                .filter(o -> o.getOrderId().equals(orderId))
                .findFirst();
    }

    public List<Order> getAllOrders() {
        return orders;
    }
}



