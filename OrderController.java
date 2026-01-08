package com.bajaj.trading.controller;

import com.bajaj.trading.model.Order;
import com.bajaj.trading.model.Trade;
import com.bajaj.trading.service.OrderService;
import com.bajaj.trading.service.TradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService orderService;
    private final TradeService tradeService;

    @Autowired
    public OrderController(OrderService orderService, TradeService tradeService) {
        this.orderService = orderService;
        this.tradeService = tradeService;
    }

    // Place a new order
    @PostMapping
    public Order placeOrder(@RequestBody Order order) {
        // Save order using OrderService
        Order placedOrder = orderService.placeOrder(order);

        // If order is executed, create a Trade and add it to TradeService
        if ("EXECUTED".equals(placedOrder.getStatus())) {
            String tradeId = UUID.randomUUID().toString(); // Generate unique trade ID

            // Use Trade convenience constructor (defaults orderType to "BUY")
            Trade trade = new Trade(
                    tradeId,
                    placedOrder.getOrderId(),
                    placedOrder.getSymbol(),
                    placedOrder.getQuantity(),
                    placedOrder.getPrice()
            );

            tradeService.addTrade(trade);
        }

        return placedOrder;
    }

    // Get order by ID
    @GetMapping("/{orderId}")
    public Optional<Order> getOrderStatus(@PathVariable String orderId) {
        return orderService.getOrderById(orderId);
    }

    // Get all orders
    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }
}


