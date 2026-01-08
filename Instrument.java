package com.bajaj.trading.model;

public class Instrument {
    private String symbol;
    private String exchange;
    private String instrumentType;
    private double lastTradedPrice;

    public Instrument() {}

    public Instrument(String symbol, String exchange, String instrumentType, double lastTradedPrice) {
        this.symbol = symbol;
        this.exchange = exchange;
        this.instrumentType = instrumentType;
        this.lastTradedPrice = lastTradedPrice;
    }

    // Getters and Setters
    public String getSymbol() { return symbol; }
    public void setSymbol(String symbol) { this.symbol = symbol; }

    public String getExchange() { return exchange; }
    public void setExchange(String exchange) { this.exchange = exchange; }

    public String getInstrumentType() { return instrumentType; }
    public void setInstrumentType(String instrumentType) { this.instrumentType = instrumentType; }

    public double getLastTradedPrice() { return lastTradedPrice; }
    public void setLastTradedPrice(double lastTradedPrice) { this.lastTradedPrice = lastTradedPrice; }
}

