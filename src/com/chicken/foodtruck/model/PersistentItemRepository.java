package com.chicken.foodtruck.model;
import java.io.*;
import java.nio.file.*;
import java.util.*;
/**
 * PersistentItemRepository.java
 * @author Andrew Ngo, Kotaro Tomas
 * Shows results of the persistent item repository
 */
public class PersistentItemRepository implements ItemRepository {
    // Creates an in-memory repository for managing items while running the program
    private final InMemoryItemRepository memory =
            new InMemoryItemRepository();
    // Specifies the file to permenantly store items
    private final Path file = Paths.get("menu.csv");
    // Constructor that loads saved items
    public PersistentItemRepository() {
        load();
    }
    // Overrides items stored
    @Override
    public List<Item> findAll() {
        return memory.findAll();
    }
    // Overrides items via ID
    @Override
    public Item findById(int id) {
        return memory.findById(id);
    }
    // Overrides existing items added/updated
    @Override
    public Item save(Item item) {
        Item saved = memory.save(item);
        saveToFile();
        return saved;
    }
    // Overrides existing items deleted
    @Override
    public void deleteById(int id) {
        memory.deleteById(id);
        saveToFile();
    }
    // Writes all items to the CSV file
    private void saveToFile() {
        try (BufferedWriter writer =
                     Files.newBufferedWriter(file)) {

            for (Item item : memory.findAll()) {
                writer.write(
                        item.getId() + "," +
                                encode(item.getName()) + "," +
                                encode(item.getDescription()) + "," +
                                item.getPrice() + "," +
                                item.isVegetarian()
                );
                writer.newLine();
            }

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Unable to save menu data.", e);
        }
    }
    // Loads saved items from the CSV file
    private void load() {
        if (!Files.exists(file)) {
            return;
        }

        try (BufferedReader reader =
                     Files.newBufferedReader(file)) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", -1);

                if (parts.length != 5) {
                    throw new IOException("Invalid menu data.");
                }

                int id = Integer.parseInt(parts[0]);
                String name = decode(parts[1]);
                String description = decode(parts[2]);
                double price = Double.parseDouble(parts[3]);
                boolean vegetarian =
                        Boolean.parseBoolean(parts[4]);

                memory.loadItem(new Item(
                        id, name, description, price, vegetarian
                ));
            }

        } catch (IOException | IllegalArgumentException e) {
            throw new IllegalStateException(
                    "Unable to load menu data.", e);
        }
    }
    // Converts a regular string to a Base64 string
    private String encode(String value) {
        return Base64.getEncoder().encodeToString(
                value.getBytes(java.nio.charset.StandardCharsets.UTF_8)
        );
    }
    // Converts a Base 64 string to a regular string
    private String decode(String value) {
        return new String(
                Base64.getDecoder().decode(value),
                java.nio.charset.StandardCharsets.UTF_8
        );
    }
    public static void main(String[] args) {
        System.out.println(System.getProperty("user.name"));
        System.out.println(java.time.LocalDateTime.now());
    }
}
