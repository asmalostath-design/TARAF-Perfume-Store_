package com.example.taraf;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "perfumes")
public class Perfume {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String name;
    private double price;
    private String size;
    private String category;
    private String description;
    private String image;

    // Constructor
    public Perfume(String name,
                   double price,
                   String size,
                   String category,
                   String description,
                   String image) {

        this.name = name;
        this.price = price;
        this.size = size;
        this.category = category;
        this.description = description;
        this.image = image;
    }

    // ID
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Price
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Size
    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    // Category
    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    // Description
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Image
    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}