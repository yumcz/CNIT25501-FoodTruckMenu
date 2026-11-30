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
public class View extends JFrame {

    private final TableModel tableModel = new TableModel();
    private final JTable table = new JTable(tableModel);

    private final JTextField nameField = new JTextField(20);
    private final JTextField descriptionField = new JTextField(20);
    private final JTextField priceField = new JTextField(20);
    private final JCheckBox vegetarianBox = new JCheckBox("Vegetarian");

    private final JButton addButton = new JButton("Add");
    private final JButton updateButton = new JButton("Update");
    private final JButton deleteButton = new JButton("Delete");
    private final JButton clearButton = new JButton("Clear");

    public View() {
        setTitle("Food Truck Menu Tool");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Food Truck Menu Tool", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setFillsViewportHeight(true);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(4, 2, 8, 8));
        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("Description:"));
        form.add(descriptionField);
        form.add(new JLabel("Price:"));
        form.add(priceField);
        form.add(new JLabel("Dietary Option:"));
        form.add(vegetarianBox);

        JPanel buttons = new JPanel();
        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);

        JPanel bottom = new JPanel(new BorderLayout(5, 5));
        bottom.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        bottom.add(form, BorderLayout.CENTER);
        bottom.add(buttons, BorderLayout.SOUTH);

        add(bottom, BorderLayout.SOUTH);
    }

    public void displayItems(List<Item> items) {
        tableModel.setItems(items);
    }

    public JTable getTable() {
        return table;
    }

    public TableModel getTableModel() {
        return tableModel;
    }

    public String getItemName() {
        return nameField.getText();
    }

    public String getDescriptionText() {
        return descriptionField.getText();
    }

    public String getPriceText() {
        return priceField.getText();
    }

    public boolean isVegetarianSelected() {
        return vegetarianBox.isSelected();
    }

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

    public void showItem(Item item) {
        nameField.setText(item.getName());
        descriptionField.setText(item.getDescription());
        priceField.setText(String.valueOf(item.getPrice()));
        vegetarianBox.setSelected(item.isVegetarian());
    }

    public void clearFields() {
        nameField.setText("");
        descriptionField.setText("");
        priceField.setText("");
        vegetarianBox.setSelected(false);
        table.clearSelection();
    }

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