package com.chicken.foodtruck.model;
import java.util.List;
/**
 * ItemRepository.java
 * @author Andrew Ngo, Kotaro Tomas
 * Shows results of the item repository
 */

public interface ItemRepository {
    // Defines the method for returning all stored items
    List<Item> findAll();
    // Defines the method for finding an item via ID
    Item findById(int id);
    // Defines the method for adding/updating an item
    Item save(Item item);
    // Defines the method for deleting an item
    void deleteById(int id);

    public static void main(String[] args) {
        System.out.println(System.getProperty("user.name"));
        System.out.println(java.time.LocalDateTime.now());
    }
}
