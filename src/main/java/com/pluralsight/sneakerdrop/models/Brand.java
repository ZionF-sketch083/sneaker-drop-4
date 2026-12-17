package com.pluralsight.sneakerdrop.models;

public class Brand {

    private int brandId;
    private String name;
    private Headquarters headquarters;

    public Brand(int brandId, String name, Headquarters headquarters) {
        this.brandId = brandId;
        this.name = name;
        this.headquarters = headquarters;
    }

    public Brand() {
    }

    public int getBrandId() {
        return brandId;
    }

    public void setBrandId(int brandId) {
        this.brandId = brandId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Headquarters getHeadquarters() {
        return headquarters;
    }

    public void setHeadquarters(Headquarters headquarters) {
        this.headquarters = headquarters;
    }
}
