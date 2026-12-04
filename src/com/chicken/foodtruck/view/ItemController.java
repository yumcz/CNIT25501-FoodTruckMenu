package com.chicken.foodtruck.view;
import com.chicken.foodtruck.model.Item;
import com.chicken.foodtruck.model.ItemRepository;

/**
 * Controller.java
 * @author Andrew Ngo, Kotaro Tomas
 * Shows results of the controller
 */
public class ItemController {
    // Stores the repository managing items
    private final ItemRepository repository;
    // Stores the view managing GUI
    private final ItemView view;
    // Constructor that connects repository/view
    public ItemController(ItemRepository repository, ItemView view) {
        // Assigns repository/view to controller
        this.repository = repository;
        this.view = view;
        // Attaches action listeners for clicked buttons
        view.getAddButton().addActionListener(e -> addItem());
        view.getUpdateButton().addActionListener(e -> updateItem());
        view.getDeleteButton().addActionListener(e -> deleteItem());
        view.getClearButton().addActionListener(e -> view.clearFields());
        // Attaches selection listener for changed actions
        view.getTable().getSelectionModel()
                .addListSelectionListener(e -> {
                    if (!e.getValueIsAdjusting()) {
                        int row = view.getTable().getSelectedRow();

                        if (row >= 0) {
                            int modelRow = view.getTable()
                                    .convertRowIndexToModel(row);

                            Item item = view.getTableModel()
                                    .getItemAt(modelRow);

                            view.showItem(item);
                        }
                    }
                });

        refreshTable();
    }
    // Reads information from input field to create item
    private Item readForm(int id) {
        double price;

        try {
            price = Double.parseDouble(view.getPriceText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid price.");
        }
        return new Item(
                id,
                view.getItemName(),
                view.getDescriptionText(),
                price,
                view.isVegetarianSelected()
        );
    }
    // Adds a new item
    private void addItem() {
        try {
            Item item = readForm(0);
            repository.save(item);
            refreshTable();
            view.clearFields();
        } catch (IllegalArgumentException e) {
            view.showError(e.getMessage());
        }
    }
    // Updates an item
    private void updateItem() {
        int row = view.getTable().getSelectedRow();

        if (row < 0) {
            view.showError("Select an item to update.");
            return;
        }

        int modelRow = view.getTable().convertRowIndexToModel(row);
        int id = view.getTableModel().getItemAt(modelRow).getId();

        try {
            Item updated = readForm(id);
            repository.save(updated);
            refreshTable();
            view.clearFields();
        } catch (IllegalArgumentException e) {
            view.showError(e.getMessage());
        }
    }
    // Deletes an item
    private void deleteItem() {
        int row = view.getTable().getSelectedRow();

        if (row < 0) {
            view.showError("Select an item to delete.");
            return;
        }

        int modelRow = view.getTable().convertRowIndexToModel(row);
        int id = view.getTableModel().getItemAt(modelRow).getId();

        repository.deleteById(id);
        refreshTable();
        view.clearFields();
    }
    // Refreshes the table
    private void refreshTable() {
        view.displayItems(repository.findAll());
    }

    public static void main(String[] args) {
        System.out.println(System.getProperty("user.name"));
        System.out.println(java.time.LocalDateTime.now());
    }
}