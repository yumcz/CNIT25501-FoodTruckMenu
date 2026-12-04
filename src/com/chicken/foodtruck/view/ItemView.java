package com.chicken.foodtruck.view;
import com.chicken.foodtruck.model.Item;
import javax.swing.*;
import java.awt.*;
import java.util.List;
/**
 * View.java
 * @author Andrew Ngo, Kotaro Tomas
 * Shows results of view
 */
public class ItemView extends JFrame {
    // Creates a table model
    private final ItemTableModel tableModel = new ItemTableModel();
    // Creates a table
    private final JTable table = new JTable(tableModel);
    // Creates text fields
    private final JTextField nameField = new JTextField(20);
    private final JTextField descriptionField = new JTextField(20);
    private final JTextField priceField = new JTextField(20);
    // Creates a checkbox
    private final JCheckBox vegetarianBox = new JCheckBox("Vegetarian");
    // Creates buttons
    private final JButton addButton = new JButton("Add");
    private final JButton updateButton = new JButton("Update");
    private final JButton deleteButton = new JButton("Delete");
    private final JButton clearButton = new JButton("Clear");
    // Constructor that sets the GUI
    public ItemView() {
        // Sets the title and dimensions
        setTitle("Food Truck Menu Tool");
        setSize(850, 550);
        // Closes the application
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Centers the application
        setLocationRelativeTo(null);
        // Sets the main layout
        setLayout(new BorderLayout(10, 10));
        // Creates a centered title label
        JLabel title = new JLabel("Food Truck Menu Tool", SwingConstants.CENTER);
        // Sets the title's font, style, and size
        title.setFont(new Font("Arial", Font.BOLD, 22));
        // Adds the title
        add(title, BorderLayout.NORTH);
        // Allows one table row to be selected at a time
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        // Allows the table to fill the viewport height
        table.setFillsViewportHeight(true);
        // Adds the table in a scroll pane
        add(new JScrollPane(table), BorderLayout.CENTER);
        // Creates a form
        JPanel form = new JPanel(new GridLayout(4, 2, 8, 8));
        // Adds the following labels/input field
        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("Description:"));
        form.add(descriptionField);
        form.add(new JLabel("Price:"));
        form.add(priceField);
        form.add(new JLabel("Dietary Option:"));
        form.add(vegetarianBox);
        // Creates a panel for buttons
        JPanel buttons = new JPanel();
        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);
        // Configures a bottom panel for the form/buttons
        JPanel bottom = new JPanel(new BorderLayout(5, 5));
        bottom.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        bottom.add(form, BorderLayout.CENTER);
        bottom.add(buttons, BorderLayout.SOUTH);
        add(bottom, BorderLayout.SOUTH);
    }
    // Updates items displayed
    public void displayItems(List<Item> items) {
        tableModel.setItems(items);
    }
    // Returns the table
    public JTable getTable() {
        return table;
    }
    // Returns the table model
    public ItemTableModel getTableModel() {
        return tableModel;
    }
    // Returns the text in name field
    public String getItemName() {
        return nameField.getText();
    }
    // Returns text in description field
    public String getDescriptionText() {
        return descriptionField.getText();
    }
    // Returns the text in price field
    public String getPriceText() {
        return priceField.getText();
    }
    // Returns whether vegetarian is selected
    public boolean isVegetarianSelected() {
        return vegetarianBox.isSelected();
    }
    // Returns the following buttons
    public JButton getAddButton() {
        return addButton;
    }
    public JButton getUpdateButton() {
        return updateButton;
    }
    public JButton getDeleteButton() {
        return deleteButton;
    }
    public JButton getClearButton() {
        return clearButton;
    }
    // Displays a selected item's information
    public void showItem(Item item) {
        nameField.setText(item.getName());
        descriptionField.setText(item.getDescription());
        priceField.setText(String.valueOf(item.getPrice()));
        vegetarianBox.setSelected(item.isVegetarian());
    }
    // Clears a selected item's information
    public void clearFields() {
        nameField.setText("");
        descriptionField.setText("");
        priceField.setText("");
        vegetarianBox.setSelected(false);
        table.clearSelection();
    }
    // Displays an error message
    public void showError(String message) {
        JOptionPane.showMessageDialog(
                this, message, "Error", JOptionPane.ERROR_MESSAGE
        );
    }

    public static void main(String[] args) {
        System.out.println(System.getProperty("user.name"));
        System.out.println(java.time.LocalDateTime.now());
    }
}