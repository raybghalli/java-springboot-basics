package com.cts.portfolioservice.Repository;

import com.cts.portfolioservice.model.Portfolio;
import com.cts.portfolioservice.model.Stock;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PortfolioRepository extends MongoRepository<Portfolio, Long> {
    Portfolio findByUsername(String username);
}
