package com.bajaj.trading.model;

public class Trade {
    private String tradeId;
    private String orderId;
    private String symbol;
    private String orderType; // Added orderType
    private int quantity;
    private double price;

    // No-arg constructor
    public Trade() {}

    // Full constructor
    public Trade(String tradeId, String orderId, String symbol, String orderType, int quantity, double price) {
        this.tradeId = tradeId;
        this.orderId = orderId;
        this.symbol = symbol;
        this.orderType = orderType;
        this.quantity = quantity;
        this.price = price;
    }

    // Convenience constructor with default orderType ("BUY")
    public Trade(String tradeId, String orderId, String symbol, int quantity, double price) {
        this.tradeId = tradeId;
        this.orderId = orderId;
        this.symbol = symbol;
        this.orderType = "BUY"; // default
        this.quantity = quantity;
        this.price = price;
    }

    // Getters and Setters
    public String getTradeId() { return tradeId; }
    public void setTradeId(String tradeId) { this.tradeId = tradeId; }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getSymbol() { return symbol; }
    public void setSymbol(String symbol) { this.symbol = symbol; }

    public String getOrderType() { return orderType; }
    public void setOrderType(String orderType) { this.orderType = orderType; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
