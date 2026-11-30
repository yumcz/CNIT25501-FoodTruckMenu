package com.chicken.foodtruck.model;
import java.io.*;
import java.nio.file.*;
import java.util.*;
/**
 * FileItemRepository.java
 * @author Andrew Ngo, Kotaro Tomas
 * Shows results of the file item repository
 */
public class FileItemRepository implements ItemRepository {

    private final InMemoryItemRepository memory =
            new InMemoryItemRepository();

    private final Path file = Paths.get("menu.csv");

    public FileItemRepository() {
        load();
    }

    @Override
    public List<Item> findAll() {
        return memory.findAll();
    }

    @Override
    public Item findById(int id) {
        return memory.findById(id);
    }

    @Override
    public Item save(Item item) {
        Item saved = memory.save(item);
        saveToFile();
        return saved;
    }

    @Override
    public void deleteById(int id) {
        memory.deleteById(id);
        saveToFile();
    }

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

    private String encode(String value) {
        return Base64.getEncoder().encodeToString(
                value.getBytes(java.nio.charset.StandardCharsets.UTF_8)
        );
    }

    private String decode(String value) {
        return new String(
                Base64.getDecoder().decode(value),
                java.nio.charset.StandardCharsets.UTF_8
        );
    }
}
