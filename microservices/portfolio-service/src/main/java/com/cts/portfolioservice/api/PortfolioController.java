package com.cts.portfolioservice.api;

import com.cts.portfolioservice.model.Portfolio;
import com.cts.portfolioservice.model.Stock;
import com.cts.portfolioservice.service.PortfolioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vi/portfolio")
public class PortfolioController {

    private PortfolioService portfolioService;

    public PortfolioController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    // api to fetch the portfolio details
    @GetMapping
    public List<Portfolio> getAllPortfolio() {
        return portfolioService.getAllPortfolio();
    }

    // api to fetch individual stocks in the portfolio
    @GetMapping("/stocks")
    public List<Stock> fetchStocksByUsername(@RequestParam String username) {
        return portfolioService.fetchStocksByUsername(username);
    }

    @PostMapping
    public Portfolio savePortfolio(@RequestBody Portfolio portfolio) {
        return portfolioService.savePortfolio(portfolio);
    }

}
