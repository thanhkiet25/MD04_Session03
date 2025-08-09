package com.entity;

public class Product {
    int id;
    String name;
    String descriptions;
    String image;
    public Product(){}

    public Product(int id, String name, String descriptions, String image) {
        this.id = id;
        this.name = name;
        this.descriptions = descriptions;
        this.image = image;
    }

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

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getDescriptions() {
        return descriptions;
    }

    public void setDescriptions(String descriptions) {
        this.descriptions = descriptions;
    }
}
