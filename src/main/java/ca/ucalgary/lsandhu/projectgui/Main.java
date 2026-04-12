package ca.ucalgary.lsandhu.projectgui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.List;

/**
 * The main entry point for the JavaFX application.
 * <p>
 * @Authors: Lekha Sandhu, Sahaj Kaur, Ambar Khan
 * @Date: 11 April 2026
 * @Tutorial: T08
 *
 */
public class Main extends Application{

    /**
     * The start method is called automatically when the application launches.
     * It sets up the main stage and the scene
     * @param stage The primary window for this application.
     */
    @Override
    public void start(Stage stage) throws IOException {

        // Tell Java where to find the layout file
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("hello-view.fxml"));

        // Create the screen area and set the window size
        Scene scene = new Scene(fxmlLoader.load(), 1000, 700);

        // Get the controller so we can tell it to do things
        HelloController controller = fxmlLoader.getController();

        // Check if the user typed a filename in the arguments
        List<String> args = getParameters().getRaw();
        if (!args.isEmpty()) {
            String fileName = args.get(0);
            try {

                // Try to load the data from the CSV file
                FileHandler.loadFromCSV(controller.getJournal(), fileName);
                controller.setStatusBarText("Loaded from file: " + fileName);
            } catch (Exception e) {

                // Show an error message if the file is missing
                controller.setStatusBarText("Could not load file: " + fileName);
            }
        }

        // Title the window and show it
        stage.setTitle("Mood Journal");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * The first method Java looks for when you hit 'Run'.
     */
    public static void main(String[] args) {
        // Starts the program and passes along any arguments
        launch(args);
    }
}