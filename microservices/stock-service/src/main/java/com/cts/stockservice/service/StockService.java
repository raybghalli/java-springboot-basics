package com.cts.stockservice.service;

import com.cts.stockservice.model.Stock;
import com.cts.stockservice.repository.StockRepository;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
public class StockService {

    private StockRepository stockRepository;

    public StockService(StockRepository stockRepository) {
        this.stockRepository=stockRepository;
    }
    public Stock addStock(Stock stock) {
        return stockRepository.save(stock);
    }

    public Stock updateStock(long id, Stock stock) {

        Stock stockToUpdate = stockRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Stock not found")); //Implement exception later

        if(stock.getPrice() >0){
            stockToUpdate.setPrice(stock.getPrice());
        }

        return stockRepository.save(stockToUpdate);
    }

    public Stock fetchStockByName(String name) {
        return stockRepository.findByName(name);
    }
}
