package com.cts.stockservice.repository;

import com.cts.stockservice.model.Stock;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StockRepository extends MongoRepository<Stock, Long> {
    public Stock findByName(String name);
}
