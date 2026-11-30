package com.chicken.foodtruck.view;
import com.chicken.foodtruck.model.Item;
import com.chicken.foodtruck.model.ItemRepository;

/**
 * Controller.java
 * @author Andrew Ngo, Kotaro Tomas
 * Shows results of the controller
 */
public class Controller {

    private final ItemRepository repository;
    private final View view;

    public Controller(ItemRepository repository, View view) {
        this.repository = repository;
        this.view = view;

        view.getAddButton().addActionListener(e -> addItem());
        view.getUpdateButton().addActionListener(e -> updateItem());
        view.getDeleteButton().addActionListener(e -> deleteItem());
        view.getClearButton().addActionListener(e -> view.clearFields());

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

    private void refreshTable() {
        view.displayItems(repository.findAll());
    }
}