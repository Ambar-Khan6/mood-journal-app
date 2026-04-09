package ca.ucalgary.lsandhu.projectgui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class HelloController {
    @FXML private VBox entriesContainer;
    @FXML private Label statusBar;
    @FXML private TextField dateInput;
    @FXML private TextField moodInput;

    private MoodJournal journal = new MoodJournal();


}
