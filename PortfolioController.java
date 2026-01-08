package com.bajaj.trading.controller;

import com.bajaj.trading.model.Portfolio;
import com.bajaj.trading.service.PortfolioService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/portfolio") // Correct import and usage
public class PortfolioController {

    private final PortfolioService portfolioService;

    // Constructor injection
    public PortfolioController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    @GetMapping
    public List<Portfolio> getPortfolio() {
        return portfolioService.getPortfolio();
    }
}



