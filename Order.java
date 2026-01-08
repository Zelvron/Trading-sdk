package com.bajaj.trading.model;

public class Order {
    private String orderId;
    private String symbol;
    private String orderType; // BUY or SELL
    private String orderStyle; // MARKET or LIMIT
    private int quantity;
    private double price; // required for LIMIT orders
    private String status; // NEW, PLACED, EXECUTED, CANCELLED

    public Order() {}

    public Order(String orderId, String symbol, String orderType, String orderStyle, int quantity, double price, String status) {
        this.orderId = orderId;
        this.symbol = symbol;
        this.orderType = orderType;
        this.orderStyle = orderStyle;
        this.quantity = quantity;
        this.price = price;
        this.status = status;
    }

    // Getters and Setters
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getSymbol() { return symbol; }
    public void setSymbol(String symbol) { this.symbol = symbol; }

    public String getOrderType() { return orderType; }
    public void setOrderType(String orderType) { this.orderType = orderType; }

    public String getOrderStyle() { return orderStyle; }
    public void setOrderStyle(String orderStyle) { this.orderStyle = orderStyle; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
