package com.chicken.foodtruck.view;
import com.chicken.foodtruck.model.Item;
import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;
/**
 * ItemTableModel.java
 * @author Andrew Ngo, Kotaro Tomas
 * Shows results of the table model
 */
public class ItemTableModel extends AbstractTableModel {
    // Defines the following five table column names
    private final String[] columns = {
            "ID", "Name", "Description", "Price", "Vegetarian"
    };
    // Creates a list to store all items
    private List<Item> items = new ArrayList<>();
    // Updates a list of all stored items
    public void setItems(List<Item> items) {
        this.items = new ArrayList<>(items);
        fireTableDataChanged();
    }
    // Returns an item in a specific row
    public Item getItemAt(int row) {
        return items.get(row);
    }
    // Overrides the total number of rows
    @Override
    public int getRowCount() {
        return items.size();
    }
    // Overrides the total number of columns
    @Override
    public int getColumnCount() {
        return columns.length;
    }
    // Overrides the column names
    @Override
    public String getColumnName(int column) {
        return columns[column];
    }
    // Overrides the data type for columns
    @Override
    public Class<?> getColumnClass(int column) {
        switch (column) {
            case 0:
                return Integer.class;
            case 3:
                return String.class;
            case 4:
                return Boolean.class;
            default:
                return String.class;
        }
    }
    // Overrides a value for specific row and column
    @Override
    public Object getValueAt(int row, int column) {
        Item item = items.get(row);

        switch (column) {
            case 0:
                return item.getId();
            case 1:
                return item.getName();
            case 2:
                return item.getDescription();
            case 3:
                return String.format("%.2f", item.getPrice());
            case 4:
                return item.isVegetarian();
            default:
                return null;
        }
    }

    public static void main(String[] args) {
        System.out.println(System.getProperty("user.name"));
        System.out.println(java.time.LocalDateTime.now());
    }
}