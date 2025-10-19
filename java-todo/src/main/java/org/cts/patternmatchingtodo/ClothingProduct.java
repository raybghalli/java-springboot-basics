package org.cts.patternmatchingtodo;

public class ClothingProduct extends Product{

    private String name;
    private double price;
    private String size;

    private String color;

    public ClothingProduct(String name, double price, String size, String color) {
        this.name = name;
        this.price = price;
        this.size = size;
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    @Override
    double getPrice() {
        return price;
    }

    @Override
    String getCategory() {
        return "Clothing";
    }

    @Override
    public String toString() {
        return "ClothingProduct{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", size='" + size + '\'' +
                ", color='" + color + '\'' +
                '}';
    }
}
