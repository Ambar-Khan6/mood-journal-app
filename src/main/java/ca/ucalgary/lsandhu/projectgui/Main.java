package ca.ucalgary.lsandhu.projectgui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.List;

public class Main extends Application{

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("hello-view.fxml"));

        Scene scene = new Scene(fxmlLoader.load(), 1000, 700);

        HelloController controller = fxmlLoader.getController();

        List<String> args = getParameters().getRaw();
        if (!args.isEmpty()) {
            String fileName = args.get(0);
            try {
                FileHandler.loadFromCSV(controller.getJournal(), fileName);
                controller.setStatusBarText("Loaded from file: " + fileName);
            } catch (Exception e) {
                controller.setStatusBarText("Could not load file: " + fileName);
            }
        }

        stage.setTitle("Mood Journal");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}