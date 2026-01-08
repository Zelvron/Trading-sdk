package com.bajaj.trading.service;

import com.bajaj.trading.model.Portfolio;
import com.bajaj.trading.model.Trade;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PortfolioService {

    private final TradeService tradeService;

    // Constructor injection
    public PortfolioService(TradeService tradeService) {
        this.tradeService = tradeService;
    }

    // Generate portfolio based on executed trades
    public List<Portfolio> getPortfolio() {
        List<Trade> trades = tradeService.getAllTrades(); // fetch all executed trades
        Map<String, Portfolio> portfolioMap = new HashMap<>();

        for (Trade trade : trades) {
            portfolioMap.compute(trade.getSymbol(), (symbol, existing) -> {
                if (existing == null) {
                    Portfolio p = new Portfolio();
                    p.setSymbol(symbol);
                    p.setQuantity(trade.getQuantity());
                    p.setAveragePrice(trade.getPrice());
                    p.setCurrentValue(trade.getQuantity() * trade.getPrice());
                    return p;
                } else {
                    int newQty = existing.getQuantity() + trade.getQuantity();
                    double newAvgPrice = ((existing.getAveragePrice() * existing.getQuantity()) +
                            (trade.getPrice() * trade.getQuantity())) / newQty;
                    existing.setQuantity(newQty);
                    existing.setAveragePrice(newAvgPrice);
                    existing.setCurrentValue(newQty * newAvgPrice);
                    return existing;
                }
            });
        }

        return new ArrayList<>(portfolioMap.values());
    }
}

