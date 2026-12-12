package com.chicken.foodtruck;
import com.chicken.foodtruck.model.ItemRepository;
import com.chicken.foodtruck.model.PersistentItemRepository;
import com.chicken.foodtruck.view.ItemView;
import com.chicken.foodtruck.view.ItemController;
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
                    new PersistentItemRepository();
            // Creates the GUI
            ItemView view = new ItemView();
            // Creates the controller for repository and view
            new ItemController(repository, view);
            // Makes the GUI visible
            view.setVisible(true);
        });

        System.out.println(System.getProperty("user.name"));
        System.out.println(java.time.LocalDateTime.now());
    }
}