package com.cts.portfolioservice.service;

import com.cts.portfolioservice.Repository.PortfolioRepository;
import com.cts.portfolioservice.model.Portfolio;
import com.cts.portfolioservice.model.Stock;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PortfolioService {

    private PortfolioRepository portfolioRepo;

    public PortfolioService(PortfolioRepository portfolioRepo) {
        this.portfolioRepo = portfolioRepo;
    }

    public List<Portfolio> getAllPortfolio() {
        return portfolioRepo.findAll();
    }

    public List<Stock> fetchStocksByUsername(String portfolioName) {
        return  portfolioRepo.findByUsername(portfolioName).getStocks();
    }

    public Portfolio savePortfolio(Portfolio portfolio) {
        return portfolioRepo.save(portfolio);
    }
}
