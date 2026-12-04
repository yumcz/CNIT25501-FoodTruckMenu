package com.chicken.foodtruck.model;
/**
 * Item.java
 * @author Andrew Ngo, Kotaro Tomas
 * Shows results of items
 */

public class Item {
    // Stores the following information for each menu item
    private int id;
    private String name;
    private String description;
    private double price;
    private boolean vegetarian;
    // Constructor that initializes a menu item
    public Item(int id, String name, String description, double price, boolean vegetarian) {
        setId(id);
        setName(name);
        setDescription(description);
        setPrice(price);
        setVegetarian(vegetarian);
    }
    // Returns an item's ID
    public int getId() {
        return id;
    }
    // Sets an item's ID
    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("Error. Invalid ID.");
        }
        this.id = id;
    }
    // Returns an item's name
    public String getName() {
        return name;
    }
    // Sets an item's name
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Error. Invalid name.");
        }
        this.name = name;
    }
    // Returns an item's description
    public String getDescription() {
        return description;
    }
    // Sets an item's description
    public void setDescription(String description) {
        if (description == null) {
            throw new IllegalArgumentException("Error. Invalid description.");
        }
        this.description = description;
    }
    // Returns an item's price
    public double getPrice() {
        return price;
    }
    // Sets an item's price
    public void setPrice(double price) {
        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException("Error. Invalid price.");
        }
        this.price = price;
    }
    // Returns whether an item is vegetarian
    public boolean isVegetarian() {
        return vegetarian;
    }
    // Sets whether an item is vegetarian
    public void setVegetarian(boolean vegetarian) {
        this.vegetarian = vegetarian;
    }
    // Overrides the default toString method
    @Override
    public String toString() {
        return "ID: " + id
                + " | Name: " + name
                + " | Description: " + description
                + " | Price: $" + String.format("%.2f", price)
                + " | Vegetarian: " + vegetarian;
    }

    public static void main(String[] args) {
        System.out.println(System.getProperty("user.name"));
        System.out.println(java.time.LocalDateTime.now());
    }
}