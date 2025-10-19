package com.cts.productapp.dto;

import lombok.Data;


public class ProductDTO {
    private int id;
    private String name;
    private String description;
    private double price;
    private SupplierDTO supplier;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public SupplierDTO getSupplierDTO() {
        return supplier;
    }

    public void setSupplierDTO(SupplierDTO supplierDTO) {
        this.supplier = supplierDTO;
    }
}
