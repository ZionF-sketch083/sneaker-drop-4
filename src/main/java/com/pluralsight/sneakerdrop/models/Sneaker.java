package com.pluralsight.sneakerdrop.models;

import jakarta.persistence.Entity;

import java.math.BigDecimal;

@Entity
public class Sneaker {

    private int sneakerId;
    private String brand;
    private String model;
    private BigDecimal price;

    public Sneaker(int sneakerId, String brand, String model, BigDecimal price) {
        this.sneakerId = sneakerId;
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    public Sneaker() {
    }

    public int getSneakerId() {
        return sneakerId;
    }

    public void setSneakerId(int sneakerId) {
        this.sneakerId = sneakerId;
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

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
