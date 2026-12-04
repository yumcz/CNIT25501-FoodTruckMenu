package com.chicken.foodtruck;
import com.chicken.foodtruck.model.ItemRepository;
import com.chicken.foodtruck.model.InMemoryItemRepository;
import com.chicken.foodtruck.model.FileItemRepository;
import com.chicken.foodtruck.view.View;
import com.chicken.foodtruck.view.Controller;
import javax.swing.SwingUtilities;
/**
 * Main.java
 * @author Andrew Ngo, Kotaro Tomas
 * Shows results of main
 */
public class Main {

    public static void main(String[] args) {
        // Runs the GUI via EDT
        SwingUtilities.invokeLater(() -> {
            // Creates a file-based repository to store items
            ItemRepository repository =
                    new FileItemRepository();
            // Creates the GUI
            View view = new View();
            // Creates the controller for repository and view
            new Controller(repository, view);
            // Makes the GUI visible
            view.setVisible(true);
        });

        System.out.println(System.getProperty("user.name"));
        System.out.println(java.time.LocalDateTime.now());
    }
}