package com.cts.stockservice.api;

import com.cts.stockservice.model.Stock;
import com.cts.stockservice.service.StockService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stocks")
public class SocksController {

    private StockService stockService;

    public SocksController(StockService stockService) {
        this.stockService = stockService;
    }

    // api to fetch individual stocks by name
    @GetMapping
    public Stock fetchStockByName(@RequestParam String name) {
        return stockService.fetchStockByName(name);
    }

    // update stock price
    @PatchMapping("/{id}")
    public Stock updateStock(@PathVariable long id, @RequestBody Stock stock) {
        return stockService.updateStock(id, stock);
    }

    // add new stock
    @PostMapping
    public Stock addStock(@RequestBody Stock stock) {
        return stockService.addStock(stock);
    }

}
