package org.cts.patternmatchingtodo;

public class ElectronicsProduct extends Product{

    private String name;
    private double price;
    private String brand;
    private String model;

    public ElectronicsProduct(String name, double price, String brand, String model) {
        this.name = name;
        this.price = price;
        this.brand = brand;
        this.model = model;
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

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    @Override
    double getPrice() {
        return price;
    }

    @Override
    String getCategory() {
        return "Electronics";
    }

    @Override
    public String toString() {
        return "ElectronicsProduct{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                '}';
    }
}
