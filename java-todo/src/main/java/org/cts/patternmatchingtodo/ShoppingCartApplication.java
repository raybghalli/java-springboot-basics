package org.cts.patternmatchingtodo;

import java.util.List;

public class ShoppingCartApplication {

    public static void main(String[] args) {

        ShoppingCart sCart = new ShoppingCart();

        List<Product> productList = sCart.addProducts();
        System.out.println(productList);

        double totalPrice = sCart.calculateTotalPrice(productList);
        System.out.println(totalPrice);

        System.out.println(sCart.checkAvailability(new GroceryProduct("Oil",100, "2025-09-10")));
        System.out.println(sCart.checkAvailability(new GroceryProduct("Oil",100, "2025-07-10")));

    }
}
