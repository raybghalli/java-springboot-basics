package org.cts.patternmatchingtodo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ShoppingCart {

    List<Product> addProducts() {

        return List.of(
                new ElectronicsProduct("Mobile", 10000, "Samsung", "Z series"),
                new ElectronicsProduct("TV", 100000, "Sony", "Bravia"),
                new ClothingProduct("Shirt", 1000, "M", "Blue"),
                new GroceryProduct("Oil",100, "2025-09-10")
        );
    }

    double calculateTotalPrice(List<Product> productList){
        double totalPrice=0;

        for(Product product : productList) {
            totalPrice = totalPrice + applyDiscount(product);
        }

        return totalPrice;
    }

    double applyDiscount(Product product){
        double finalPrice = product.getPrice();
        switch (product){
            case ElectronicsProduct e -> finalPrice=e.getPrice()*(1.00-0.10);
            case ClothingProduct c -> finalPrice=c.getPrice()*(1.00-0.30);
            case GroceryProduct g -> finalPrice=g.getPrice()*(1.00-0.20);
            default -> product.getPrice();
        }
        System.out.println(finalPrice);

        return finalPrice;
    }

    boolean checkAvailability(Product product){
        //Need to test the logic
        boolean expired = false;
        if(product instanceof GroceryProduct){

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate expDate = LocalDate.parse(((GroceryProduct) product).getExpirationDate(), formatter);
            if(expDate.isBefore(LocalDate.now())){
                expired = true;
            }

        }
        return false;
    }
}
